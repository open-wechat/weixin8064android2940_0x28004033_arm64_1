package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MMFTSImageRecognitionUI mMFTSImageRecognitionUI, Continuation continuation) {
        super(2, continuation);
        this.f320062e = mMFTSImageRecognitionUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f320062e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f320061d
            java.lang.Class<tb0.p0> r2 = tb0.p0.class
            r3 = 2
            r4 = 1
            r5 = 0
            com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI r6 = r9.f320062e
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            kotlin.ResultKt.throwOnFailure(r10)
            goto L99
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6e
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            oh5.g r10 = r6.f171633r
            oh5.n r10 = (oh5.n) r10
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L4c
            java.util.Map r10 = com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI.M6(r6)
            java.lang.String r1 = "imageUrl"
            java.lang.Object r10 = r10.get(r1)
            boolean r1 = r10 instanceof java.lang.String
            if (r1 == 0) goto L46
            java.lang.String r10 = (java.lang.String) r10
            goto L47
        L46:
            r10 = r5
        L47:
            if (r10 != 0) goto L87
            java.lang.String r10 = ""
            goto L87
        L4c:
            bv4.m r10 = bv4.n0.c(r2)
            tb0.p0 r10 = (tb0.p0) r10
            int r1 = r6.Q6()
            int r7 = r6.P6()
            tb0.o0 r8 = tb0.o0.f362985h
            sb0.e r10 = (sb0.e) r10
            r10.sa(r1, r7, r8)
            java.lang.String r10 = r6.f171629n
            if (r10 == 0) goto L9c
            r9.f320061d = r4
            java.lang.Object r10 = com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI.K6(r6, r10, r9)
            if (r10 != r0) goto L6e
            return r0
        L6e:
            java.lang.String r10 = (java.lang.String) r10
            bv4.m r1 = bv4.n0.c(r2)
            tb0.p0 r1 = (tb0.p0) r1
            int r2 = com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI.G
            int r2 = r6.Q6()
            int r4 = r6.P6()
            tb0.o0 r7 = tb0.o0.f362986i
            sb0.e r1 = (sb0.e) r1
            r1.sa(r2, r4, r7)
        L87:
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            oi4.t r2 = new oi4.t
            r2.<init>(r10, r6, r5)
            r9.f320061d = r3
            java.lang.Object r10 = kotlinx.coroutines.l.g(r1, r2, r9)
            if (r10 != r0) goto L99
            return r0
        L99:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        L9c:
            java.lang.String r10 = "imgPath"
            kotlin.jvm.internal.o.o(r10)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oi4.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
