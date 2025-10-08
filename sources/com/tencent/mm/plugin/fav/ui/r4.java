package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class r4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t4 f95709e;

    public r4(t4 t4Var, vz1.d2 d2Var) {
        this.f95709e = t4Var;
        this.f95708d = d2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vz1.o1.l(this.f95708d, new q4(this), 6);
        t4 t4Var = this.f95709e;
        FavSearchUI favSearchUI = t4Var.f95778f;
        int i17 = t4Var.f95776d;
        int i18 = FavSearchUI.P;
        favSearchUI.S6(6, i17);
    }
}
