package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class m0 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f292968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f292969e;

    public m0(j jVar, di5.q qVar) {
        this.f292968d = jVar;
        this.f292969e = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlinx.coroutines.flow.k r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.l0
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.l0 r0 = (kotlinx.coroutines.flow.l0) r0
            int r1 = r0.f292953e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292953e = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.l0 r0 = new kotlinx.coroutines.flow.l0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f292952d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292953e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.f292956h
            kotlinx.coroutines.flow.k r6 = (kotlinx.coroutines.flow.k) r6
            java.lang.Object r2 = r0.f292955g
            kotlinx.coroutines.flow.m0 r2 = (kotlinx.coroutines.flow.m0) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f292955g = r5
            r0.f292956h = r6
            r0.f292953e = r4
            kotlinx.coroutines.flow.j r7 = r5.f292968d
            java.lang.Object r7 = kotlinx.coroutines.flow.l.d(r7, r6, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            r2 = r5
        L51:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 == 0) goto L65
            di5.q r2 = r2.f292969e
            r4 = 0
            r0.f292955g = r4
            r0.f292956h = r4
            r0.f292953e = r3
            java.lang.Object r6 = r2.invoke(r6, r7, r0)
            if (r6 != r1) goto L65
            return r1
        L65:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.m0.a(kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
