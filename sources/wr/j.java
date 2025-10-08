package wr;

import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.ChooseCardFromWXEvent;
import com.tencent.mm.plugin.base.stub.WXBizEntryActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class j extends com.tencent.mm.sdk.event.n {
    public j() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
        String str;
        ChooseCardFromWXEvent chooseCardFromWXEvent = (ChooseCardFromWXEvent) iEvent;
        n7 n7Var = n7.f50963f;
        dl.x2 x2Var = chooseCardFromWXEvent.f51405g;
        Context context = x2Var.f214537c;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "choose card from wx event, context is null", null);
            return false;
        }
        String[] strArr = x2Var.f214535a;
        if (strArr == null || strArr.length <= 0) {
            str = null;
        } else {
            str = strArr[0];
            rj.k.g(com.tencent.mm.pluginsdk.model.app.c.a(context, str, false)[0].toByteArray());
        }
        String[] strArr2 = chooseCardFromWXEvent.f51405g.f214536b;
        if (strArr2 == null || strArr2.length < 10) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "ChooseCardFromWXEvent selectionArgs is null or length is < 10, the length is " + (strArr2 != null ? strArr2.length : 0), null);
        } else {
            for (String str2 : strArr2) {
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "ChooseCardFromWXEvent selectionArgs:", strArr2.toString());
            Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
            intent.addFlags(268435456).addFlags(134217728).addFlags(67108864);
            intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, strArr2[0]);
            intent.putExtra("shop_id", x8.O(strArr2[1], 0));
            intent.putExtra("sign_type", strArr2[2]);
            intent.putExtra("card_sign", strArr2[3]);
            intent.putExtra("time_stamp", x8.O(strArr2[4], 0));
            intent.putExtra("nonce_str", strArr2[5]);
            intent.putExtra("card_tp_id", strArr2[6]);
            intent.putExtra("card_type", strArr2[7]);
            intent.putExtra("can_multi_select", x8.O(strArr2[8], 0));
            intent.putExtra("key_from_scene", 8);
            intent.putExtra("key_command_id", 16);
            intent.putExtra("key_app_id", strArr2[0]);
            intent.putExtra("key_package_name", str);
            intent.putExtra("key_transaction", strArr2[9]);
            com.tencent.mm.plugin.base.stub.e0.s(intent, context);
        }
        return true;
    }
}
