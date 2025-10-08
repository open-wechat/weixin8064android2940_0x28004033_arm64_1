package os0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f322041d;

    /* renamed from: e */
    public final /* synthetic */ MaasSdkUIC f322042e;

    /* renamed from: f */
    public final /* synthetic */ MJTime f322043f;

    /* renamed from: g */
    public final /* synthetic */ MJTimeRange f322044g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MaasSdkUIC maasSdkUIC, MJTime mJTime, MJTimeRange mJTimeRange, Continuation continuation) {
        super(2, continuation);
        this.f322042e = maasSdkUIC;
        this.f322043f = mJTime;
        this.f322044g = mJTimeRange;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f322042e, this.f322043f, this.f322044g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0034  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f322041d
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r2 = r5.f322042e
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2e
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            ls0.l7 r6 = r2.f65677d
            if (r6 == 0) goto L30
            r5.f322041d = r4
            java.lang.Object r6 = r6.q(r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
        L30:
            ls0.l7 r6 = r2.f65677d
            if (r6 == 0) goto L48
            java.lang.String r1 = "$startPlayTime"
            com.tencent.maas.model.time.MJTime r2 = r5.f322043f
            kotlin.jvm.internal.o.f(r2, r1)
            r5.f322041d = r3
            com.tencent.maas.model.time.MJTimeRange r1 = r5.f322044g
            java.lang.Object r6 = r6.o(r2, r1, r5)
            if (r6 != r0) goto L46
            return r0
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
        L48:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
