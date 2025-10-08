package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class m1 implements k {

    /* renamed from: d */
    public final /* synthetic */ di5.p f292970d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f292971e;

    public m1(di5.p pVar, kotlin.jvm.internal.h0 h0Var) {
        this.f292970d = pVar;
        this.f292971e = h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.l1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.l1 r0 = (kotlinx.coroutines.flow.l1) r0
            int r1 = r0.f292959f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292959f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.l1 r0 = new kotlinx.coroutines.flow.l1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f292958e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292959f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f292961h
            java.lang.Object r0 = r0.f292957d
            kotlinx.coroutines.flow.m1 r0 = (kotlinx.coroutines.flow.m1) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f292957d = r4
            r0.f292961h = r5
            r0.f292959f = r3
            di5.p r6 = r4.f292970d
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r0 = r4
        L48:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L55
            kotlin.jvm.internal.h0 r6 = r0.f292971e
            r6.f292782d = r5
            r3 = 0
        L55:
            if (r3 == 0) goto L5a
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        L5a:
            al5.a r5 = new al5.a
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.m1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
