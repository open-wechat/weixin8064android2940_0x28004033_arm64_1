package com.tencent.mm.plugin.finder.activity.poi.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;
import wq4.u71;

/* loaded from: classes10.dex */
public final class y0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96199d;

    public y0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96199d = finderPoiNormalLbsListUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96199d;
        if (finderPoiNormalLbsListUI.B || finderPoiNormalLbsListUI.C) {
            return false;
        }
        if (!z16) {
            if (!finderPoiNormalLbsListUI.D && !l2.a()) {
                FinderPoiNormalLbsListUI finderPoiNormalLbsListUI2 = this.f96199d;
                finderPoiNormalLbsListUI2.D = true;
                e1.B(finderPoiNormalLbsListUI2, finderPoiNormalLbsListUI2.getString(R.string.fs_), finderPoiNormalLbsListUI.getString(R.string.f46545yv), finderPoiNormalLbsListUI.getString(R.string.g6z), finderPoiNormalLbsListUI.getString(R.string.f46319sg), false, new x0(finderPoiNormalLbsListUI), null);
            }
            return true;
        }
        int i17 = (int) d17;
        ((i50.u) ((j50.x) bv4.n0.c(j50.x.class))).aa(2003, f16, f17, i17);
        finderPoiNormalLbsListUI.C = true;
        ru0.e eVar = finderPoiNormalLbsListUI.f96131z;
        if (eVar != null) {
            ((ru0.p) eVar).k(this);
        }
        m2.j("Finder.FinderPoiLbsListNewUI", "on get location %f %f " + System.currentTimeMillis(), Float.valueOf(f17), Float.valueOf(f16));
        u71 u71Var = new u71();
        u71Var.set(0, Float.valueOf(f16));
        u71Var.set(1, Float.valueOf(f17));
        u71Var.set(2, Integer.valueOf(i17));
        u71Var.set(3, "");
        u71Var.set(4, "");
        finderPoiNormalLbsListUI.getClass();
        finderPoiNormalLbsListUI.F = u71Var;
        FinderPoiNormalLbsListUI.f7(finderPoiNormalLbsListUI, null, false, false, false, null, 0, 63, null);
        return false;
    }
}
