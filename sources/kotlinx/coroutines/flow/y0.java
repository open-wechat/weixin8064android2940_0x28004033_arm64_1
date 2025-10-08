package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class y0 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f293104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f293105e;

    public y0(j jVar, int i16) {
        this.f293104d = jVar;
        this.f293105e = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlinx.coroutines.flow.k r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.x0
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.x0 r0 = (kotlinx.coroutines.flow.x0) r0
            int r1 = r0.f293090e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293090e = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.x0 r0 = new kotlinx.coroutines.flow.x0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f293089d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293090e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.f293092g
            kotlinx.coroutines.flow.k r7 = (kotlinx.coroutines.flow.k) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: al5.a -> L4f
            goto L54
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.f0 r8 = new kotlin.jvm.internal.f0
            r8.<init>()
            kotlinx.coroutines.flow.j r2 = r6.f293104d     // Catch: al5.a -> L4f
            kotlinx.coroutines.flow.a1 r4 = new kotlinx.coroutines.flow.a1     // Catch: al5.a -> L4f
            int r5 = r6.f293105e     // Catch: al5.a -> L4f
            r4.<init>(r8, r5, r7)     // Catch: al5.a -> L4f
            r0.f293092g = r7     // Catch: al5.a -> L4f
            r0.f293090e = r3     // Catch: al5.a -> L4f
            java.lang.Object r7 = r2.a(r4, r0)     // Catch: al5.a -> L4f
            if (r7 != r1) goto L54
            return r1
        L4f:
            r8 = move-exception
            kotlinx.coroutines.flow.k r0 = r8.f4170d
            if (r0 != r7) goto L57
        L54:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        L57:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.y0.a(kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
