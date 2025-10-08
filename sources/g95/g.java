package g95;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f236910d;

    /* renamed from: e, reason: collision with root package name */
    public int f236911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f236912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f236912f = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f236912f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e A[SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f236911e
            r2 = 0
            g95.n r3 = r12.f236912f
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L23
            if (r1 == r5) goto L1f
            if (r1 != r4) goto L17
            java.lang.Object r1 = r12.f236910d
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L50
        L17:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1f:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L40
        L23:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.x0 r6 = r3.f236923f
            r7 = 0
            r8 = 0
            g95.e r9 = new g95.e
            r9.<init>(r3, r2)
            r10 = 3
            r11 = 0
            kotlinx.coroutines.q2 r13 = kotlinx.coroutines.l.d(r6, r7, r8, r9, r10, r11)
            r12.f236911e = r5
            kotlinx.coroutines.b3 r13 = (kotlinx.coroutines.b3) r13
            java.lang.Object r13 = r13.S(r12)
            if (r13 != r0) goto L40
            return r0
        L40:
            java.util.Set r13 = r3.f236921d
            g95.f r1 = new g95.f
            r1.<init>()
            java.util.List r13 = ph5.n0.D0(r13, r1)
            java.util.Iterator r13 = r13.iterator()
            r1 = r13
        L50:
            r13 = r12
        L51:
            boolean r3 = r1.hasNext()
            oh5.f0 r5 = oh5.f0.f319900a
            if (r3 == 0) goto L8e
            java.lang.Object r3 = r1.next()
            g95.b r3 = (g95.b) r3
            r13.f236910d = r1
            r13.f236911e = r4
            th5.l r6 = r3.f236903b
            if (r6 == 0) goto L76
            g95.a r7 = new g95.a
            r7.<init>(r3, r2)
            java.lang.Object r3 = kotlinx.coroutines.l.g(r6, r7, r13)
            uh5.a r6 = uh5.a.f373049d
            if (r3 != r6) goto L8b
            r5 = r3
            goto L8b
        L76:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L81
            java.io.Closeable r3 = r3.f236902a     // Catch: java.lang.Throwable -> L81
            r3.close()     // Catch: java.lang.Throwable -> L81
            kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> L81
            goto L8b
        L81:
            r3 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m311constructorimpl(r3)
        L8b:
            if (r5 != r0) goto L51
            return r0
        L8e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g95.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
