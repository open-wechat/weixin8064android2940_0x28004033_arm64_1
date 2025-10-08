package wv;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f417556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f417557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f417557e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f417557e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f417556d
            r2 = 0
            wv.f r3 = r7.f417557e
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r4) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L46
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            r7.f417556d = r5
            r3.getClass()
            hu0.v r8 = hu0.c3.Ca()
            r8.getClass()
            th5.n r1 = new th5.n
            kotlin.coroutines.Continuation r6 = uh5.f.b(r7)
            r1.<init>(r6)
            hu0.i r6 = new hu0.i
            r6.<init>(r1, r8, r2)
            r8.R3(r6)
            java.lang.Object r8 = r1.a()
            if (r8 != r0) goto L46
            return r0
        L46:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L7c
            r7.f417556d = r4
            r3.getClass()
            hu0.v r8 = hu0.c3.Ca()
            r8.getClass()
            th5.n r1 = new th5.n
            kotlin.coroutines.Continuation r3 = uh5.f.b(r7)
            r1.<init>(r3)
            hu0.j r3 = new hu0.j
            r3.<init>(r1, r8, r2)
            r8.R3(r3)
            java.lang.Object r8 = r1.a()
            if (r8 != r0) goto L72
            return r0
        L72:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L7b
            goto L7c
        L7b:
            r5 = 0
        L7c:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wv.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
