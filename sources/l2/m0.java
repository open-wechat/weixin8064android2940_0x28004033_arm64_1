package l2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f295207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f295208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f295209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(long j16, o0 o0Var, Continuation continuation) {
        super(2, continuation);
        this.f295208e = j16;
        this.f295209f = o0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f295208e, this.f295209f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f295207d
            r2 = 1
            long r4 = r10.f295208e
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L20
            if (r1 == r7) goto L1c
            if (r1 != r6) goto L14
            kotlin.ResultKt.throwOnFailure(r11)
            goto L37
        L14:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1c:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L2e
        L20:
            kotlin.ResultKt.throwOnFailure(r11)
            long r8 = r4 - r2
            r10.f295207d = r7
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r8, r10)
            if (r11 != r0) goto L2e
            return r0
        L2e:
            r10.f295207d = r6
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r2, r10)
            if (r11 != r0) goto L37
            return r0
        L37:
            l2.o0 r11 = r10.f295209f
            kotlinx.coroutines.q r11 = r11.f295219f
            if (r11 == 0) goto L4f
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            l2.o r0 = new l2.o
            r0.<init>(r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)
            r11.resumeWith(r0)
        L4f:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
