package y1;

import q2.c1;

/* loaded from: classes12.dex */
public abstract class l0 {
    public static final k1.i a(p pVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        k1.i iVar = pVar.f428673e;
        int i16 = iVar.f285542f;
        int i17 = 0;
        if (i16 <= 0) {
            z16 = false;
            break;
        }
        Object[] objArr = iVar.f285540d;
        int i18 = 0;
        while (!((p) objArr[i18]).f428674f.h()) {
            i18++;
            if (i18 >= i16) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        if (!z16) {
            return iVar;
        }
        k1.i iVar2 = new k1.i(new p[16], 0);
        int i19 = iVar.f285542f;
        if (i19 > 0) {
            Object[] objArr2 = iVar.f285540d;
            do {
                p pVar2 = (p) objArr2[i17];
                if (pVar2.f428674f.h()) {
                    iVar2.d(iVar2.f285542f, a(pVar2));
                } else {
                    iVar2.b(pVar2);
                }
                i17++;
            } while (i17 < i19);
        }
        return iVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final y1.p b(y1.p r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r3, r0)
            y1.j0 r0 = r3.f428674f
            int r0 = r0.ordinal()
            if (r0 == 0) goto L2e
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L26
            r1 = 2
            if (r0 == r1) goto L2e
            r1 = 3
            if (r0 == r1) goto L24
            r1 = 4
            if (r0 == r1) goto L26
            r3 = 5
            if (r0 != r3) goto L1e
            goto L24
        L1e:
            oh5.j r3 = new oh5.j
            r3.<init>()
            throw r3
        L24:
            r3 = r2
            goto L2e
        L26:
            y1.p r3 = r3.f428675g
            if (r3 == 0) goto L24
            y1.p r3 = b(r3)
        L2e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.l0.b(y1.p):y1.p");
    }

    public static final p c(p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        p pVar2 = pVar.f428672d;
        if (pVar2 == null) {
            return null;
        }
        int iOrdinal = pVar.f428674f.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return pVar;
            }
            if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                throw new oh5.j();
            }
        }
        return c(pVar2);
    }

    public static final z1.g d(p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        c1 c1Var = pVar.f428682q;
        return c1Var != null ? ((c1) o2.a0.c(c1Var)).o0(c1Var, false) : z1.g.f441012e;
    }

    public static final boolean e(p pVar) {
        q2.w wVar;
        q2.w wVar2;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        c1 c1Var = pVar.f428682q;
        if ((c1Var == null || (wVar2 = c1Var.f332354h) == null || !wVar2.A) ? false : true) {
            if ((c1Var == null || (wVar = c1Var.f332354h) == null || !wVar.x()) ? false : true) {
                return true;
            }
        }
        return false;
    }
}
