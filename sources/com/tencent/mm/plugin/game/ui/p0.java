package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r0 f133252d;

    public p0(r0 r0Var) {
        this.f133252d = r0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f133252d.d();
        dialogInterface.dismiss();
    }
}
