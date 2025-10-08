package l2;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import q2.c1;

/* loaded from: classes12.dex */
public final class o0 implements c, i3.f, Continuation {

    /* renamed from: d */
    public final Continuation f295217d;

    /* renamed from: e */
    public final /* synthetic */ q0 f295218e;

    /* renamed from: f */
    public kotlinx.coroutines.q f295219f;

    /* renamed from: g */
    public n f295220g;

    /* renamed from: h */
    public final th5.l f295221h;

    /* renamed from: i */
    public final /* synthetic */ q0 f295222i;

    public o0(q0 q0Var, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        this.f295222i = q0Var;
        this.f295217d = completion;
        this.f295218e = q0Var;
        this.f295220g = n.Main;
        this.f295221h = th5.m.f364638d;
    }

    @Override // i3.f
    public long A(long j16) {
        return this.f295218e.A(j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return this.f295218e.D(f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return this.f295218e.J(f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return this.f295218e.M(j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return this.f295218e.Q(f16);
    }

    public Object b(n nVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        this.f295220g = nVar;
        this.f295219f = rVar;
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public long c() {
        q0 q0Var = this.f295222i;
        long jA = q0Var.A(q0Var.f295224f.e());
        o2.z zVar = q0Var.f295283d;
        long j16 = zVar != null ? ((c1) zVar).f316014f : 0L;
        return z1.l.a(Math.max(0.0f, z1.k.d(jA) - ((int) (j16 >> 32))) / 2.0f, Math.max(0.0f, z1.k.b(jA) - i3.q.b(j16)) / 2.0f);
    }

    @Override // i3.f
    public long d(long j16) {
        return this.f295218e.d(j16);
    }

    public final void e(l event, n pass) {
        kotlinx.coroutines.q qVar;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(pass, "pass");
        if (pass != this.f295220g || (qVar = this.f295219f) == null) {
            return;
        }
        this.f295219f = null;
        qVar.resumeWith(Result.m311constructorimpl(event));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlinx.coroutines.q2] */
    /* JADX WARN: Type inference failed for: r12v3, types: [kotlinx.coroutines.q2] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r14v0, types: [di5.p] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g(long r12, di5.p r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof l2.l0
            if (r0 == 0) goto L13
            r0 = r15
            l2.l0 r0 = (l2.l0) r0
            int r1 = r0.f295206g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f295206g = r1
            goto L18
        L13:
            l2.l0 r0 = new l2.l0
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.f295204e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f295206g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r12 = r0.f295203d
            kotlinx.coroutines.q2 r12 = (kotlinx.coroutines.q2) r12
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L2c
            goto L71
        L2c:
            r13 = move-exception
            goto L75
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            kotlin.ResultKt.throwOnFailure(r15)
            r5 = 0
            int r15 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r15 > 0) goto L55
            kotlinx.coroutines.q r15 = r11.f295219f
            if (r15 == 0) goto L55
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            l2.o r2 = new l2.o
            r2.<init>(r12)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m311constructorimpl(r2)
            r15.resumeWith(r2)
        L55:
            l2.q0 r15 = r11.f295222i
            kotlinx.coroutines.x0 r5 = r15.f295231p
            r6 = 0
            r7 = 0
            l2.m0 r8 = new l2.m0
            r8.<init>(r12, r11, r4)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.q2 r12 = kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            r0.f295203d = r12     // Catch: java.lang.Throwable -> L2c
            r0.f295206g = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r15 = r14.invoke(r11, r0)     // Catch: java.lang.Throwable -> L2c
            if (r15 != r1) goto L71
            return r1
        L71:
            kotlinx.coroutines.o2.a(r12, r4, r3, r4)
            return r15
        L75:
            kotlinx.coroutines.o2.a(r12, r4, r3, r4)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.o0.g(long, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return this.f295221h;
    }

    @Override // i3.f
    public float getDensity() {
        return this.f295218e.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f295218e.getFontScale();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(long r5, di5.p r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof l2.n0
            if (r0 == 0) goto L13
            r0 = r8
            l2.n0 r0 = (l2.n0) r0
            int r1 = r0.f295216f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f295216f = r1
            goto L18
        L13:
            l2.n0 r0 = new l2.n0
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f295214d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f295216f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: l2.o -> L3b
            goto L3c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f295216f = r3     // Catch: l2.o -> L3b
            java.lang.Object r8 = r4.g(r5, r7, r0)     // Catch: l2.o -> L3b
            if (r8 != r1) goto L3c
            return r1
        L3b:
            r8 = 0
        L3c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.o0.h(long, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i3.f
    public float r(int i16) {
        return this.f295218e.r(i16);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        q0 q0Var = this.f295222i;
        synchronized (q0Var.f295227i) {
            q0Var.f295227i.k(this);
        }
        this.f295217d.resumeWith(obj);
    }

    @Override // i3.f
    public float s(float f16) {
        return this.f295218e.s(f16);
    }
}
