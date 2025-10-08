package x0;

/* loaded from: classes12.dex */
public final class h2 implements f2, i3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3.f f418764d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f418765e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f418766f;

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f418767g;

    public h2(i3.f density) {
        kotlin.jvm.internal.o.g(density, "density");
        this.f418764d = density;
        this.f418767g = new kotlinx.coroutines.sync.k(false);
    }

    @Override // i3.f
    public long A(long j16) {
        return this.f418764d.A(j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return this.f418764d.D(f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return this.f418764d.J(f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return this.f418764d.M(j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return this.f418764d.Q(f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof x0.g2
            if (r0 == 0) goto L13
            r0 = r5
            x0.g2 r0 = (x0.g2) r0
            int r1 = r0.f418736g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418736g = r1
            goto L18
        L13:
            x0.g2 r0 = new x0.g2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f418734e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f418736g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f418733d
            x0.h2 r0 = (x0.h2) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4d
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = r4.f418765e
            if (r5 != 0) goto L4c
            boolean r5 = r4.f418766f
            if (r5 != 0) goto L4c
            kotlinx.coroutines.sync.d r5 = r4.f418767g
            r0.f418733d = r4
            r0.f418736g = r3
            r2 = 0
            java.lang.Object r5 = kotlinx.coroutines.sync.c.a(r5, r2, r0, r3, r2)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r0 = r4
        L4d:
            boolean r5 = r0.f418765e
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.h2.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i3.f
    public long d(long j16) {
        return this.f418764d.d(j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f418764d.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f418764d.getFontScale();
    }

    @Override // i3.f
    public float r(int i16) {
        return this.f418764d.r(i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return this.f418764d.s(f16);
    }
}
