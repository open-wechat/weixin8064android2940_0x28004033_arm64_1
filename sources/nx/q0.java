package nx;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final q0 f314982d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        zx.n[] nVarArr = {new zx.r(), new zx.h(), new zx.m(), new zx.p(), new zx.y(), new zx.n0(), new zx.p0(), new zx.b(), new zx.t0(), new zx.g(), new zx.d(), new zx.x(), new zx.v0(), new zx.q0(), new zx.k(), new zx.x0()};
        int iC = ph5.b1.c(16);
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (int i16 = 0; i16 < 16; i16++) {
            zx.n nVar = nVarArr[i16];
            linkedHashMap.put(nVar.a().f447811a, nVar);
        }
        return linkedHashMap;
    }
}
