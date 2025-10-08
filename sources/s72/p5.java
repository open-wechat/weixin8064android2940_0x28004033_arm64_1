package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f353218d;

    /* renamed from: e, reason: collision with root package name */
    public int f353219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e6 f353220f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(e6 e6Var, Continuation continuation) {
        super(2, continuation);
        this.f353220f = e6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p5(this.f353220f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f353219e
            r2 = 2
            s72.e6 r3 = r5.f353220f
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5f
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.f353218d
            s72.e6 r1 = (s72.e6) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L31
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            r5.f353218d = r3
            r5.f353219e = r4
            java.lang.Object r6 = s72.e6.O3(r3, r5)
            if (r6 != r0) goto L30
            return r0
        L30:
            r1 = r3
        L31:
            wq4.bs0 r6 = (wq4.bs0) r6
            r1.f352913f = r6
            u72.m r6 = r3.f352914g
            r1 = 0
            if (r6 == 0) goto L47
            com.tencent.mm.ui.widget.dialog.i1 r6 = r6.f370750h
            if (r6 == 0) goto L43
            boolean r6 = r6.i()
            goto L44
        L43:
            r6 = r1
        L44:
            if (r6 != r4) goto L47
            goto L48
        L47:
            r4 = r1
        L48:
            if (r4 == 0) goto L5f
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            s72.o5 r1 = new s72.o5
            r4 = 0
            r1.<init>(r3, r4)
            r5.f353218d = r4
            r5.f353219e = r2
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r1, r5)
            if (r6 != r0) goto L5f
            return r0
        L5f:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.p5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
