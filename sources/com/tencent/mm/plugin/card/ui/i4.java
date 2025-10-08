package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class i4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardShowWaringTransparentUI f89651d;

    public i4(CardShowWaringTransparentUI cardShowWaringTransparentUI) {
        this.f89651d = cardShowWaringTransparentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f89651d.finish();
    }
}
