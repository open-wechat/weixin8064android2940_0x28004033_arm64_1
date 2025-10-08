package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87112d;

    public o(BakOperatingUI bakOperatingUI) {
        this.f87112d = bakOperatingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17;
        ng1.u uVarK = ng1.a.h().k();
        uVarK.f311122h.a();
        uVarK.f311123i.c();
        int i18 = uVarK.f311125n;
        if (i18 == 1 || (i17 = uVarK.f311129r) == 2) {
            uVarK.g(4);
        } else if (i18 == 6 || i17 == 4 || i17 == 6) {
            uVarK.g(7);
        }
        ng1.a.h().k().f311128q = -1;
        ng1.a.h().j().f311097g++;
        BakOperatingUI bakOperatingUI = this.f87112d;
        bakOperatingUI.f87077r = true;
        bakOperatingUI.N6(1);
    }
}
