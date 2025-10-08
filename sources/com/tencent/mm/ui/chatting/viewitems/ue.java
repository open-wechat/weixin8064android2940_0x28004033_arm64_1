package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;

/* loaded from: classes7.dex */
public abstract class ue {
    public static void a(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("sender_name", str);
        intent.putExtra("rawUrl", "https://payapp.weixin.qq.com/transfertochange/jumpclienterrpage/jumppage#wechat_pay");
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgRemittance", "remittance data lose, jump to h5 page, url = %s", "https://payapp.weixin.qq.com/transfertochange/jumpclienterrpage/jumppage#wechat_pay");
    }

    public static com.tencent.mm.storage.d8 b(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var != null) {
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            if (qVarU != null) {
                WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent = new WalletQueryRemittanceStatusEvent();
                walletQueryRemittanceStatusEvent.f52312g.f214534a = qVarU.K0;
                walletQueryRemittanceStatusEvent.e();
                return new te(walletQueryRemittanceStatusEvent);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRemittance", "[createExtInfoImpl] content == null", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRemittance", "[createExtInfoImpl] msg == null", null);
        }
        return null;
    }

    public static void c(pe peVar, int i16) {
        peVar.f192062c.setVisibility(8);
        peVar.resetChatBubbleWidth(peVar.clickArea, peVar.f192068i);
        peVar.clickArea.setBackgroundResource(i16);
        peVar.clickArea.setPadding(0, 0, 0, 0);
        peVar.f192063d.setText(R.string.f46834b53);
        peVar.f192061b.setImageResource(R.raw.c2c_remittance_icon);
    }
}
