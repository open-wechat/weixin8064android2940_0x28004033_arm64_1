package uk2;

import md2.k4;
import sf2.j5;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f373786d = new n0();

    public n0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j5 it = (j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = false;
        if (it instanceof qd2.m0) {
            k4 k4Var = k4.f304092a;
            qd2.m0 m0Var = (qd2.m0) it;
            if (m0Var.H > 0) {
                cu2 data = m0Var.f335606v;
                kotlin.jvm.internal.o.g(data, "data");
                if (data.getInteger(38) != 0) {
                    z16 = true;
                }
            }
        }
        return Boolean.valueOf(z16);
    }
}
