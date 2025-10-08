package eb5;

import kotlinx.coroutines.p1;

/* loaded from: classes14.dex */
public final class a1 {
    public wa5.n A;
    public wa5.n B;
    public long C;
    public wa5.n D;
    public db5.i0 E;
    public wa5.n F;
    public int G;
    public n H;
    public m I;

    /* renamed from: J, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f220150J;

    /* renamed from: a, reason: collision with root package name */
    public final wa5.k f220151a;

    /* renamed from: b, reason: collision with root package name */
    public final String f220152b;

    /* renamed from: c, reason: collision with root package name */
    public final a f220153c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f220154d;

    /* renamed from: e, reason: collision with root package name */
    public long f220155e;

    /* renamed from: f, reason: collision with root package name */
    public long f220156f;

    /* renamed from: g, reason: collision with root package name */
    public long f220157g;

    /* renamed from: h, reason: collision with root package name */
    public db5.n f220158h;

    /* renamed from: i, reason: collision with root package name */
    public db5.b f220159i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f220160j;

    /* renamed from: k, reason: collision with root package name */
    public db5.e0 f220161k;

    /* renamed from: l, reason: collision with root package name */
    public final db5.h0 f220162l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f220163m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f220164n;

    /* renamed from: o, reason: collision with root package name */
    public final db5.y f220165o;

    /* renamed from: p, reason: collision with root package name */
    public db5.d f220166p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f220167q;

    /* renamed from: r, reason: collision with root package name */
    public final db5.f f220168r;

    /* renamed from: s, reason: collision with root package name */
    public wa5.v f220169s;

    /* renamed from: t, reason: collision with root package name */
    public wa5.v f220170t;

    /* renamed from: u, reason: collision with root package name */
    public wa5.v f220171u;

    /* renamed from: v, reason: collision with root package name */
    public float f220172v;

    /* renamed from: w, reason: collision with root package name */
    public float f220173w;

    /* renamed from: x, reason: collision with root package name */
    public float f220174x;

    /* renamed from: y, reason: collision with root package name */
    public wa5.n f220175y;

    /* renamed from: z, reason: collision with root package name */
    public wa5.n f220176z;

