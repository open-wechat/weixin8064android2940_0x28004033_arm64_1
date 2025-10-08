package cm0;

import ql0.b0;

/* loaded from: classes13.dex */
public final class p implements b0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f25096d;

    /* renamed from: e, reason: collision with root package name */
    public final am0.k f25097e;

    /* renamed from: f, reason: collision with root package name */
    public um0.h f25098f;

    /* renamed from: g, reason: collision with root package name */
    public rm0.f f25099g;

    /* renamed from: h, reason: collision with root package name */
    public rm0.a f25100h;

    /* renamed from: i, reason: collision with root package name */
    public rm0.a f25101i;

    /* renamed from: m, reason: collision with root package name */
    public ql0.c f25102m;

    /* renamed from: n, reason: collision with root package name */
    public lm0.c f25103n;

    /* renamed from: o, reason: collision with root package name */
    public lm0.c f25104o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f25105p;

    /* renamed from: q, reason: collision with root package name */
    public long f25106q;

    /* renamed from: r, reason: collision with root package name */
    public long f25107r;

    /* renamed from: s, reason: collision with root package name */
    public long f25108s;

    public p(int i16, am0.k sizeParameter) {
        kotlin.jvm.internal.o.g(sizeParameter, "sizeParameter");
        this.f25096d = i16;
        this.f25097e = sizeParameter;
        this.f25105p = tl0.a.f365394a.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(lm0.c r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof cm0.d
            if (r0 == 0) goto L13
            r0 = r6
            cm0.d r0 = (cm0.d) r0
            int r1 = r0.f25051g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25051g = r1
            goto L18
        L13:
            cm0.d r0 = new cm0.d
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f25049e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25051g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f25048d
            cm0.p r5 = (cm0.p) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            cm0.e r6 = new cm0.e
            r2 = 0
            r6.<init>(r4, r5, r2)
            r0.f25048d = r4
            r0.f25051g = r3
            java.lang.Object r6 = r4.m(r6, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r5 = r4
        L48:
            java.lang.Number r6 = (java.lang.Number) r6
            long r0 = r6.longValue()
            long r2 = r5.f25107r
            long r2 = r2 + r0
            r5.f25107r = r2
            lm0.c r5 = r5.f25103n
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.i(lm0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof cm0.f
            if (r0 == 0) goto L13
            r0 = r6
            cm0.f r0 = (cm0.f) r0
            int r1 = r0.f25059g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25059g = r1
            goto L18
        L13:
            cm0.f r0 = new cm0.f
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f25057e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25059g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r0 = r0.f25056d
            cm0.p r0 = (cm0.p) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L69
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = "MicroMsg.Camera.CameraRenderPipeline"
            java.lang.String r2 = "release"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r4)
            rm0.f r6 = r5.f25099g
            if (r6 == 0) goto L45
            r6.n()
        L45:
            r5.f25099g = r4
            rm0.a r6 = r5.f25100h
            if (r6 == 0) goto L4e
            r6.n()
        L4e:
            r5.f25100h = r4
            rm0.a r6 = r5.f25101i
            if (r6 == 0) goto L57
            r6.n()
        L57:
            r5.f25101i = r4
            ql0.c r6 = r5.f25102m
            if (r6 == 0) goto L68
            r0.f25056d = r5
            r0.f25059g = r3
            java.lang.Object r6 = r6.f(r0)
            if (r6 != r1) goto L68
            return r1
        L68:
            r0 = r5
        L69:
            lm0.c r6 = r0.f25104o
            if (r6 == 0) goto L70
            r6.close()
        L70:
            r0.f25104o = r4
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(lm0.c r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof cm0.g
            if (r0 == 0) goto L13
            r0 = r10
            cm0.g r0 = (cm0.g) r0
            int r1 = r0.f25064h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25064h = r1
            goto L18
        L13:
            cm0.g r0 = new cm0.g
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f25062f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25064h
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4c
            if (r2 == r6) goto L44
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r10)
            goto L88
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.f25061e
            cm0.p r9 = (cm0.p) r9
            java.lang.Object r2 = r0.f25060d
            cm0.p r2 = (cm0.p) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L75
        L44:
            java.lang.Object r9 = r0.f25060d
            cm0.p r9 = (cm0.p) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5b
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.f25060d = r8
            r0.f25064h = r6
            java.lang.Object r10 = r8.o(r9, r0)
            if (r10 != r1) goto L5a
            return r1
        L5a:
            r9 = r8
        L5b:
            lm0.c r10 = (lm0.c) r10
            if (r10 != 0) goto L67
            java.lang.String r9 = "MicroMsg.Camera.CameraRenderPipeline"
            java.lang.String r10 = "renderFormat return null"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r10, r7)
            return r3
        L67:
            r0.f25060d = r9
            r0.f25061e = r9
            r0.f25064h = r5
            java.lang.Object r10 = r9.i(r10, r0)
            if (r10 != r1) goto L74
            return r1
        L74:
            r2 = r9
        L75:
            lm0.c r10 = (lm0.c) r10
            r9.f25103n = r10
            lm0.c r9 = r2.f25103n
            r0.f25060d = r7
            r0.f25061e = r7
            r0.f25064h = r4
            java.lang.Object r9 = r2.p(r9, r0)
            if (r9 != r1) goto L88
            return r1
        L88:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.k(lm0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(byte[] r9, int r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof cm0.h
            if (r0 == 0) goto L13
            r0 = r12
            cm0.h r0 = (cm0.h) r0
            int r1 = r0.f25069h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25069h = r1
            goto L18
        L13:
            cm0.h r0 = new cm0.h
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.f25067f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25069h
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4c
            if (r2 == r6) goto L44
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r12)
            goto L88
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.f25066e
            cm0.p r9 = (cm0.p) r9
            java.lang.Object r10 = r0.f25065d
            cm0.p r10 = (cm0.p) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L75
        L44:
            java.lang.Object r9 = r0.f25065d
            cm0.p r9 = (cm0.p) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5b
        L4c:
            kotlin.ResultKt.throwOnFailure(r12)
            r0.f25065d = r8
            r0.f25069h = r6
            java.lang.Object r12 = r8.q(r9, r10, r11, r0)
            if (r12 != r1) goto L5a
            return r1
        L5a:
            r9 = r8
        L5b:
            lm0.c r12 = (lm0.c) r12
            if (r12 != 0) goto L67
            java.lang.String r9 = "MicroMsg.Camera.CameraRenderPipeline"
            java.lang.String r10 = "renderFormat return null"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r10, r7)
            return r3
        L67:
            r0.f25065d = r9
            r0.f25066e = r9
            r0.f25069h = r5
            java.lang.Object r12 = r9.i(r12, r0)
            if (r12 != r1) goto L74
            return r1
        L74:
            r10 = r9
        L75:
            lm0.c r12 = (lm0.c) r12
            r9.f25103n = r12
            lm0.c r9 = r10.f25103n
            r0.f25065d = r7
            r0.f25066e = r7
            r0.f25069h = r4
            java.lang.Object r9 = r10.p(r9, r0)
            if (r9 != r1) goto L88
            return r1
        L88:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.l(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m(di5.l r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof cm0.i
            if (r0 == 0) goto L13
            r0 = r8
            cm0.i r0 = (cm0.i) r0
            int r1 = r0.f25074h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25074h = r1
            goto L18
        L13:
            cm0.i r0 = new cm0.i
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f25072f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25074h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r1 = r0.f25071e
            java.lang.Object r7 = r0.f25070d
            cm0.p r7 = (cm0.p) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            long r4 = java.lang.System.currentTimeMillis()
            r0.f25070d = r6
            r0.f25071e = r4
            r0.f25074h = r3
            java.lang.Object r7 = r7.invoke(r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            r7 = r6
            r1 = r4
        L4b:
            boolean r7 = r7.f25105p
            if (r7 == 0) goto L52
            android.opengl.GLES20.glFinish()
        L52:
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r1
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.m(di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(lm0.c r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof cm0.j
            if (r0 == 0) goto L13
            r0 = r7
            cm0.j r0 = (cm0.j) r0
            int r1 = r0.f25079h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25079h = r1
            goto L18
        L13:
            cm0.j r0 = new cm0.j
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f25077f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25079h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f25076e
            lm0.c r6 = (lm0.c) r6
            java.lang.Object r0 = r0.f25075d
            cm0.p r0 = (cm0.p) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = 0
            if (r6 != 0) goto L3e
            return r7
        L3e:
            cm0.k r2 = new cm0.k
            r2.<init>(r5, r6, r7)
            r0.f25075d = r5
            r0.f25076e = r6
            r0.f25079h = r3
            java.lang.Object r7 = r5.m(r2, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            r0 = r5
        L51:
            java.lang.Number r7 = (java.lang.Number) r7
            long r1 = r7.longValue()
            long r3 = r0.f25106q
            long r3 = r3 + r1
            r0.f25106q = r3
            rm0.a r7 = r0.f25100h
            if (r7 == 0) goto L66
            lm0.c r7 = r7.f346939i
            if (r7 != 0) goto L65
            goto L66
        L65:
            r6 = r7
        L66:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.o(lm0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(lm0.c r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof cm0.l
            if (r0 == 0) goto L13
            r0 = r10
            cm0.l r0 = (cm0.l) r0
            int r1 = r0.f25085g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25085g = r1
            goto L18
        L13:
            cm0.l r0 = new cm0.l
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f25083e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25085g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r9 = r0.f25082d
            cm0.p r9 = (cm0.p) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4d
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r9 != 0) goto L3b
            return r3
        L3b:
            cm0.m r10 = new cm0.m
            r2 = 0
            r10.<init>(r8, r9, r2)
            r0.f25082d = r8
            r0.f25085g = r4
            java.lang.Object r10 = r8.m(r10, r0)
            if (r10 != r1) goto L4c
            return r1
        L4c:
            r9 = r8
        L4d:
            java.lang.Number r10 = (java.lang.Number) r10
            long r0 = r10.longValue()
            long r4 = r9.f25108s
            long r4 = r4 + r0
            r9.f25108s = r4
            dm0.a r10 = dm0.a.f214982a
            long r0 = r9.f25106q
            long r6 = r9.f25107r
            int r9 = r9.f25096d
            com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct r9 = r10.a(r9)
            if (r9 == 0) goto L6c
            r9.f52851q = r0
            r9.f52852r = r6
            r9.f52853s = r4
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.p(lm0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q(byte[] r11, int r12, int r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof cm0.n
            if (r0 == 0) goto L13
            r0 = r14
            cm0.n r0 = (cm0.n) r0
            int r1 = r0.f25091g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25091g = r1
            goto L18
        L13:
            cm0.n r0 = new cm0.n
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f25089e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f25091g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r11 = r0.f25088d
            cm0.p r11 = (cm0.p) r11
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4d
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            cm0.o r14 = new cm0.o
            r9 = 0
            r4 = r14
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f25088d = r10
            r0.f25091g = r3
            java.lang.Object r14 = r10.m(r14, r0)
            if (r14 != r1) goto L4c
            return r1
        L4c:
            r11 = r10
        L4d:
            java.lang.Number r14 = (java.lang.Number) r14
            long r12 = r14.longValue()
            long r0 = r11.f25106q
            long r0 = r0 + r12
            r11.f25106q = r0
            rm0.f r11 = r11.f25099g
            if (r11 == 0) goto L5f
            lm0.c r11 = r11.f346939i
            goto L60
        L5f:
            r11 = 0
        L60:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: cm0.p.q(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ql0.b0
    public void setCustomRender(ql0.c cVar) {
        this.f25102m = cVar;
    }
}
