package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class l {
    public static final m2 a(h2 h2Var) {
        return new j2(h2Var, null);
    }

    public static final e3 b(i2 i2Var) {
        return new k2(i2Var, null);
    }

    public static j c(j jVar, int i16, zk5.u uVar, int i17, Object obj) {
        int i18;
        zk5.u uVar2;
        if ((i17 & 1) != 0) {
            i16 = -2;
        }
        int i19 = i17 & 2;
        zk5.u uVar3 = zk5.u.SUSPEND;
        if (i19 != 0) {
            uVar = uVar3;
        }
        boolean z16 = true;
        if (!(i16 >= 0 || i16 == -2 || i16 == -1)) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i16).toString());
        }
        if (i16 == -1 && uVar != uVar3) {
            z16 = false;
        }
        if (!z16) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i16 == -1) {
            uVar2 = zk5.u.DROP_OLDEST;
            i18 = 0;
        } else {
            i18 = i16;
            uVar2 = uVar;
        }
        return jVar instanceof al5.h0 ? al5.g0.a((al5.h0) jVar, null, i18, uVar2, 1, null) : new al5.o(jVar, null, i18, uVar2, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(kotlinx.coroutines.flow.j r4, kotlinx.coroutines.flow.k r5, kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.n0
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.n0 r0 = (kotlinx.coroutines.flow.n0) r0
            int r1 = r0.f292975f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292975f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.n0 r0 = new kotlinx.coroutines.flow.n0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f292974e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292975f
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f292973d
            kotlin.jvm.internal.h0 r4 = (kotlin.jvm.internal.h0) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2b
            goto L4e
        L2b:
            r5 = move-exception
            r1 = r5
            goto L53
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.h0 r6 = new kotlin.jvm.internal.h0
            r6.<init>()
            kotlinx.coroutines.flow.p0 r2 = new kotlinx.coroutines.flow.p0     // Catch: java.lang.Throwable -> L50
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L50
            r0.f292973d = r6     // Catch: java.lang.Throwable -> L50
            r0.f292975f = r3     // Catch: java.lang.Throwable -> L50
            java.lang.Object r4 = r4.a(r2, r0)     // Catch: java.lang.Throwable -> L50
            if (r4 != r1) goto L4e
            goto L8d
        L4e:
            r1 = 0
            goto L8d
        L50:
            r4 = move-exception
            r1 = r4
            r4 = r6
        L53:
            java.lang.Object r4 = r4.f292782d
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5 = 0
            if (r4 == 0) goto L62
            boolean r6 = kotlin.jvm.internal.o.b(r4, r1)
            if (r6 == 0) goto L62
            r6 = r3
            goto L63
        L62:
            r6 = r5
        L63:
            if (r6 != 0) goto L9a
            th5.l r6 = r0.getContext()
            kotlinx.coroutines.p2 r0 = kotlinx.coroutines.p2.f293217d
            th5.i r6 = r6.get(r0)
            kotlinx.coroutines.q2 r6 = (kotlinx.coroutines.q2) r6
            if (r6 == 0) goto L89
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            boolean r0 = r6.P()
            if (r0 != 0) goto L7c
            goto L89
        L7c:
            java.util.concurrent.CancellationException r6 = r6.C()
            boolean r6 = kotlin.jvm.internal.o.b(r6, r1)
            if (r6 == 0) goto L87
            goto L88
        L87:
            r3 = r5
        L88:
            r5 = r3
        L89:
            if (r5 != 0) goto L9a
            if (r4 != 0) goto L8e
        L8d:
            return r1
        L8e:
            boolean r5 = r1 instanceof java.util.concurrent.CancellationException
            if (r5 == 0) goto L96
            oh5.a.a(r4, r1)
            throw r4
        L96:
            oh5.a.a(r1, r4)
            throw r1
        L9a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.l.d(kotlinx.coroutines.flow.j, kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object e(j jVar, di5.p pVar, Continuation continuation) {
        int i16 = j1.f292947a;
        Object objA = c(new al5.t(new i1(pVar, null), jVar, th5.m.f364638d, -2, zk5.u.SUSPEND), 0, null, 2, null).a(al5.j0.f4213d, continuation);
        uh5.a aVar = uh5.a.f373049d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (objA != aVar) {
            objA = f0Var;
        }
        return objA == aVar ? objA : f0Var;
    }

    public static final j f(zk5.t0 t0Var) {
        return new e(t0Var, true, null, 0, null, 28, null);
    }

    public static final j g(j jVar, long j16) {
        if (j16 >= 0) {
            return j16 == 0 ? jVar : new al5.e0(new b0(new v(j16), jVar, null));
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
    }

    public static final j h(j jVar) {
        int i16 = e0.f292887a;
        if (jVar instanceof e3) {
            return jVar;
        }
        d0 d0Var = d0.f292877d;
        c0 c0Var = c0.f292866d;
        if (jVar instanceof i) {
            i iVar = (i) jVar;
            if (iVar.f292932e == d0Var && iVar.f292933f == c0Var) {
                return jVar;
            }
        }
        return new i(jVar, d0Var, c0Var);
    }

    public static final j i(j jVar, int i16) {
        if (i16 >= 0) {
            return new q0(jVar, i16);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i16).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x005e, code lost:
    
        if (r6.a(r2, r0) == r1) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object j(kotlinx.coroutines.flow.j r6, di5.p r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.o1
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.o1 r0 = (kotlinx.coroutines.flow.o1) r0
            int r1 = r0.f292999h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292999h = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.o1 r0 = new kotlinx.coroutines.flow.o1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f292998g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292999h
            kotlinx.coroutines.internal.l0 r3 = al5.k0.f4218a
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 != r4) goto L3b
            java.lang.Object r6 = r0.f292997f
            kotlinx.coroutines.flow.m1 r6 = (kotlinx.coroutines.flow.m1) r6
            java.lang.Object r7 = r0.f292996e
            kotlin.jvm.internal.h0 r7 = (kotlin.jvm.internal.h0) r7
            java.lang.Object r0 = r0.f292995d
            di5.p r0 = (di5.p) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: al5.a -> L35
            goto L6a
        L35:
            r8 = move-exception
            r5 = r8
            r8 = r7
            r7 = r0
            r0 = r5
            goto L64
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.h0 r8 = new kotlin.jvm.internal.h0
            r8.<init>()
            r8.f292782d = r3
            kotlinx.coroutines.flow.m1 r2 = new kotlinx.coroutines.flow.m1
            r2.<init>(r7, r8)
            r0.f292995d = r7     // Catch: al5.a -> L61
            r0.f292996e = r8     // Catch: al5.a -> L61
            r0.f292997f = r2     // Catch: al5.a -> L61
            r0.f292999h = r4     // Catch: al5.a -> L61
            java.lang.Object r6 = r6.a(r2, r0)     // Catch: al5.a -> L61
            if (r6 != r1) goto L68
            goto L6e
        L61:
            r6 = move-exception
            r0 = r6
            r6 = r2
        L64:
            kotlinx.coroutines.flow.k r1 = r0.f4170d
            if (r1 != r6) goto L83
        L68:
            r0 = r7
            r7 = r8
        L6a:
            java.lang.Object r1 = r7.f292782d
            if (r1 == r3) goto L6f
        L6e:
            return r1
        L6f:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Expected at least one element matching the predicate "
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L83:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.l.j(kotlinx.coroutines.flow.j, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object k(kotlinx.coroutines.flow.j r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.n1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.n1 r0 = (kotlinx.coroutines.flow.n1) r0
            int r1 = r0.f292979g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292979g = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.n1 r0 = new kotlinx.coroutines.flow.n1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f292978f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292979g
            kotlinx.coroutines.internal.l0 r3 = al5.k0.f4218a
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r5 = r0.f292977e
            kotlinx.coroutines.flow.k1 r5 = (kotlinx.coroutines.flow.k1) r5
            java.lang.Object r0 = r0.f292976d
            kotlin.jvm.internal.h0 r0 = (kotlin.jvm.internal.h0) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: al5.a -> L31
            goto L61
        L31:
            r6 = move-exception
            goto L5d
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.h0 r6 = new kotlin.jvm.internal.h0
            r6.<init>()
            r6.f292782d = r3
            kotlinx.coroutines.flow.k1 r2 = new kotlinx.coroutines.flow.k1
            r2.<init>(r6)
            r0.f292976d = r6     // Catch: al5.a -> L59
            r0.f292977e = r2     // Catch: al5.a -> L59
            r0.f292979g = r4     // Catch: al5.a -> L59
            java.lang.Object r5 = r5.a(r2, r0)     // Catch: al5.a -> L59
            if (r5 != r1) goto L57
            goto L65
        L57:
            r0 = r6
            goto L61
        L59:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r2
        L5d:
            kotlinx.coroutines.flow.k r1 = r6.f4170d
            if (r1 != r5) goto L6e
        L61:
            java.lang.Object r1 = r0.f292782d
            if (r1 == r3) goto L66
        L65:
            return r1
        L66:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element"
            r5.<init>(r6)
            throw r5
        L6e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.l.k(kotlinx.coroutines.flow.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static j l(j jVar, int i16, di5.p pVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = j1.f292947a;
        } else {
            int i18 = j1.f292947a;
        }
        int i19 = i16;
        e1 e1Var = new e1(jVar, pVar);
        if (i19 > 0) {
            return i19 == 1 ? new f1(e1Var) : new al5.l(e1Var, i19, th5.m.f364638d, -2, zk5.u.SUSPEND);
        }
        throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i19).toString());
    }

    public static final j m(j jVar, th5.l lVar) {
        int i16 = kotlinx.coroutines.q2.K0;
        if (lVar.get(kotlinx.coroutines.p2.f293217d) == null) {
            return kotlin.jvm.internal.o.b(lVar, th5.m.f364638d) ? jVar : jVar instanceof al5.h0 ? al5.g0.a((al5.h0) jVar, lVar, 0, null, 6, null) : new al5.o(jVar, lVar, 0, null, 12, null);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + lVar).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object n(kotlinx.coroutines.flow.j r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.p1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.p1 r0 = (kotlinx.coroutines.flow.p1) r0
            int r1 = r0.f293012f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293012f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.p1 r0 = new kotlinx.coroutines.flow.p1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f293011e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293012f
            kotlinx.coroutines.internal.l0 r3 = al5.k0.f4218a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r5 = r0.f293010d
            kotlin.jvm.internal.h0 r5 = (kotlin.jvm.internal.h0) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.h0 r6 = new kotlin.jvm.internal.h0
            r6.<init>()
            r6.f292782d = r3
            kotlinx.coroutines.flow.q1 r2 = new kotlinx.coroutines.flow.q1
            r2.<init>(r6)
            r0.f293010d = r6
            r0.f293012f = r4
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L4f
            goto L54
        L4f:
            r5 = r6
        L50:
            java.lang.Object r1 = r5.f292782d
            if (r1 == r3) goto L55
        L54:
            return r1
        L55:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.l.n(kotlinx.coroutines.flow.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final kotlinx.coroutines.q2 o(j jVar, kotlinx.coroutines.x0 x0Var) {
        return kotlinx.coroutines.l.d(x0Var, null, null, new u(jVar, null), 3, null);
    }

    public static final e3 p(j jVar, kotlinx.coroutines.x0 x0Var, v2 v2Var, Object obj) {
        t2 t2Var;
        al5.g gVar;
        j jVarH;
        zk5.w.f445998o1.getClass();
        int i16 = zk5.v.f445997b;
        if (1 >= i16) {
            i16 = 1;
        }
        int i17 = i16 - 1;
        boolean z16 = jVar instanceof al5.g;
        zk5.u uVar = zk5.u.SUSPEND;
        if (!z16 || (jVarH = (gVar = (al5.g) jVar).h()) == null) {
            t2Var = new t2(jVar, i17, uVar, th5.m.f364638d);
        } else {
            zk5.u uVar2 = gVar.f4202f;
            int i18 = gVar.f4201e;
            if (i18 != -3 && i18 != -2 && i18 != 0) {
                i17 = i18;
            } else if (uVar2 != uVar || i18 == 0) {
                i17 = 0;
            }
            t2Var = new t2(jVarH, i17, uVar2, gVar.f4200d);
        }
        i2 i2VarA = h3.a(obj);
        j jVar2 = t2Var.f293057a;
        int i19 = v2.f293076a;
        return new k2(i2VarA, kotlinx.coroutines.l.c(x0Var, t2Var.f293058b, kotlin.jvm.internal.o.b(v2Var, u2.f293069a) ? kotlinx.coroutines.z0.DEFAULT : kotlinx.coroutines.z0.UNDISPATCHED, new t1(v2Var, jVar2, i2VarA, obj, null)));
    }

    public static final j q(j jVar, int i16) {
        if (i16 > 0) {
            return new y0(jVar, i16);
        }
        throw new IllegalArgumentException(("Requested element count " + i16 + " should be positive").toString());
    }
}
