package lj5;

import java.util.Set;
import ph5.o1;

/* loaded from: classes14.dex */
public final class x {

    /* renamed from: b */
    public static final Set f298486b = o1.a(mj5.b.f305634h);

    /* renamed from: c */
    public static final Set f298487c = ph5.z.y0(new mj5.b[]{mj5.b.f305635i, mj5.b.f305638o});

    /* renamed from: d */
    public static final rj5.g f298488d;

    /* renamed from: e */
    public static final rj5.g f298489e;

    /* renamed from: a */
    public gk5.q f298490a;

    static {
        new rj5.g(1, 1, 2);
        f298488d = new rj5.g(1, 1, 11);
        f298489e = new rj5.g(1, 1, 13);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final dk5.s a(ti5.d1 r13, lj5.q0 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "Could not read data from "
            java.lang.String r1 = "descriptor"
            kotlin.jvm.internal.o.g(r13, r1)
            java.lang.String r1 = "kotlinClass"
            kotlin.jvm.internal.o.g(r14, r1)
            r1 = r14
            yi5.g r1 = (yi5.g) r1
            mj5.c r1 = r1.f437113b
            java.lang.String[] r2 = r1.f305643c
            if (r2 != 0) goto L17
            java.lang.String[] r2 = r1.f305644d
        L17:
            r3 = 0
            if (r2 == 0) goto L25
            mj5.b r4 = r1.f305641a
            java.util.Set r5 = lj5.x.f298487c
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L25
            goto L26
        L25:
            r2 = r3
        L26:
            if (r2 != 0) goto L29
            return r3
        L29:
            java.lang.String[] r4 = r1.f305645e
            if (r4 != 0) goto L2e
            return r3
        L2e:
            oh5.l r0 = rj5.j.h(r2, r4)     // Catch: java.lang.Throwable -> L33 uj5.z -> L35
            goto L65
        L33:
            r0 = move-exception
            goto L4f
        L35:
            r2 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L33
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L33
            r0 = r14
            yi5.g r0 = (yi5.g) r0     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r0.b()     // Catch: java.lang.Throwable -> L33
            r5.append(r0)     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L33
            r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L33
            throw r4     // Catch: java.lang.Throwable -> L33
        L4f:
            gk5.q r2 = r12.c()
            gk5.s r2 = r2.f248010c
            r2.getClass()
            rj5.g r2 = r1.f305642b
            rj5.g r4 = r12.e()
            boolean r2 = r2.b(r4)
            if (r2 != 0) goto Lad
            r0 = r3
        L65:
            if (r0 != 0) goto L68
            return r3
        L68:
            java.lang.Object r2 = r0.f319907d
            rj5.h r2 = (rj5.h) r2
            java.lang.Object r0 = r0.f319908e
            nj5.o0 r0 = (nj5.o0) r0
            lj5.b0 r10 = new lj5.b0
            gk5.f0 r7 = r12.d(r14)
            boolean r8 = r12.f(r14)
            ik5.y r9 = r12.b(r14)
            r3 = r10
            r4 = r14
            r5 = r0
            r6 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9)
            ik5.m0 r14 = new ik5.m0
            rj5.g r7 = r1.f305642b
            gk5.q r9 = r12.c()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "scope for "
            r1.<init>(r3)
            r1.append(r10)
            java.lang.String r3 = " in "
            r1.append(r3)
            r1.append(r13)
            java.lang.String r1 = r1.toString()
            lj5.w r11 = lj5.w.f298485d
            r3 = r14
            r4 = r13
            r8 = r10
            r10 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r14
        Lad:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lj5.x.a(ti5.d1, lj5.q0):dk5.s");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ik5.y b(lj5.q0 r4) {
        /*
            r3 = this;
            gk5.q r0 = r3.c()
            gk5.s r0 = r0.f248010c
            r0.getClass()
            yi5.g r4 = (yi5.g) r4
            mj5.c r4 = r4.f437113b
            int r4 = r4.f305647g
            r0 = r4 & 64
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L17
            r0 = r1
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto L25
            r0 = r4 & 32
            if (r0 == 0) goto L20
            r0 = r1
            goto L21
        L20:
            r0 = r2
        L21:
            if (r0 != 0) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L2b
            ik5.y r4 = ik5.y.f270784e
            goto L46
        L2b:
            r0 = r4 & 16
            if (r0 == 0) goto L31
            r0 = r1
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 == 0) goto L3e
            r4 = r4 & 32
            if (r4 == 0) goto L3a
            r4 = r1
            goto L3b
        L3a:
            r4 = r2
        L3b:
            if (r4 != 0) goto L3e
            goto L3f
        L3e:
            r1 = r2
        L3f:
            if (r1 == 0) goto L44
            ik5.y r4 = ik5.y.f270785f
            goto L46
        L44:
            ik5.y r4 = ik5.y.f270783d
        L46:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: lj5.x.b(lj5.q0):ik5.y");
    }

    public final gk5.q c() {
        gk5.q qVar = this.f298490a;
        if (qVar != null) {
            return qVar;
        }
        kotlin.jvm.internal.o.o("components");
        throw null;
    }

    public final gk5.f0 d(q0 q0Var) {
        c().f248010c.getClass();
        yi5.g gVar = (yi5.g) q0Var;
        if (gVar.f437113b.f305642b.b(e())) {
            return null;
        }
        mj5.c cVar = gVar.f437113b;
        rj5.g gVar2 = cVar.f305642b;
        rj5.g gVar3 = rj5.g.f346667g;
        rj5.g gVarE = e();
        rj5.g gVarE2 = e();
        boolean z16 = cVar.f305642b.f346669f;
        gVarE2.getClass();
        rj5.g gVar4 = z16 ? gVar3 : rj5.g.f346668h;
        gVar4.getClass();
        int i16 = gVarE2.f327796b;
        int i17 = gVar4.f327796b;
        if (i17 > i16 || (i17 >= i16 && gVar4.f327797c > gVarE2.f327797c)) {
            gVarE2 = gVar4;
        }
        return new gk5.f0(gVar2, gVar3, gVarE, gVarE2, gVar.b(), gVar.a());
    }

    public final rj5.g e() {
        kotlin.jvm.internal.o.g(c().f248010c, "<this>");
        return rj5.g.f346667g;
    }

    public final boolean f(q0 q0Var) {
        c().f248010c.getClass();
        c().f248010c.getClass();
        mj5.c cVar = ((yi5.g) q0Var).f437113b;
        return ((cVar.f305647g & 2) != 0) && kotlin.jvm.internal.o.b(cVar.f305642b, f298488d);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final gk5.i g(lj5.q0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "Could not read data from "
            java.lang.String r1 = "kotlinClass"
            kotlin.jvm.internal.o.g(r8, r1)
            r1 = r8
            yi5.g r1 = (yi5.g) r1
            mj5.c r1 = r1.f437113b
            java.lang.String[] r2 = r1.f305643c
            if (r2 != 0) goto L12
            java.lang.String[] r2 = r1.f305644d
        L12:
            r3 = 0
            if (r2 == 0) goto L20
            mj5.b r4 = r1.f305641a
            java.util.Set r5 = lj5.x.f298486b
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L20
            goto L21
        L20:
            r2 = r3
        L21:
            if (r2 != 0) goto L24
            return r3
        L24:
            java.lang.String[] r4 = r1.f305645e
            rj5.g r1 = r1.f305642b
            if (r4 != 0) goto L2b
            return r3
        L2b:
            oh5.l r0 = rj5.j.f(r2, r4)     // Catch: java.lang.Throwable -> L30 uj5.z -> L32
            goto L60
        L30:
            r0 = move-exception
            goto L4c
        L32:
            r2 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L30
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L30
            r0 = r8
            yi5.g r0 = (yi5.g) r0     // Catch: java.lang.Throwable -> L30
            java.lang.String r0 = r0.b()     // Catch: java.lang.Throwable -> L30
            r5.append(r0)     // Catch: java.lang.Throwable -> L30
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L30
            r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L30
            throw r4     // Catch: java.lang.Throwable -> L30
        L4c:
            gk5.q r2 = r7.c()
            gk5.s r2 = r2.f248010c
            r2.getClass()
            rj5.g r2 = r7.e()
            boolean r2 = r1.b(r2)
            if (r2 != 0) goto L82
            r0 = r3
        L60:
            if (r0 != 0) goto L63
            return r3
        L63:
            java.lang.Object r2 = r0.f319907d
            rj5.h r2 = (rj5.h) r2
            java.lang.Object r0 = r0.f319908e
            nj5.o r0 = (nj5.o) r0
            lj5.s0 r3 = new lj5.s0
            gk5.f0 r4 = r7.d(r8)
            boolean r5 = r7.f(r8)
            ik5.y r6 = r7.b(r8)
            r3.<init>(r8, r4, r5, r6)
            gk5.i r8 = new gk5.i
            r8.<init>(r2, r0, r1, r3)
            return r8
        L82:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lj5.x.g(lj5.q0):gk5.i");
    }
}
