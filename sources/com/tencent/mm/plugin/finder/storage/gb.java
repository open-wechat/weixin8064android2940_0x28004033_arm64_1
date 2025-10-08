package com.tencent.mm.plugin.finder.storage;

import wq4.ak2;

/* loaded from: classes6.dex */
public final class gb extends r32.a {

    /* renamed from: t, reason: collision with root package name */
    public int f119712t;

    public gb() {
        super(0, "\u5173\u6ce8tab\u7011\u5e03\u6d41\u5f62\u6001", null);
        this.f119712t = -1;
    }

    @Override // o32.g
    public Object p() {
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            return 0;
        }
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        Integer numValueOf = ak2Var != null ? Integer.valueOf(ak2Var.getInteger(2)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 0;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return 1;
        }
        boolean zOb = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).ob();
        if (this.f119712t == -1 || !zOb) {
            this.f119712t = ((Number) super.p()).intValue();
        }
        return Integer.valueOf(this.f119712t);
    }
}
