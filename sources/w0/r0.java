package w0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f388031d;

    /* renamed from: e, reason: collision with root package name */
    public int f388032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1.f f388033f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388034g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c1.f fVar, j1.u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f388033f = fVar;
        this.f388034g = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f388033f, this.f388034g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f388032e
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r6.f388031d
            androidx.compose.foundation.lazy.layout.c0 r0 = (androidx.compose.foundation.lazy.layout.c0) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L11
            goto L50
        L11:
            r7 = move-exception
            goto L5f
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = 0
            j1.u2 r1 = r6.f388034g     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L5b
            androidx.compose.foundation.lazy.layout.d0 r1 = (androidx.compose.foundation.lazy.layout.d0) r1     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L3f
            a1.n0 r1 = (a1.n0) r1     // Catch: java.lang.Throwable -> L5b
            a1.j r3 = r1.f271e     // Catch: java.lang.Throwable -> L5b
            k1.i r4 = r3.f231a     // Catch: java.lang.Throwable -> L5b
            boolean r4 = r4.j()     // Catch: java.lang.Throwable -> L5b
            if (r4 != 0) goto L38
            a1.l0 r1 = a1.n0.f269f     // Catch: java.lang.Throwable -> L5b
            goto L40
        L38:
            a1.m0 r4 = new a1.m0     // Catch: java.lang.Throwable -> L5b
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L5b
            r1 = r4
            goto L40
        L3f:
            r1 = r7
        L40:
            c1.f r3 = r6.f388033f     // Catch: java.lang.Throwable -> L58
            r6.f388031d = r1     // Catch: java.lang.Throwable -> L58
            r6.f388032e = r2     // Catch: java.lang.Throwable -> L58
            c1.h r3 = (c1.h) r3     // Catch: java.lang.Throwable -> L58
            java.lang.Object r7 = r3.a(r7, r6)     // Catch: java.lang.Throwable -> L58
            if (r7 != r0) goto L4f
            return r0
        L4f:
            r0 = r1
        L50:
            if (r0 == 0) goto L55
            r0.a()
        L55:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        L58:
            r7 = move-exception
            r0 = r1
            goto L5f
        L5b:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L5f:
            if (r0 == 0) goto L64
            r0.a()
        L64:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.r0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
