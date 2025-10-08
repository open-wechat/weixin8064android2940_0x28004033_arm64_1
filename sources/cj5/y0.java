package cj5;

import ti5.v1;

/* loaded from: classes14.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f24376d = new y0();

    public y0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d it = (ti5.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = g.f24280m;
        v1 v1Var = (v1) it;
        boolean z16 = false;
        if (qi5.o.A(v1Var) && ak5.f.b(v1Var, false, new f(v1Var), 1, null) != null) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
