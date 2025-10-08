package y1;

/* loaded from: classes12.dex */
public abstract class n {
    public static final p a(p pVar) {
        p pVarA;
        int iOrdinal = pVar.f428674f.ordinal();
        if (iOrdinal == 0) {
            return pVar;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return pVar;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    if (iOrdinal != 5) {
                        throw new oh5.j();
                    }
                }
            }
            return null;
        }
        p pVar2 = pVar.f428675g;
        if (pVar2 == null || (pVarA = a(pVar2)) == null) {
            throw new IllegalStateException("no child".toString());
        }
        return pVarA;
    }

    public static final void b(p pVar) {
        b0.a(pVar);
        k1.i iVar = pVar.f428673e;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                b((p) objArr[i17]);
                i17++;
            } while (i17 < i16);
        }
    }
}
