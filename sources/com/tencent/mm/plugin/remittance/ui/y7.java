package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class y7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RemittanceResultNewUI f148723d;

    public y7(RemittanceResultNewUI remittanceResultNewUI) {
        this.f148723d = remittanceResultNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemittanceResultNewUI remittanceResultNewUI = this.f148723d;
        int i16 = remittanceResultNewUI.f148256g;
        if (i16 == 33 || i16 == 32 || i16 == 48) {
            remittanceResultNewUI.finish();
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceResultNewUI.f148257h) || remittanceResultNewUI.f148258i) {
            remittanceResultNewUI.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", remittanceResultNewUI.f148257h);
        intent.putExtra("finish_direct", false);
        oq4.l.u(remittanceResultNewUI, ".ui.chatting.ChattingUI", intent, null);
    }
}
