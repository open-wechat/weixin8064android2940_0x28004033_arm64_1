package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f321988d;

    /* renamed from: e */
    public final /* synthetic */ boolean f321989e;

    /* renamed from: f */
    public final /* synthetic */ v f321990f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f321991g;

    /* renamed from: h */
    public final /* synthetic */ MaasSdkUIC f321992h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z16, v vVar, di5.l lVar, MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f321989e = z16;
        this.f321990f = vVar;
        this.f321991g = lVar;
        this.f321992h = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f321989e, this.f321990f, this.f321991g, this.f321992h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0049  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f321988d
            r2 = 1
            r3 = 0
            os0.v r4 = r6.f321990f
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r7)
            goto L31
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6.f321989e
            if (r7 == 0) goto L22
            r4.e()
        L22:
            kotlinx.coroutines.z r7 = r4.f322057d
            if (r7 == 0) goto L34
            r6.f321988d = r2
            kotlinx.coroutines.a0 r7 = (kotlinx.coroutines.a0) r7
            java.lang.Object r7 = r7.f(r6)
            if (r7 != r0) goto L31
            return r0
        L31:
            com.tencent.maas.instamovie.base.MJError r7 = (com.tencent.maas.instamovie.base.MJError) r7
            goto L35
        L34:
            r7 = r3
        L35:
            oh5.f0 r0 = oh5.f0.f319900a
            di5.l r1 = r6.f321991g
            java.lang.String r2 = "MicroMsg.MJSegmentClipBehaviorHolder"
            if (r7 == 0) goto L49
            r4.getClass()
            java.lang.String r5 = "endSegmentClipping: failed, begin err"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r3)
            os0.v.a(r4, r1, r7)
            return r0
        L49:
            r4.getClass()
            java.lang.String r7 = "endSegmentClipping: start"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r7 = r6.f321992h
            ls0.l7 r7 = r7.f65677d
            if (r7 == 0) goto L66
            os0.o r2 = new os0.o
            r2.<init>(r4, r1)
            ls0.s5 r1 = new ls0.s5
            r1.<init>(r2)
            com.tencent.maas.instamovie.MJMovieSession r7 = r7.f299793a
            r7.endClipping(r1)
        L66:
            r7 = 0
            r4.f322058e = r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
