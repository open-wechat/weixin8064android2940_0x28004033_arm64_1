package hd2;

import com.tencent.mm.view.MMPAGView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f260669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f260670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(h hVar, MMPAGView mMPAGView, Continuation continuation) {
        super(2, continuation);
        this.f260669e = hVar;
        this.f260670f = mMPAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f260669e, this.f260670f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f260668d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 2
            r4 = 1
            r5 = 0
            com.tencent.mm.view.MMPAGView r6 = r8.f260670f
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L21:
            kotlin.ResultKt.throwOnFailure(r9)
            hd2.t r9 = hd2.t.f260675a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "loadMMPAG resourceName:"
            r9.<init>(r1)
            hd2.h r1 = r8.f260669e
            java.lang.String r7 = r1.f260647d
            r9.append(r7)
            java.lang.String r7 = ", useRfx:"
            r9.append(r7)
            boolean r7 = r6.getUseRfx()
            r9.append(r7)
            r7 = 32
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            java.lang.String r7 = "LiveUdrResourceLoader"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r9, r5)
            boolean r9 = r6.getUseRfx()
            if (r9 == 0) goto L69
            hd2.t r9 = hd2.t.f260675a
            r8.f260668d = r4
            java.lang.Object r9 = r9.f(r1, r8)
            if (r9 != r0) goto L5f
            return r0
        L5f:
            com.tencent.mm.rfx.RfxPagFile r9 = (com.tencent.mm.rfx.RfxPagFile) r9
            if (r9 == 0) goto L67
            r6.setComposition(r9)
            goto L7b
        L67:
            r2 = r5
            goto L7b
        L69:
            hd2.t r9 = hd2.t.f260675a
            r8.f260668d = r3
            java.lang.Object r9 = r9.e(r1, r8)
            if (r9 != r0) goto L74
            return r0
        L74:
            org.libpag.PAGFile r9 = (org.libpag.PAGFile) r9
            if (r9 == 0) goto L67
            r6.setComposition(r9)
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: hd2.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
