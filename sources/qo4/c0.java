package qo4;

import android.os.Bundle;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXChannelOpenEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import pp2.m4;

/* loaded from: classes9.dex */
public class c0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f338479a;

    public c0(String str) {
        this.f338479a = str;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        try {
            new lf0.g().h(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, num);
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeepLinkHelper", e16, "FINDER_OPEN_EVENT json expt", new Object[0]);
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(this.f338479a);
        Bundle bundle = new Bundle();
        WXChannelOpenEvent.Resp resp = new WXChannelOpenEvent.Resp();
        if (num.intValue() == 400) {
            resp.errCode = 400;
            resp.extMsg = "";
            if (mVarG == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DeepLinkHelper", "can not find app info", null);
                return;
            }
            resp.toBundle(bundle);
            MMessageActV2.Args args = new MMessageActV2.Args();
            args.targetPkgName = mVarG.field_packageName;
            args.bundle = bundle;
            args.flags = 268435456;
            com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
            com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
            MMessageActV2.send(a3.f181960a, args);
        }
    }
}
