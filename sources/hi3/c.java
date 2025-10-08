package hi3;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes11.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f261928d;

    /* renamed from: e */
    public int f261929e;

    public c(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new c((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x005e -> B:40:0x0032). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f261929e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r6.f261928d
            zk5.y r1 = (zk5.y) r1
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r1
            goto L31
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            java.lang.Object r1 = r6.f261928d
            zk5.y r1 = (zk5.y) r1
            kotlin.ResultKt.throwOnFailure(r7)
            r4 = r6
            goto L43
        L26:
            kotlin.ResultKt.throwOnFailure(r7)
            zk5.w r7 = hi3.k.f261945c
            if (r7 == 0) goto L61
            zk5.y r7 = r7.iterator()
        L31:
            r1 = r6
        L32:
            r1.f261928d = r7
            r1.f261929e = r3
            zk5.a r7 = (zk5.a) r7
            java.lang.Object r4 = r7.a(r1)
            if (r4 != r0) goto L3f
            return r0
        L3f:
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r5
        L43:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L61
            zk5.a r1 = (zk5.a) r1
            java.lang.Object r7 = r1.b()
            di5.l r7 = (di5.l) r7
            r4.f261928d = r1
            r4.f261929e = r2
            java.lang.Object r7 = r7.invoke(r4)
            if (r7 != r0) goto L5e
            return r0
        L5e:
            r7 = r1
            r1 = r4
            goto L32
        L61:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: hi3.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
