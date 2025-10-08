package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class yp extends UIComponent implements ru0.c {

    /* renamed from: d */
    public final androidx.lifecycle.j0 f128409d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f128409d = new androidx.lifecycle.j0(null);
    }

    public final cj2.w B3() {
        cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(35);
        if (i1VarD3 instanceof cj2.w) {
            return (cj2.w) i1VarD3;
        }
        return null;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        bv4.m mVarC = bv4.n0.c(o20.g.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ru0.p pVarD = ru0.p.d();
        if (pVarD != null) {
            pVarD.k(this);
        }
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((to2.c0) c1VarA).f366178g.onGetLocation(z16, f16, f17, i16, d16, d17, d18);
        bv4.m mVarC2 = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((q32.a) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119312yd).getValue()).p()).booleanValue();
        androidx.lifecycle.j0 j0Var = this.f128409d;
        if (zBooleanValue) {
            j0Var.setValue(new Object());
            com.tencent.mm.sdk.platformtools.m2.j("FinderLbsSameCityTabUIC", "force refresh!", null);
            return false;
        }
        to2.v vVar = new to2.v(f16, f17, 0L, 4, null);
        cj2.w wVarB3 = B3();
        to2.v vVar2 = wVarB3 != null ? wVarB3.E : null;
        if (vVar2 == null || j0Var.getValue() != null || kotlin.jvm.internal.o.b(vVar2, vVar)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLbsSameCityTabUIC", "oldLocation: " + vVar2 + ", oldLocation equals to newLocation = " + kotlin.jvm.internal.o.b(vVar2, vVar) + ", needRefreshTab: " + j0Var.getValue(), null);
            return false;
        }
        bv4.m mVarC3 = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        if (((ap.i) mVarC3).f8374h != null) {
            Long lValueOf = Long.valueOf(r1.intValue());
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                double d19 = vVar2.f366386b;
                double d26 = vVar2.f366385a;
                double d27 = vVar.f366386b;
                double d28 = vVar.f366385a;
                double radians = Math.toRadians(d27 - d19);
                double radians2 = Math.toRadians(d28 - d26);
                double d29 = 2;
                double d36 = radians / d29;
                double d37 = radians2 / d29;
                double dSin = (Math.sin(d36) * Math.sin(d36)) + (Math.cos(Math.toRadians(d19)) * Math.cos(Math.toRadians(d27)) * Math.sin(d37) * Math.sin(d37));
                if (6371000 * d29 * Math.atan2(Math.sqrt(dSin), Math.sqrt(1 - dSin)) <= jLongValue) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLbsSameCityTabUIC", "location has changed, need Refresh Tab!", null);
                j0Var.postValue(new Object());
                return false;
            }
        }
        return false;
    }
}
