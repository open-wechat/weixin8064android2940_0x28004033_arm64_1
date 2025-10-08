package ro1;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes8.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f347618d;

    /* renamed from: e, reason: collision with root package name */
    public int f347619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f347620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f347620f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f347620f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[LOOP:0: B:11:0x0037->B:36:?, LOOP_END, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f347619e
            oh5.f0 r2 = oh5.f0.f319900a
            ro1.h r3 = r9.f347620f
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r10)
            goto L88
        L15:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1d:
            java.lang.Object r1 = r9.f347618d
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L37
        L25:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.Set r10 = r3.f347624d
            ro1.c r1 = new ro1.c
            r1.<init>()
            java.util.List r10 = ph5.n0.D0(r10, r1)
            java.util.Iterator r1 = r10.iterator()
        L37:
            boolean r10 = r1.hasNext()
            r6 = 0
            if (r10 == 0) goto L73
            java.lang.Object r10 = r1.next()
            ro1.b r10 = (ro1.b) r10
            r9.f347618d = r1
            r9.f347619e = r5
            th5.l r7 = r10.f347616b
            if (r7 == 0) goto L5a
            ro1.a r8 = new ro1.a
            r8.<init>(r10, r6)
            java.lang.Object r10 = kotlinx.coroutines.l.g(r7, r8, r9)
            uh5.a r6 = uh5.a.f373049d
            if (r10 != r6) goto L6f
            goto L70
        L5a:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L65
            java.io.Closeable r10 = r10.f347615a     // Catch: java.lang.Throwable -> L65
            r10.close()     // Catch: java.lang.Throwable -> L65
            kotlin.Result.m311constructorimpl(r2)     // Catch: java.lang.Throwable -> L65
            goto L6f
        L65:
            r10 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            kotlin.Result.m311constructorimpl(r10)
        L6f:
            r10 = r2
        L70:
            if (r10 != r0) goto L37
            return r0
        L73:
            oh5.g r10 = r3.f347630m
            oh5.n r10 = (oh5.n) r10
            java.lang.Object r10 = r10.getValue()
            so1.k r10 = (so1.k) r10
            r9.f347618d = r6
            r9.f347619e = r4
            java.lang.Object r10 = r10.b(r9)
            if (r10 != r0) goto L88
            return r0
        L88:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ro1.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
