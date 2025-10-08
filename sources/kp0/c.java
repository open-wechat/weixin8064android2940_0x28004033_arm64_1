package kp0;

import cp0.i1;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f293380f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f293381g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pq0.j0 f293382h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f0 f293383i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i1 i1Var, r rVar, pq0.a0 a0Var, pq0.j0 j0Var, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f293379e = i1Var;
        this.f293380f = rVar;
        this.f293381g = a0Var;
        this.f293382h = j0Var;
        this.f293383i = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f293379e, this.f293380f, this.f293381g, this.f293382h, this.f293383i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f293378d
            cp0.i1 r2 = r6.f293379e
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L35
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            rq0.y8 r7 = r2.G3()
            java.lang.String r1 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r7, r1)
            r6.f293378d = r4
            r1 = 0
            r5 = 0
            java.lang.Object r7 = rq0.y8.k4(r7, r1, r6, r4, r5)
            if (r7 != r0) goto L35
            return r0
        L35:
            oh5.g r7 = r2.D
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            kp0.y r7 = (kp0.y) r7
            r6.f293378d = r3
            pq0.a0 r1 = r6.f293381g
            pq0.j0 r2 = r6.f293382h
            kp0.r r3 = r6.f293380f
            java.lang.Object r7 = r7.e(r3, r1, r2, r6)
            if (r7 != r0) goto L4e
            return r0
        L4e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            oh5.f0 r0 = oh5.f0.f319900a
            if (r7 != 0) goto L75
            kp0.f0 r7 = r6.f293383i
            android.content.Context r1 = r7.getContext()
            int r2 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r2 = new com.tencent.mm.ui.widget.dialog.b4
            r2.<init>(r1)
            android.content.Context r7 = r7.getContext()
            r1 = 2131771592(0x7f1040c8, float:1.917452E38)
            java.lang.String r7 = r7.getString(r1)
            r2.f198353c = r7
            r2.c()
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kp0.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
