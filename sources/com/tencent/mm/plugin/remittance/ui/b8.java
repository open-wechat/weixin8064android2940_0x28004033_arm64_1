package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class b8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RemittanceResultOldUI f148328d;

    public b8(RemittanceResultOldUI remittanceResultOldUI) {
        this.f148328d = remittanceResultOldUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemittanceResultOldUI remittanceResultOldUI = this.f148328d;
        int i16 = remittanceResultOldUI.f148276g;
        if (i16 == 33 || i16 == 32) {
            remittanceResultOldUI.finish();
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceResultOldUI.f148277h) || remittanceResultOldUI.f148278i) {
            remittanceResultOldUI.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", remittanceResultOldUI.f148277h);
        intent.putExtra("finish_direct", false);
        oq4.l.u(remittanceResultOldUI, ".ui.chatting.ChattingUI", intent, null);
    }
}
