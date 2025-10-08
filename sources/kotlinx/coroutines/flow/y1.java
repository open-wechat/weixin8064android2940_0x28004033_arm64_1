package kotlinx.coroutines.flow;

/* loaded from: classes14.dex */
public final class y1 implements k {

    /* renamed from: d */
    public final /* synthetic */ k f293106d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f293107e;

    public y1(k kVar, di5.p pVar) {
        this.f293106d = kVar;
        this.f293107e = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.x1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.x1 r0 = (kotlinx.coroutines.flow.x1) r0
            int r1 = r0.f293094e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293094e = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.x1 r0 = new kotlinx.coroutines.flow.x1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f293093d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293094e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L60
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.f293097h
            kotlinx.coroutines.flow.k r6 = (kotlinx.coroutines.flow.k) r6
            java.lang.Object r2 = r0.f293096g
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f293096g = r6
            kotlinx.coroutines.flow.k r7 = r5.f293106d
            r0.f293097h = r7
            r0.f293094e = r4
            di5.p r2 = r5.f293107e
            java.lang.Object r2 = r2.invoke(r6, r0)
            if (r2 != r1) goto L50
            return r1
        L50:
            r2 = r6
            r6 = r7
        L52:
            r7 = 0
            r0.f293096g = r7
            r0.f293097h = r7
            r0.f293094e = r3
            java.lang.Object r6 = r6.emit(r2, r0)
            if (r6 != r1) goto L60
            return r1
        L60:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.y1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
