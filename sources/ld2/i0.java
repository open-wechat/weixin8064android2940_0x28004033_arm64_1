package ld2;

import wq4.ub5;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f297674d = new i0();

    public i0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ub5 ub5Var = (ub5) obj;
        kotlin.jvm.internal.o.d(ub5Var);
        return String.valueOf("[index=" + ub5Var.getInteger(0) + " objectId=" + ub5Var.getLong(1) + " loadingCostMs=" + ub5Var.getInteger(3) + " firstFrameCost=" + ub5Var.getInteger(4) + " dwellMs=" + ub5Var.getInteger(5) + " playMs=" + ub5Var.getInteger(6) + ']');
    }
}
