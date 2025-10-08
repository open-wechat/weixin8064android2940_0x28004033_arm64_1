package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321855e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f321855e = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f321855e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f321854d
            r2 = 3
            r3 = 2
            r4 = 1
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r5 = r6.f321855e
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L35
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
            os0.k r7 = r5.f65679f
            if (r7 == 0) goto L35
            r6.f321854d = r4
            java.lang.Object r7 = r7.y3(r6)
            if (r7 != r0) goto L35
            return r0
        L35:
            r6.f321854d = r3
            java.lang.Object r7 = com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.D3(r5, r6)
            if (r7 != r0) goto L3e
            return r0
        L3e:
            os0.k r7 = r5.f65679f
            if (r7 == 0) goto L4b
            r6.f321854d = r2
            java.lang.Object r7 = r7.h1(r6)
            if (r7 != r0) goto L4b
            return r0
        L4b:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
