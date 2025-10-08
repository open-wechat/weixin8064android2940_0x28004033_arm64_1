package wr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.HandleScanResultEvent;
import com.tencent.mm.plugin.base.stub.WXBizEntryActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.gh;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class v3 extends com.tencent.mm.sdk.event.n {
    public v3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
        String str;
        String strG;
        String str2;
        HandleScanResultEvent handleScanResultEvent = (HandleScanResultEvent) iEvent;
        n7 n7Var = n7.f50963f;
        gh ghVar = handleScanResultEvent.f51777g;
        Context context = ghVar.f212927c;
        String str3 = null;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "context is null", null);
            return false;
        }
        String[] strArr = ghVar.f212925a;
        if (strArr == null || strArr.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr[0];
            strG = rj.k.g(com.tencent.mm.pluginsdk.model.app.c.a(context, str, false)[0].toByteArray());
        }
        String[] strArr2 = handleScanResultEvent.f51777g.f212926b;
        if (strArr2 == null || strArr2.length < 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "args is null", null);
            return false;
        }
        if (strArr2.length > 1) {
            str3 = strArr2[0];
            str2 = strArr2[1];
        } else {
            str2 = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "handleScanResult, appid = %s, scanResult = %s", str3, str2);
        if (x8.K0(str3) || x8.K0(str2)) {
            return false;
        }
        String str4 = String.format("weixin://dl/handleScanResult?appid=%s&result=%s", str3, str2);
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.setData(Uri.parse(str4));
        intent.addFlags(268435456).addFlags(134217728).addFlags(67108864);
        intent.putExtra("key_command_id", 17);
        intent.putExtra("key_package_name", str);
        intent.putExtra("translate_link_scene", 1);
        intent.putExtra("key_package_signature", strG);
        com.tencent.mm.plugin.base.stub.e0.s(intent, context);
        return true;
    }
}
