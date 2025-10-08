package cs;

import android.os.Bundle;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.ui.tools.e5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes9.dex */
public class s0 extends bv4.w implements ds.r0 {
    public boolean aa(String str, String str2) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.OpenBusinessViewUtil", "isSameAccount appid is null", null);
            return true;
        }
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG == null) {
            m2.j("MicroMsg.OpenBusinessViewUtil", "isSameAccount appInfo is null", null);
            return true;
        }
        if (x8.K0(str2)) {
            m2.j("MicroMsg.OpenBusinessViewUtil", "isSameAccount openId is null", null);
            return true;
        }
        m2.j("MicroMsg.OpenBusinessViewUtil", "isSameAccount %s/%s", str2, mVarG.field_openId);
        return str2.equalsIgnoreCase(mVarG.field_openId);
    }

    public boolean da(String str, String str2, String str3, int i16, String str4) {
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str3);
        if (mVarG == null) {
            m2.e("MicroMsg.OpenBusinessViewUtil", "launchBackApp info is null", null);
            return false;
        }
        Bundle bundle = new Bundle();
        WXOpenBusinessView.Resp resp = new WXOpenBusinessView.Resp(bundle);
        resp.extMsg = str2;
        resp.errStr = str4;
        resp.openId = mVarG.field_openId;
        resp.errCode = i16;
        resp.businessType = str;
        resp.transaction = e5.f181148a;
        String str5 = mVarG.field_packageName;
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = str5;
        args.bundle = bundle;
        args.flags = 268435456;
        k1.g(bundle);
        k1.h(bundle);
        MMessageActV2.send(a3.f181960a, args);
        return true;
    }
}
