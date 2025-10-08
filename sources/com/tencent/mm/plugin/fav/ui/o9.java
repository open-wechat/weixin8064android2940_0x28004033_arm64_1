package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class o9 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vz1.d2 f95636d;

    /* renamed from: e */
    public final /* synthetic */ r9 f95637e;

    public o9(vz1.d2 d2Var, r9 r9Var) {
        this.f95636d = d2Var;
        this.f95637e = r9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        vz1.o1.l(this.f95636d, new n9(this.f95637e), 6);
    }
}
