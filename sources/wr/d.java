package wr;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.AddCardToWXEvent;
import com.tencent.mm.plugin.base.stub.WXBizEntryActivity;
import com.tencent.mm.sdk.event.IEvent;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
        String str;
        String strG;
        String str2;
        String str3;
        AddCardToWXEvent addCardToWXEvent = (AddCardToWXEvent) iEvent;
        n7 n7Var = n7.f50963f;
        dl.i iVar = addCardToWXEvent.f51315g;
        Context context = iVar.f213109c;
        String str4 = null;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "add card to wx event, context is null", null);
            return false;
        }
        String[] strArr = iVar.f213107a;
        if (strArr == null || strArr.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr[0];
            strG = rj.k.g(com.tencent.mm.pluginsdk.model.app.c.a(context, str, false)[0].toByteArray());
        }
        String[] strArr2 = addCardToWXEvent.f51315g.f213108b;
        if (strArr2 == null || strArr2.length <= 1) {
            str2 = null;
            str3 = null;
        } else {
            str2 = strArr2[0];
            str3 = strArr2[1];
        }
        if (strArr2 != null && strArr2.length > 2) {
            str4 = strArr2[2];
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "carlist = %s, appid = %s, transcation = %s", str3, str2, str4);
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.addFlags(268435456).addFlags(134217728).addFlags(67108864);
        intent.putExtra("key_in_card_list", str3);
        intent.putExtra("key_package_name", str);
        intent.putExtra("key_sign", strG);
        intent.putExtra("key_from_scene", 8);
        intent.putExtra("key_command_id", 9);
        intent.putExtra("key_app_id", str2);
        intent.putExtra("key_transaction", str4);
        com.tencent.mm.plugin.base.stub.e0.s(intent, context);
        return true;
    }
}
