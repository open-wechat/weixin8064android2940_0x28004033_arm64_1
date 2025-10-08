package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;

/* loaded from: classes14.dex */
public abstract class m0 extends d2 {

    /* renamed from: c, reason: collision with root package name */
    public k0 f201200c;

    /* renamed from: d, reason: collision with root package name */
    public k0 f201201d;

    @Override // com.tencent.mm.xcompat.recyclerview.widget.d2
    public int[] a(g1 g1Var, View view) {
        int[] iArr = new int[2];
        if (g1Var.b()) {
            iArr[0] = d(view, f(g1Var));
        } else {
            iArr[0] = 0;
        }
        if (g1Var.c()) {
            iArr[1] = d(view, g(g1Var));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final int d(View view, k0 k0Var) {
        return (k0Var.d(view) + (k0Var.b(view) / 2)) - (k0Var.i() + (k0Var.j() / 2));
    }

    public final View e(g1 g1Var, k0 k0Var) {
        int iH = g1Var.h();
        View view = null;
        if (iH == 0) {
            return null;
        }
        int i16 = k0Var.i() + (k0Var.j() / 2);
        int i17 = Integer.MAX_VALUE;
        for (int i18 = 0; i18 < iH; i18++) {
            View viewG = g1Var.g(i18);
            int iAbs = Math.abs((k0Var.d(viewG) + (k0Var.b(viewG) / 2)) - i16);
            if (iAbs < i17) {
                view = viewG;
                i17 = iAbs;
            }
        }
        return view;
    }

    public final k0 f(g1 g1Var) {
        k0 k0Var = this.f201201d;
        if (k0Var == null || k0Var.f201180a != g1Var) {
            this.f201201d = new i0(g1Var);
        }
        return this.f201201d;
    }

    public final k0 g(g1 g1Var) {
        k0 k0Var = this.f201200c;
        if (k0Var == null || k0Var.f201180a != g1Var) {
            this.f201200c = new j0(g1Var);
        }
        return this.f201200c;
    }
}
