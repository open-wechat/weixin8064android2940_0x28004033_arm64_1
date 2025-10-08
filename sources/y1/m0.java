package y1;

/* loaded from: classes12.dex */
public abstract class m0 {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(y1.p r9, di5.l r10) {
        /*
            y1.j0 r0 = r9.f428674f
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            k1.i r3 = r9.f428673e
            if (r0 == 0) goto La1
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            if (r0 == r1) goto L48
            if (r0 == r7) goto La1
            if (r0 == r6) goto La1
            if (r0 == r5) goto L48
            if (r0 != r4) goto L42
            int r0 = r3.f285542f
            if (r0 <= 0) goto L31
            int r0 = r0 - r1
            java.lang.Object[] r3 = r3.f285540d
        L21:
            r4 = r3[r0]
            y1.p r4 = (y1.p) r4
            boolean r4 = a(r4, r10)
            if (r4 == 0) goto L2d
            r0 = r1
            goto L32
        L2d:
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L21
        L31:
            r0 = r2
        L32:
            if (r0 != 0) goto Lb8
            java.lang.Object r9 = r10.invoke(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L90
            goto Lb8
        L42:
            oh5.j r9 = new oh5.j
            r9.<init>()
            throw r9
        L48:
            y1.p r0 = r9.f428675g
            java.lang.String r3 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L97
            y1.j0 r8 = r0.f428674f
            int r8 = r8.ordinal()
            if (r8 == 0) goto L92
            if (r8 == r1) goto L7d
            if (r8 == r7) goto L92
            if (r8 == r6) goto L73
            if (r8 == r5) goto L66
            if (r8 == r4) goto L73
            oh5.j r9 = new oh5.j
            r9.<init>()
            throw r9
        L66:
            boolean r3 = a(r0, r10)
            if (r3 != 0) goto Lb8
            boolean r9 = c(r9, r0, r7, r10)
            if (r9 == 0) goto L90
            goto Lb8
        L73:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = r3.toString()
            r9.<init>(r10)
            throw r9
        L7d:
            boolean r9 = a(r0, r10)
            if (r9 != 0) goto Lb8
            java.lang.Object r9 = r10.invoke(r0)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L90
            goto Lb8
        L90:
            r1 = r2
            goto Lb8
        L92:
            boolean r1 = c(r9, r0, r7, r10)
            goto Lb8
        L97:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = r3.toString()
            r9.<init>(r10)
            throw r9
        La1:
            int r9 = r3.f285542f
            if (r9 <= 0) goto L90
            int r9 = r9 - r1
            java.lang.Object[] r0 = r3.f285540d
        La8:
            r3 = r0[r9]
            y1.p r3 = (y1.p) r3
            boolean r3 = a(r3, r10)
            if (r3 == 0) goto Lb3
            goto Lb8
        Lb3:
            int r9 = r9 + (-1)
            if (r9 >= 0) goto La8
            goto L90
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.m0.a(y1.p, di5.l):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(y1.p r5, di5.l r6) {
        /*
            y1.j0 r0 = r5.f428674f
            int r0 = r0.ordinal()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L47
            if (r0 == r2) goto L29
            r3 = 2
            if (r0 == r3) goto L47
            r3 = 3
            if (r0 == r3) goto L47
            r3 = 4
            if (r0 == r3) goto L29
            r1 = 5
            if (r0 != r1) goto L23
            java.lang.Object r5 = r6.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r1 = r5.booleanValue()
            goto L5f
        L23:
            oh5.j r5 = new oh5.j
            r5.<init>()
            throw r5
        L29:
            y1.p r0 = r5.f428675g
            if (r0 == 0) goto L3b
            boolean r3 = b(r0, r6)
            if (r3 != 0) goto L39
            boolean r5 = c(r5, r0, r2, r6)
            if (r5 == 0) goto L5f
        L39:
            r1 = r2
            goto L5f
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "ActiveParent must have a focusedChild"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L47:
            k1.i r5 = r5.f428673e
            int r0 = r5.f285542f
            if (r0 <= 0) goto L5f
            java.lang.Object[] r5 = r5.f285540d
            r3 = r1
        L50:
            r4 = r5[r3]
            y1.p r4 = (y1.p) r4
            boolean r4 = b(r4, r6)
            if (r4 == 0) goto L5b
            goto L39
        L5b:
            int r3 = r3 + 1
            if (r3 < r0) goto L50
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.m0.b(y1.p, di5.l):boolean");
    }

    public static final boolean c(p pVar, p pVar2, int i16, di5.l lVar) {
        j0 j0Var = pVar.f428674f;
        j0 j0Var2 = j0.ActiveParent;
        j0 j0Var3 = j0.DeactivatedParent;
        if (!(j0Var == j0Var2 || j0Var == j0Var3)) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        boolean z16 = i16 == 1;
        k1.i iVar = pVar.f428673e;
        if (z16) {
            int i17 = new ji5.k(0, iVar.f285542f - 1).f280343e;
            if (i17 >= 0) {
                boolean z17 = false;
                int i18 = 0;
                while (true) {
                    if (z17) {
                        p pVar3 = (p) iVar.f285540d[i18];
                        if (l0.e(pVar3) && b(pVar3, lVar)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.o.b(iVar.f285540d[i18], pVar2)) {
                        z17 = true;
                    }
                    if (i18 == i17) {
                        break;
                    }
                    i18++;
                }
            }
        } else {
            if (!(i16 == 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i19 = new ji5.k(0, iVar.f285542f - 1).f280343e;
            if (i19 >= 0) {
                boolean z18 = false;
                while (true) {
                    if (z18) {
                        p pVar4 = (p) iVar.f285540d[i19];
                        if (l0.e(pVar4) && a(pVar4, lVar)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.o.b(iVar.f285540d[i19], pVar2)) {
                        z18 = true;
                    }
                    if (i19 == 0) {
                        break;
                    }
                    i19--;
                }
            }
        }
        if (!(i16 == 1) && pVar.f428674f != j0Var3) {
            if (!(pVar.f428672d == null)) {
                return ((Boolean) lVar.invoke(pVar)).booleanValue();
            }
        }
        return false;
    }
}
