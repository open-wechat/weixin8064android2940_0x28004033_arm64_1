package wr;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.SDKOpenBusiLuckyMoneyEvent;
import com.tencent.mm.plugin.base.stub.WXBizEntryActivity;
import com.tencent.mm.sdk.event.IEvent;
import dl.js;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class x4 extends com.tencent.mm.sdk.event.n {
    public x4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
        String strG;
        SDKOpenBusiLuckyMoneyEvent sDKOpenBusiLuckyMoneyEvent = (SDKOpenBusiLuckyMoneyEvent) iEvent;
        n7 n7Var = n7.f50963f;
        js jsVar = sDKOpenBusiLuckyMoneyEvent.f52066g;
        Context context = jsVar.f213308c;
        String str = null;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "add card to wx event, context is null", null);
        } else {
            String[] strArr = jsVar.f213306a;
            if (strArr == null || strArr.length <= 0) {
                strG = null;
            } else {
                str = strArr[0];
                strG = rj.k.g(com.tencent.mm.pluginsdk.model.app.c.a(context, str, false)[0].toByteArray());
            }
            String[] strArr2 = sDKOpenBusiLuckyMoneyEvent.f52066g.f213307b;
            if (strArr2 != null && strArr2.length >= 6) {
                Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
                intent.addFlags(268435456).addFlags(134217728).addFlags(67108864);
                intent.putExtra("key_way", 4);
                intent.putExtra("appId", strArr2[0]);
                intent.putExtra("timeStamp", strArr2[1]);
                intent.putExtra("nonceStr", strArr2[2]);
                intent.putExtra("packageExt", strArr2[5]);
                intent.putExtra("signtype", strArr2[3]);
                intent.putExtra("paySignature", strArr2[4]);
                intent.putExtra("key_wxapi_package_name", str);
                intent.putExtra("key_wxapi_sign", strG);
                intent.putExtra("key_command_id", 13);
                com.tencent.mm.plugin.base.stub.e0.s(intent, context);
            }
        }
        return false;
    }
}
