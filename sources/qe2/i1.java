package qe2;

import wq4.ur1;
import wq4.xr1;

/* loaded from: classes.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i1 f336183d = new i1();

    public i1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xr1 xr1Var = (xr1) ((ur1) obj).getCustom(9);
        boolean z16 = false;
        if (xr1Var != null && xr1Var.getInteger(0) == 3) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
