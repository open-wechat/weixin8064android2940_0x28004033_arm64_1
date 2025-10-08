package b95;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13563d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f13564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f13565f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f13566g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f13567h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f13568i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var, boolean z16, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, Continuation continuation) {
        super(2, continuation);
        this.f13565f = g0Var;
        this.f13566g = z16;
        this.f13567h = f0Var;
        this.f13568i = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d0 d0Var = new d0(this.f13565f, this.f13566g, this.f13567h, this.f13568i, continuation);
        d0Var.f13564e = obj;
        return d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f13563d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            b95.g0 r4 = r9.f13565f
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            java.lang.Object r0 = r9.f13564e
            rd4.a r0 = (rd4.a) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L67
        L15:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1d:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f13564e
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            rd4.a r1 = r4.f13581f
            if (r1 == 0) goto L2b
            boolean r1 = r1.f344459a
            goto L2c
        L2b:
            r1 = r3
        L2c:
            boolean r5 = r4.b()
            r6 = 0
            boolean r7 = r9.f13566g
            if (r5 == 0) goto L37
            if (r1 != r7) goto L3b
        L37:
            boolean r1 = r4.f13589q
            if (r1 == 0) goto L43
        L3b:
            java.lang.String r10 = "MicroMsg.ILinkVoIPCameraHelper"
            java.lang.String r0 = "old startCamera abandon"
            com.tencent.mm.sdk.platformtools.m2.s(r10, r0, r6)
            return r2
        L43:
            r4.f13589q = r3
            rd4.a r1 = new rd4.a
            kotlin.jvm.internal.f0 r5 = r9.f13567h
            int r5 = r5.f292775d
            kotlin.jvm.internal.f0 r8 = r9.f13568i
            int r8 = r8.f292775d
            r1.<init>(r5, r8)
            r4.f13581f = r1
            r1.b(r4, r7)
            di5.p r5 = r4.f13584i
            if (r5 == 0) goto L6b
            r9.f13564e = r1
            r9.f13563d = r3
            java.lang.Object r10 = r5.invoke(r10, r9)
            if (r10 != r0) goto L66
            return r0
        L66:
            r0 = r1
        L67:
            r6 = r10
            android.graphics.SurfaceTexture r6 = (android.graphics.SurfaceTexture) r6
            r1 = r0
        L6b:
            if (r6 == 0) goto L75
            r1.f344472n = r6
            r1.c()
            r4.f()
        L75:
            r10 = 0
            r4.f13589q = r10
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: b95.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
