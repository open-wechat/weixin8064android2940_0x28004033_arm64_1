package nx;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final s0 f314985d = new s0();

    public s0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        zx.n[] nVarArr = {new zx.r(), new zx.b()};
        int iC = ph5.b1.c(2);
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (int i16 = 0; i16 < 2; i16++) {
            zx.n nVar = nVarArr[i16];
            linkedHashMap.put(nVar.a().f447811a, nVar);
        }
        return linkedHashMap;
    }
}
