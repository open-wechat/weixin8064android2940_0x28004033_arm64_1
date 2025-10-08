package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f257713d;

    /* renamed from: e */
    public final /* synthetic */ v0.d f257714e;

    /* renamed from: f */
    public final /* synthetic */ v f257715f;

    /* renamed from: g */
    public final /* synthetic */ float f257716g;

    /* renamed from: h */
    public final /* synthetic */ y0.m f257717h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v0.d dVar, v vVar, float f16, y0.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f257714e = dVar;
        this.f257715f = vVar;
        this.f257716g = f16;
        this.f257717h = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f257714e, this.f257715f, this.f257716g, this.f257717h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0078 A[PHI: r3
  0x0078: PHI (r3v2 v0.u2) = (r3v1 v0.u2), (r3v1 v0.u2), (r3v1 v0.u2), (r3v3 v0.u2), (r3v3 v0.u2), (r3v3 v0.u2), (r3v3 v0.u2) binds: [B:91:0x0080, B:94:0x0085, B:100:0x0091, B:78:0x0067, B:81:0x006c, B:84:0x0071, B:87:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f257713d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lbb
        L10:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L18:
            kotlin.ResultKt.throwOnFailure(r15)
            v0.d r15 = r14.f257714e
            j1.u2 r15 = r15.f377405e
            j1.p4 r15 = (j1.p4) r15
            java.lang.Object r15 = r15.getValue()
            i3.h r15 = (i3.h) r15
            float r15 = r15.f266497d
            h1.v r1 = r14.f257715f
            float r4 = r1.f257753b
            boolean r4 = i3.h.a(r15, r4)
            r5 = 0
            if (r4 == 0) goto L3c
            y0.r r15 = new y0.r
            long r6 = z1.e.f441007b
            r15.<init>(r6, r5)
            goto L59
        L3c:
            float r4 = r1.f257755d
            boolean r4 = i3.h.a(r15, r4)
            if (r4 == 0) goto L4a
            y0.i r15 = new y0.i
            r15.<init>()
            goto L59
        L4a:
            float r1 = r1.f257756e
            boolean r15 = i3.h.a(r15, r1)
            if (r15 == 0) goto L58
            y0.d r15 = new y0.d
            r15.<init>()
            goto L59
        L58:
            r15 = r5
        L59:
            v0.d r6 = r14.f257714e
            r14.f257713d = r3
            v0.u2 r1 = h1.b0.f257356a
            y0.m r1 = r14.f257717h
            if (r1 == 0) goto L7a
            boolean r15 = r1 instanceof y0.r
            v0.u2 r3 = h1.b0.f257356a
            if (r15 == 0) goto L6a
            goto L78
        L6a:
            boolean r15 = r1 instanceof y0.b
            if (r15 == 0) goto L6f
            goto L78
        L6f:
            boolean r15 = r1 instanceof y0.i
            if (r15 == 0) goto L74
            goto L78
        L74:
            boolean r15 = r1 instanceof y0.d
            if (r15 == 0) goto L94
        L78:
            r5 = r3
            goto L94
        L7a:
            if (r15 == 0) goto L94
            boolean r1 = r15 instanceof y0.r
            v0.u2 r3 = h1.b0.f257357b
            if (r1 == 0) goto L83
            goto L93
        L83:
            boolean r1 = r15 instanceof y0.b
            if (r1 == 0) goto L88
            goto L93
        L88:
            boolean r1 = r15 instanceof y0.i
            if (r1 == 0) goto L8f
            v0.u2 r5 = h1.b0.f257358c
            goto L94
        L8f:
            boolean r15 = r15 instanceof y0.d
            if (r15 == 0) goto L94
        L93:
            goto L78
        L94:
            r8 = r5
            float r15 = r14.f257716g
            if (r8 == 0) goto Lab
            i3.h r7 = new i3.h
            r7.<init>(r15)
            r9 = 0
            r10 = 0
            r12 = 12
            r13 = 0
            r11 = r14
            java.lang.Object r15 = v0.d.b(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto Lb7
            goto Lb8
        Lab:
            i3.h r1 = new i3.h
            r1.<init>(r15)
            java.lang.Object r15 = r6.d(r1, r14)
            if (r15 != r0) goto Lb7
            goto Lb8
        Lb7:
            r15 = r2
        Lb8:
            if (r15 != r0) goto Lbb
            return r0
        Lbb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
