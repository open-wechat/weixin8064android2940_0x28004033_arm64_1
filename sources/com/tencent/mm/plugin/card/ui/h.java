package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardAcceptCardListUI f89642d;

    public h(CardAcceptCardListUI cardAcceptCardListUI) {
        this.f89642d = cardAcceptCardListUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = CardAcceptCardListUI.N;
        this.f89642d.L6(2);
    }
}
