package nx;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final o0 f314979d = new o0();

    public o0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        zx.n[] nVarArr = {new zx.k(), new zx.d(), new zx.x0()};
        int iC = ph5.b1.c(3);
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (int i16 = 0; i16 < 3; i16++) {
            zx.n nVar = nVarArr[i16];
            linkedHashMap.put(nVar.a().f447811a, nVar);
        }
        return linkedHashMap;
    }
}
