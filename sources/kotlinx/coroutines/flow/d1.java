package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class d1 implements k {

    /* renamed from: d */
    public final /* synthetic */ k f292878d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f292879e;

    public d1(k kVar, di5.p pVar) {
        this.f292878d = kVar;
        this.f292879e = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.c1
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.c1 r0 = (kotlinx.coroutines.flow.c1) r0
            int r1 = r0.f292868e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292868e = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.c1 r0 = new kotlinx.coroutines.flow.c1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f292867d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292868e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.f292869f
            kotlinx.coroutines.flow.k r7 = (kotlinx.coroutines.flow.k) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.k r8 = r6.f292878d
            r0.f292869f = r8
            r0.f292868e = r4
            di5.p r2 = r6.f292879e
            java.lang.Object r7 = r2.invoke(r7, r0)
            if (r7 != r1) goto L4c
            return r1
        L4c:
            r5 = r8
            r8 = r7
            r7 = r5
        L4f:
            r2 = 0
            r0.f292869f = r2
            r0.f292868e = r3
            java.lang.Object r7 = r7.emit(r8, r0)
            if (r7 != r1) goto L5b
            return r1
        L5b:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.d1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
