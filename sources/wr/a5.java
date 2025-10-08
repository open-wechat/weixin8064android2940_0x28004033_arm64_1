package wr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.SDKOpenOfflinePayEvent;
import com.tencent.mm.plugin.base.stub.WXBizEntryActivity;
import com.tencent.mm.sdk.event.IEvent;
import dl.ks;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class a5 extends com.tencent.mm.sdk.event.n {
    public a5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
        String strG;
        SDKOpenOfflinePayEvent sDKOpenOfflinePayEvent = (SDKOpenOfflinePayEvent) iEvent;
        n7 n7Var = n7.f50963f;
        String[] strArr = sDKOpenOfflinePayEvent.f52067g.f213445b;
        String str = null;
        if (strArr == null || strArr.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "args is null", null);
        } else if (strArr.length < 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "args must contain appid", null);
        } else if (rg0.j1.a()) {
            ks ksVar = sDKOpenOfflinePayEvent.f52067g;
            Context context = ksVar.f213446c;
            String str2 = strArr[0];
            String[] strArr2 = ksVar.f213444a;
            if (strArr2 == null || strArr2.length <= 0) {
                strG = null;
            } else {
                str = strArr2[0];
                strG = rj.k.g(com.tencent.mm.pluginsdk.model.app.c.a(context, str, false)[0].toByteArray());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "sdk open offlinePay, appid = %s, package = %s", str2, str);
            String str3 = String.format("weixin://dl/offlinepay/?appid=%s", str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "url format = %s", str3);
            Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
            intent.setData(Uri.parse(str3));
            intent.addFlags(268435456);
            intent.putExtra("key_app_id", str2);
            intent.putExtra("key_package_name", str);
            intent.putExtra("translate_link_scene", 1);
            intent.putExtra("key_package_signature", strG);
            intent.putExtra("key_command_id", 24);
            nt0.i2 i2VarC = nt0.k2.d().c("key_data_center_session_id", true);
            i2VarC.i("key_package_name", str);
            i2VarC.i("key_package_signature", strG);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "sava packagename and signature to data center, package ; %s, sig : %s", str, strG);
            com.tencent.mm.plugin.base.stub.e0.s(intent, context);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "has not login, sdk open offlinePay fail", null);
        }
        return true;
    }
}
