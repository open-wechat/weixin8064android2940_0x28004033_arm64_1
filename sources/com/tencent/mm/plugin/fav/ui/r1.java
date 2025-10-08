package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class r1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f95704e;

    public r1(u1 u1Var, vz1.d2 d2Var) {
        this.f95704e = u1Var;
        this.f95703d = d2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vz1.o1.l(this.f95703d, new q1(this), 5);
        u1 u1Var = this.f95704e;
        FavFilterUI favFilterUI = u1Var.f95797f;
        int i17 = u1Var.f95795d;
        int i18 = FavFilterUI.G;
        favFilterUI.Q6(6, i17, false);
    }
}
