package j52;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f277275d;

    /* renamed from: e */
    public int f277276e;

    /* renamed from: f */
    public final /* synthetic */ d5 f277277f;

    /* renamed from: g */
    public final /* synthetic */ uc2.a f277278g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(d5 d5Var, uc2.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f277277f = d5Var;
        this.f277278g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v4(this.f277277f, this.f277278g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0075  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f277276e
            uc2.a r2 = r7.f277278g
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r7.f277275d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8d
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L23:
            java.lang.Object r1 = r7.f277275d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            wq4.fh1 r8 = new wq4.fh1
            r8.<init>()
            int r1 = r2.f372062a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r8.set(r4, r1)
            java.lang.String r1 = r2.f372063b
            r8.set(r3, r1)
            com.tencent.mm.modelbase.i r8 = r8.d()
            r7.f277276e = r5
            java.lang.Object r8 = m82.g.c(r8, r6, r7, r5, r6)
            if (r8 != r0) goto L52
            return r0
        L52:
            r1 = r8
            m82.h r1 = (m82.h) r1
            boolean r8 = r1 instanceof m82.i
            if (r8 == 0) goto L71
            th5.l r8 = r1.f303344a
            if (r8 != 0) goto L61
            th5.l r8 = r7.getContext()
        L61:
            j52.u4 r5 = new j52.u4
            r5.<init>(r1, r6, r2)
            r7.f277275d = r1
            r7.f277276e = r4
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r5, r7)
            if (r8 != r0) goto L71
            return r0
        L71:
            boolean r8 = r1 instanceof m82.b
            if (r8 == 0) goto L8d
            th5.l r8 = r1.f303344a
            if (r8 != 0) goto L7d
            th5.l r8 = r7.getContext()
        L7d:
            j52.t4 r4 = new j52.t4
            r4.<init>(r1, r6, r2)
            r7.f277275d = r1
            r7.f277276e = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r4, r7)
            if (r8 != r0) goto L8d
            return r0
        L8d:
            j52.d5 r8 = r7.f277277f
            r0 = 0
            r8.f276966i = r0
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.v4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
