package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class t0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ CardGiftAcceptUI f89783d;

    public t0(CardGiftAcceptUI cardGiftAcceptUI) {
        this.f89783d = cardGiftAcceptUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        CardGiftAcceptUI cardGiftAcceptUI = this.f89783d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = cardGiftAcceptUI.f89429z;
        if (r3Var != null && r3Var.isShowing()) {
            cardGiftAcceptUI.f89429z.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftAcceptUI", "user cancel & finish", null);
        cardGiftAcceptUI.finish();
    }
}