    public a1(wa5.k logger, String module, a animationAdapter, di5.l onTransformChanged) {
        kotlin.jvm.internal.o.g(logger, "logger");
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(animationAdapter, "animationAdapter");
        kotlin.jvm.internal.o.g(onTransformChanged, "onTransformChanged");
        this.f220151a = logger;
        this.f220152b = module;
        this.f220153c = animationAdapter;
        this.f220154d = onTransformChanged;
        int i16 = wa5.g.f390239c;
        long j16 = wa5.g.f390238b;
        this.f220155e = j16;
        this.f220156f = j16;
        this.f220157g = j16;
        int i17 = db5.n.f209879a;
        this.f220158h = db5.m.f209873b;
        int i18 = db5.b.f209847a;
        this.f220159i = db5.a.f209841e;
        db5.h0.f209868a.getClass();
        this.f220162l = db5.f0.f209864b;
        this.f220164n = true;
        db5.y yVar = db5.y.f209892b;
        this.f220165o = db5.y.f209892b;
        this.f220168r = db5.f.f209858e;
        wa5.v vVar = wa5.v.f390267f;
        wa5.v vVar2 = wa5.v.f390267f;
        this.f220169s = vVar2;
        this.f220170t = vVar2;
        this.f220171u = vVar2;
        this.f220172v = 1.0f;
        this.f220173w = 1.0f;
        this.f220174x = 1.0f;
        wa5.n nVar = wa5.n.f390254e;
        this.f220175y = nVar;
        this.f220176z = nVar;
        this.A = nVar;
        this.B = nVar;
        this.C = wa5.s.b(wa5.q.f390259b);
        this.D = nVar;
        db5.i0 i0Var = db5.i0.f209869c;
        this.E = db5.i0.f209869c;
        this.F = nVar;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        this.f220150J = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(eb5.a1 r6, wa5.v r7, java.lang.Integer r8, db5.d r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r6.getClass()
            boolean r0 = r11 instanceof eb5.q
            if (r0 == 0) goto L16
            r0 = r11
            eb5.q r0 = (eb5.q) r0
            int r1 = r0.f220329i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f220329i = r1
            goto L1b
        L16:
            eb5.q r0 = new eb5.q
            r0.<init>(r6, r11)
        L1b:
            java.lang.Object r11 = r0.f220327g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f220329i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 != r4) goto L3b
            java.lang.Object r6 = r0.f220326f
            r10 = r6
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r6 = r0.f220325e
            r8 = r6
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.Object r6 = r0.f220324d
            eb5.a1 r6 = (eb5.a1) r6
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L39
            goto L79
        L39:
            r7 = move-exception
            goto L8b
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            kotlin.ResultKt.throwOnFailure(r11)
            if (r9 != 0) goto L4a
            db5.d r9 = r6.f220166p
        L4a:
            wa5.v r11 = r6.f220170t
            if (r8 == 0) goto L55
            int r2 = r8.intValue()
            r6.f(r2)
        L55:
            wa5.k r2 = r6.f220151a     // Catch: java.lang.Throwable -> L39
            eb5.r r5 = new eb5.r     // Catch: java.lang.Throwable -> L39
            r5.<init>(r6, r10)     // Catch: java.lang.Throwable -> L39
            r2.a(r5)     // Catch: java.lang.Throwable -> L39
            eb5.a r2 = r6.f220153c     // Catch: java.lang.Throwable -> L39
            eb5.t r5 = new eb5.t     // Catch: java.lang.Throwable -> L39
            r5.<init>(r11, r7, r6, r10)     // Catch: java.lang.Throwable -> L39
            eb5.u r7 = eb5.u.f220348d     // Catch: java.lang.Throwable -> L39
            r0.f220324d = r6     // Catch: java.lang.Throwable -> L39
            r0.f220325e = r8     // Catch: java.lang.Throwable -> L39
            r0.f220326f = r10     // Catch: java.lang.Throwable -> L39
            r0.f220329i = r4     // Catch: java.lang.Throwable -> L39
            cb5.p0 r2 = (cb5.p0) r2     // Catch: java.lang.Throwable -> L39
            java.lang.Object r7 = r2.a(r9, r5, r7, r0)     // Catch: java.lang.Throwable -> L39
            if (r7 != r1) goto L79
            goto L8a
        L79:
            wa5.k r7 = r6.f220151a     // Catch: java.lang.Throwable -> L39
            eb5.v r9 = new eb5.v     // Catch: java.lang.Throwable -> L39
            r9.<init>(r6, r10)     // Catch: java.lang.Throwable -> L39
            r7.a(r9)     // Catch: java.lang.Throwable -> L39
            if (r8 == 0) goto L88
            r6.f(r3)
        L88:
            oh5.f0 r1 = oh5.f0.f319900a
        L8a:
            return r1
        L8b:
            if (r8 == 0) goto L90
            r6.f(r3)
        L90:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: eb5.a1.a(eb5.a1, wa5.v, java.lang.Integer, db5.d, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x042e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(eb5.a1 r56, java.lang.String r57, boolean r58, int r59, java.lang.Object r60) {
        /*
            Method dump skipped, instructions count: 1928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eb5.a1.e(eb5.a1, java.lang.String, boolean, int, java.lang.Object):void");
    }

    public final db5.f b() {
        long j16 = this.f220155e;
        db5.f fVar = this.f220168r;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        if (!(fVar.f209859a <= 0.0f && fVar.f209860b <= 0.0f && fVar.f209861c <= 0.0f && fVar.f209862d <= 0.0f)) {
            return fVar;
        }
        wa5.h.c(j16);
        return db5.f.f209858e;
    }

    public final long c(long j16, float f16) {
        db5.f fVar;
        long j17 = this.f220155e;
        long j18 = this.f220156f;
        db5.n nVar = this.f220158h;
        db5.b bVar = this.f220159i;
        boolean z16 = this.f220160j;
        boolean z17 = this.f220167q;
        db5.f fVarB = b();
        Boolean boolValueOf = Boolean.valueOf(this.f220160j);
        if (boolValueOf == null || boolValueOf.booleanValue()) {
            fVar = new db5.f(fVarB.f209861c, fVarB.f209860b, fVarB.f209859a, fVarB.f209862d);
        } else {
            fVar = fVarB;
        }
        wa5.e eVarD = wa5.o.d(b1.f(j17, j18, nVar, bVar, z16, 0, f16, z17, fVar));
        return wa5.m.b(j16, new wa5.n(eVarD.f390234a, eVarD.f390235b, eVarD.f390236c, eVarD.f390237d));
    }

    public final float d(float f16, boolean z16) {
        float fC = this.f220172v / this.f220169s.c();
        float fC2 = this.f220174x / this.f220169s.c();
        if (!z16) {
            return ji5.p.e(f16, fC, fC2);
        }
        float fC3 = this.f220170t.c();
        if (f16 > fC2) {
            float f17 = f16 - fC3;
            float f18 = 2.0f * fC2;
            if (f16 >= f18) {
                return f18;
            }
            return fC3 + (f17 * (1 - ((f16 - fC2) / (f18 - fC2))) * 0.5f);
        }
        if (f16 >= fC) {
            return f16;
        }
        float f19 = f16 - fC3;
        float f26 = fC / 2.0f;
        if (f16 <= f26) {
            return f26;
        }
        return fC3 + (f19 * (1 - ((f16 - fC) / (f26 - fC))) * 0.5f);
    }

    public final void f(int i16) {
        wa5.b.d();
        this.G = i16;
        this.f220154d.invoke(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eb5.a1.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(long r14, boolean r16, db5.d r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eb5.a1.h(long, boolean, db5.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long i(long j16) {
        wa5.b.d();
        long j17 = this.f220155e;
        wa5.g gVar = new wa5.g(j17);
        if (!wa5.h.c(j17)) {
            gVar = null;
        }
        if (gVar == null) {
            return wa5.l.f390250b;
        }
        long j18 = gVar.f390240a;
        long j19 = this.f220156f;
        wa5.g gVar2 = wa5.h.c(j19) ? new wa5.g(j19) : null;
        if (gVar2 == null) {
            return wa5.l.f390250b;
        }
        wa5.v vVar = this.f220170t;
        db5.n contentScale = this.f220158h;
        db5.b alignment = this.f220159i;
        boolean z16 = this.f220160j;
        float fC = vVar.c();
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        if (!wa5.h.b(j18)) {
            long j26 = gVar2.f390240a;
            if (!wa5.h.b(j26)) {
                long jA = wa5.h.b(j18) ? wa5.l.f390250b : wa5.l.a(wa5.l.d(j16, vVar.f390269b), fC);
                if (wa5.h.b(j18) || wa5.h.b(j26)) {
                    return wa5.l.f390250b;
                }
                long jD = wa5.h.d(j26, 0);
                wa5.n nVarB = b1.b(j18, jD, contentScale, alignment, z16, 0);
                long jD2 = wa5.l.d(jA, wa5.m.a(nVarB.f390255a, nVarB.f390256b));
                long jA2 = contentScale.a(wa5.h.g(jD), wa5.h.g(j18));
                long jA3 = wa5.m.a(wa5.l.b(jD2) / wa5.q.b(jA2), wa5.l.c(jD2) / wa5.q.c(jA2));
                long jG = wa5.h.g(jD);
                return wa5.m.c(wa5.m.b(jA3, new wa5.n(0.0f, 0.0f, wa5.t.b(jG), wa5.t.a(jG))), wa5.h.g(j26), 0);
            }
        }
        return wa5.l.f390250b;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(wa5.v r29) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eb5.a1.j(wa5.v):void");
    }
}
