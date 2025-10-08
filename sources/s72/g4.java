package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f352975d;

    /* renamed from: e */
    public final /* synthetic */ h4 f352976e;

    /* renamed from: f */
    public final /* synthetic */ o4 f352977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(h4 h4Var, o4 o4Var, Continuation continuation) {
        super(2, continuation);
        this.f352976e = h4Var;
        this.f352977f = o4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g4(this.f352976e, this.f352977f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f352975d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3f
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L18:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L34
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            s72.h4 r9 = r8.f352976e
            s72.f4 r9 = r9.f352993a
            long r4 = r9.f352945d
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L3f
            r8.f352975d = r3
            java.lang.Object r9 = kotlinx.coroutines.j1.b(r4, r8)
            if (r9 != r0) goto L34
            return r0
        L34:
            r8.f352975d = r2
            s72.o4 r9 = r8.f352977f
            java.lang.Object r9 = s72.o4.M3(r9, r3, r8)
            if (r9 != r0) goto L3f
            return r0
        L3f:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.g4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
