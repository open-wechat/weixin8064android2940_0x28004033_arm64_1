package cj5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f24380d = new z0();

    public z0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d dVarB;
        String strB;
        ti5.d it = (ti5.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = false;
        if (qi5.o.A(it)) {
            j jVar = j.f24303m;
            d1 d1Var = null;
            if (g1.f24286f.contains(it.getName()) && (dVarB = ak5.f.b(it, false, i.f24298d, 1, null)) != null && (strB = lj5.w0.b(dVarB)) != null) {
                d1Var = ((ArrayList) g1.f24283c).contains(strB) ? d1.f24268d : ((f1) ph5.c1.g(g1.f24285e, strB)) == f1.f24274e ? d1.f24270f : d1.f24269e;
            }
            if (d1Var != null) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
