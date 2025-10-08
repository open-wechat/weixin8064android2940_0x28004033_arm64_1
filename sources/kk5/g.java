package kk5;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: a */
    public static final g f291153a = new g();

    /* JADX WARN: Removed duplicated region for block: B:31:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(nk5.o r3, nk5.j r4) {
        /*
            boolean r0 = r3.l(r4)
            r1 = 1
            if (r0 != 0) goto L32
            boolean r0 = r4 instanceof nk5.d
            r2 = 0
            if (r0 != 0) goto Ld
            goto L2d
        Ld:
            nk5.d r4 = (nk5.d) r4
            nk5.c r4 = r3.B(r4)
            nk5.l r4 = r3.A(r4)
            boolean r0 = r3.U(r4)
            if (r0 != 0) goto L2d
            nk5.i r4 = r3.M(r4)
            nk5.j r4 = r3.h(r4)
            boolean r3 = r3.l(r4)
            if (r3 == 0) goto L2d
            r3 = r1
            goto L2e
        L2d:
            r3 = r2
        L2e:
            if (r3 == 0) goto L31
            goto L32
        L31:
            r1 = r2
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.g.a(nk5.o, nk5.j):boolean");
    }

    public static final boolean b(nk5.o oVar, b2 b2Var, nk5.j jVar, nk5.j jVar2, boolean z16) {
        Collection<nk5.i> collectionI = oVar.I(jVar);
        if ((collectionI instanceof Collection) && collectionI.isEmpty()) {
            return false;
        }
        for (nk5.i iVar : collectionI) {
            if (kotlin.jvm.internal.o.b(oVar.P(iVar), oVar.x(jVar2)) || (z16 && i(f291153a, b2Var, jVar2, iVar, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:486:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x032e A[EDGE_INSN: B:598:0x032e->B:599:0x032f BREAK  A[LOOP:0: B:570:0x028c->B:593:0x02f3, LOOP_LABEL: LOOP:0: B:570:0x028c->B:593:0x02f3]] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x03ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean i(kk5.g r26, kk5.b2 r27, nk5.i r28, nk5.i r29, boolean r30, int r31, java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 1706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.g.i(kk5.g, kk5.b2, nk5.i, nk5.i, boolean, int, java.lang.Object):boolean");
    }

    public final List c(b2 b2Var, nk5.j jVar, nk5.m mVar) {
        a2 a2VarE;
        nk5.o oVar = b2Var.f291122c;
        List listO = oVar.o(jVar, mVar);
        if (listO != null) {
            return listO;
        }
        boolean zX = oVar.X(mVar);
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (!zX && oVar.v(jVar)) {
            return p0Var;
        }
        if (oVar.D(mVar)) {
            if (!oVar.q0(oVar.x(jVar), mVar)) {
                return p0Var;
            }
            nk5.j jVarI0 = oVar.i0(jVar, nk5.b.f312516d);
            if (jVarI0 != null) {
                jVar = jVarI0;
            }
            return ph5.b0.c(jVar);
        }
        tk5.q qVar = new tk5.q();
        b2Var.c();
        ArrayDeque arrayDeque = b2Var.f291126g;
        kotlin.jvm.internal.o.d(arrayDeque);
        Set set = b2Var.f291127h;
        kotlin.jvm.internal.o.d(set);
        arrayDeque.push(jVar);
        while (!arrayDeque.isEmpty()) {
            tk5.u uVar = (tk5.u) set;
            if (uVar.f365348e > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + jVar + ". Supertypes = " + ph5.n0.e0(set, null, null, null, 0, null, null, 63, null)).toString());
            }
            nk5.j jVar2 = (nk5.j) arrayDeque.pop();
            kotlin.jvm.internal.o.d(jVar2);
            if (uVar.add(jVar2)) {
                nk5.j jVarI02 = oVar.i0(jVar2, nk5.b.f312516d);
                if (jVarI02 == null) {
                    jVarI02 = jVar2;
                }
                boolean zQ0 = oVar.q0(oVar.x(jVarI02), mVar);
                y1 y1Var = y1.f291230a;
                nk5.o oVar2 = b2Var.f291122c;
                if (zQ0) {
                    qVar.add(jVarI02);
                    a2VarE = y1Var;
                } else {
                    a2VarE = oVar.q(jVarI02) == 0 ? x1.f291225a : oVar2.e(jVarI02);
                }
                if (!(!kotlin.jvm.internal.o.b(a2VarE, y1Var))) {
                    a2VarE = null;
                }
                if (a2VarE != null) {
                    Iterator it = oVar2.J(oVar2.x(jVar2)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(a2VarE.a(b2Var, (nk5.i) it.next()));
                    }
                }
            }
        }
        b2Var.a();
        return qVar;
    }

    public final List d(b2 b2Var, nk5.j jVar, nk5.m mVar) {
        List listC = c(b2Var, jVar, mVar);
        if (listC.size() < 2) {
            return listC;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            nk5.o oVar = b2Var.f291122c;
            nk5.k kVarP = oVar.p((nk5.j) next);
            int iM0 = oVar.m0(kVarP);
            int i16 = 0;
            while (true) {
                if (i16 >= iM0) {
                    break;
                }
                if (!(oVar.W(oVar.M(oVar.m(kVarP, i16))) == null)) {
                    z16 = false;
                    break;
                }
                i16++;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        return arrayList.isEmpty() ^ true ? arrayList : listC;
    }

    public final boolean e(b2 state, nk5.i a16, nk5.i b16) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(a16, "a");
        kotlin.jvm.internal.o.g(b16, "b");
        if (a16 == b16) {
            return true;
        }
        g gVar = f291153a;
        nk5.o oVar = state.f291122c;
        if (gVar.g(oVar, a16) && gVar.g(oVar, b16)) {
            nk5.i iVarD = state.d(state.e(a16));
            nk5.i iVarD2 = state.d(state.e(b16));
            nk5.j jVarC0 = oVar.c0(iVarD);
            if (!oVar.q0(oVar.P(iVarD), oVar.P(iVarD2))) {
                return false;
            }
            if (oVar.q(jVarC0) == 0) {
                return oVar.z(iVarD) || oVar.z(iVarD2) || oVar.r0(jVarC0) == oVar.r0(oVar.c0(iVarD2));
            }
        }
        return i(gVar, state, a16, b16, false, 8, null) && i(gVar, state, b16, a16, false, 8, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0063, code lost:
    
        return r8.k(r8.P(r9), r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final nk5.n f(nk5.o r8, nk5.i r9, nk5.i r10) {
        /*
            r7 = this;
            int r0 = r8.q(r9)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L67
            nk5.l r4 = r8.Y(r9, r2)
            boolean r5 = r8.U(r4)
            r6 = 1
            r5 = r5 ^ r6
            if (r5 == 0) goto L16
            r3 = r4
        L16:
            if (r3 == 0) goto L64
            nk5.i r3 = r8.M(r3)
            if (r3 != 0) goto L1f
            goto L64
        L1f:
            nk5.j r4 = r8.c0(r3)
            nk5.j r4 = r8.F(r4)
            boolean r4 = r8.b0(r4)
            if (r4 == 0) goto L3c
            nk5.j r4 = r8.c0(r10)
            nk5.j r4 = r8.F(r4)
            boolean r4 = r8.b0(r4)
            if (r4 == 0) goto L3c
            goto L3d
        L3c:
            r6 = r1
        L3d:
            boolean r4 = kotlin.jvm.internal.o.b(r3, r10)
            if (r4 != 0) goto L5b
            if (r6 == 0) goto L54
            nk5.m r4 = r8.P(r3)
            nk5.m r5 = r8.P(r10)
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L54
            goto L5b
        L54:
            nk5.n r3 = r7.f(r8, r3, r10)
            if (r3 == 0) goto L64
            return r3
        L5b:
            nk5.m r9 = r8.P(r9)
            nk5.n r8 = r8.k(r9, r2)
            return r8
        L64:
            int r2 = r2 + 1
            goto L6
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.g.f(nk5.o, nk5.i, nk5.i):nk5.n");
    }

    public final boolean g(nk5.o oVar, nk5.i iVar) {
        return (!oVar.Q(oVar.P(iVar)) || oVar.d(iVar) || oVar.R(iVar) || oVar.s0(iVar) || !kotlin.jvm.internal.o.b(oVar.x(oVar.c0(iVar)), oVar.x(oVar.h(iVar)))) ? false : true;
    }

    public final boolean h(b2 b2Var, nk5.k capturedSubArguments, nk5.j superType) {
        boolean zI;
        kotlin.jvm.internal.o.g(b2Var, "<this>");
        kotlin.jvm.internal.o.g(capturedSubArguments, "capturedSubArguments");
        kotlin.jvm.internal.o.g(superType, "superType");
        nk5.o oVar = b2Var.f291122c;
        nk5.m mVarX = oVar.x(superType);
        int iM0 = oVar.m0(capturedSubArguments);
        int iK = oVar.K(mVarX);
        if (iM0 != iK || iM0 != oVar.q(superType)) {
            return false;
        }
        for (int i16 = 0; i16 < iK; i16++) {
            nk5.l lVarY = oVar.Y(superType, i16);
            if (!oVar.U(lVarY)) {
                nk5.i iVarM = oVar.M(lVarY);
                nk5.l lVarM = oVar.m(capturedSubArguments, i16);
                oVar.Z(lVarM);
                nk5.r rVar = nk5.r.f312520g;
                nk5.i iVarM2 = oVar.M(lVarM);
                nk5.r declared = oVar.f(oVar.k(mVarX, i16));
                nk5.r useSite = oVar.Z(lVarY);
                kotlin.jvm.internal.o.g(declared, "declared");
                kotlin.jvm.internal.o.g(useSite, "useSite");
                if (declared == rVar) {
                    declared = useSite;
                } else if (useSite != rVar && declared != useSite) {
                    declared = null;
                }
                if (declared == null) {
                    return b2Var.f291120a;
                }
                g gVar = f291153a;
                if (declared == rVar) {
                    gVar.j(oVar, iVarM2, iVarM, mVarX);
                    gVar.j(oVar, iVarM, iVarM2, mVarX);
                }
                int i17 = b2Var.f291125f;
                if (i17 > 100) {
                    throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + iVarM2).toString());
                }
                b2Var.f291125f = i17 + 1;
                int iOrdinal = declared.ordinal();
                if (iOrdinal == 0) {
                    zI = i(gVar, b2Var, iVarM, iVarM2, false, 8, null);
                } else if (iOrdinal == 1) {
                    zI = i(gVar, b2Var, iVarM2, iVarM, false, 8, null);
                } else {
                    if (iOrdinal != 2) {
                        throw new oh5.j();
                    }
                    zI = gVar.e(b2Var, iVarM2, iVarM);
                }
                b2Var.f291125f--;
                if (!zI) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean j(nk5.o oVar, nk5.i iVar, nk5.i iVar2, nk5.m mVar) {
        nk5.j jVarP0 = oVar.p0(iVar);
        if (jVarP0 instanceof nk5.d) {
            nk5.d dVar = (nk5.d) jVarP0;
            if (oVar.o0(dVar) || !oVar.U(oVar.A(oVar.B(dVar))) || oVar.a(dVar) != nk5.b.f312516d) {
                return false;
            }
            oVar.P(iVar2);
        }
        return false;
    }
}
