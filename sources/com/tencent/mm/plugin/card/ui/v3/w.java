package com.tencent.mm.plugin.card.ui.v3;

import wq4.er;

/* loaded from: classes4.dex */
public final class w implements c75.c {

    /* renamed from: d */
    public er f90010d;

    /* renamed from: e */
    public boolean f90011e;

    /* renamed from: f */
    public boolean f90012f;

    public w(CouponCardListUI couponCardListUI) {
    }

    public final er a() {
        er erVar = this.f90010d;
        if (erVar != null) {
            return erVar;
        }
        kotlin.jvm.internal.o.o("couponCardInfo");
        throw null;
    }

    @Override // c75.c
    public long getItemId() {
        return a().f398414d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
