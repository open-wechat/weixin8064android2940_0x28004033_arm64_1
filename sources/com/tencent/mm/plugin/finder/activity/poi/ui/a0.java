package com.tencent.mm.plugin.finder.activity.poi.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;
import wq4.u71;

/* loaded from: classes10.dex */
public final class a0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiLbsListUI f96133d;

    public a0(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96133d = finderPoiLbsListUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96133d;
        if (finderPoiLbsListUI.H || finderPoiLbsListUI.I) {
            return false;
        }
        if (!z16) {
            if (!finderPoiLbsListUI.f96110J && !l2.a()) {
                FinderPoiLbsListUI finderPoiLbsListUI2 = this.f96133d;
                finderPoiLbsListUI2.f96110J = true;
                e1.B(finderPoiLbsListUI2, finderPoiLbsListUI2.getString(R.string.fs_), finderPoiLbsListUI.getString(R.string.f46545yv), finderPoiLbsListUI.getString(R.string.g6z), finderPoiLbsListUI.getString(R.string.f46319sg), false, new z(finderPoiLbsListUI), null);
            }
            return true;
        }
        int i17 = (int) d17;
        ((i50.u) ((j50.x) bv4.n0.c(j50.x.class))).aa(2003, f16, f17, i17);
        finderPoiLbsListUI.I = true;
        ru0.e eVar = finderPoiLbsListUI.F;
        if (eVar != null) {
            ((ru0.p) eVar).k(this);
        }
        m2.j("Finder.FinderPoiLbsListUI", "on get location %f %f " + System.currentTimeMillis(), Float.valueOf(f17), Float.valueOf(f16));
        u71 u71Var = new u71();
        u71Var.set(0, Float.valueOf(f16));
        u71Var.set(1, Float.valueOf(f17));
        u71Var.set(2, Integer.valueOf(i17));
        u71Var.set(3, "");
        u71Var.set(4, "");
        finderPoiLbsListUI.getClass();
        finderPoiLbsListUI.L = u71Var;
        FinderPoiLbsListUI.X6(finderPoiLbsListUI, null, false, false, 7, null);
        return false;
    }
}
