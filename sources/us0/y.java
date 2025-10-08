package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f375342d;

    /* renamed from: e */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375343e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(2, continuation);
        this.f375343e = maasFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f375343e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0063 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f375342d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 0
            r4 = 1
            com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC r5 = r13.f375343e
            if (r1 == 0) goto L1a
            if (r1 != r4) goto L12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L64
        L12:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1a:
            kotlin.ResultKt.throwOnFailure(r14)
            ls0.a0 r14 = r5.f65713e
            if (r14 == 0) goto L64
            r13.f375342d = r4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "awaitStopPlay: active:"
            r1.<init>(r6)
            kotlinx.coroutines.q2 r6 = r14.f299422f
            if (r6 == 0) goto L39
            kotlinx.coroutines.a r6 = (kotlinx.coroutines.a) r6
            boolean r6 = r6.a()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L3a
        L39:
            r6 = r3
        L3a:
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r6 = r14.f299419c
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r3)
            kotlinx.coroutines.q2 r14 = r14.f299422f
            if (r14 == 0) goto L60
            r1 = r14
            kotlinx.coroutines.a r1 = (kotlinx.coroutines.a) r1
            boolean r1 = r1.a()
            if (r1 == 0) goto L54
            goto L55
        L54:
            r14 = r3
        L55:
            if (r14 == 0) goto L60
            kotlinx.coroutines.b3 r14 = (kotlinx.coroutines.b3) r14
            java.lang.Object r14 = r14.S(r13)
            if (r14 != r0) goto L60
            goto L61
        L60:
            r14 = r2
        L61:
            if (r14 != r0) goto L64
            return r0
        L64:
            com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC r6 = r13.f375343e
            com.tencent.maas.model.time.MJTime r7 = r6.f65722q
            java.lang.String r14 = "access$getCurPlayTime$p(...)"
            kotlin.jvm.internal.o.f(r7, r14)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 14
            r12 = 0
            com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC.D3(r6, r7, r8, r9, r10, r11, r12)
            boolean r14 = r5.f65720o
            if (r14 != 0) goto L7f
            boolean r14 = r5.I3()
            goto L80
        L7f:
            r14 = 0
        L80:
            java.lang.String r0 = r5.f65712d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "fake video preview gainFocus:"
            r1.<init>(r6)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            r14 = r14 ^ r4
            com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC.C3(r5, r14)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: us0.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
