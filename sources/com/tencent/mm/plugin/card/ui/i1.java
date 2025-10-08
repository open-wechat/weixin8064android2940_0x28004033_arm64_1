package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class i1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89648d;

    public i1(CardGiftReceiveUI cardGiftReceiveUI) {
        this.f89648d = cardGiftReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        CardGiftReceiveUI cardGiftReceiveUI = this.f89648d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = cardGiftReceiveUI.f89450h;
        if (r3Var != null && r3Var.isShowing()) {
            cardGiftReceiveUI.f89450h.dismiss();
        }
        if (cardGiftReceiveUI.getContentView().getVisibility() == 8 || cardGiftReceiveUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "user cancel & finish", null);
            cardGiftReceiveUI.finish();
        }
    }
}
