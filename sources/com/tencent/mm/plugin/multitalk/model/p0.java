package com.tencent.mm.plugin.multitalk.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f141262d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f141263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f141264f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f141265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(s0 s0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f141264f = s0Var;
        this.f141265g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p0 p0Var = new p0(this.f141264f, this.f141265g, continuation);
        p0Var.f141263e = obj;
        return p0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f141262d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 0
            r4 = 1
            com.tencent.mm.plugin.multitalk.model.s0 r5 = r6.f141264f
            if (r1 == 0) goto L1e
            if (r1 != r4) goto L16
            java.lang.Object r0 = r6.f141263e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3a
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.f141263e
            kotlinx.coroutines.x0 r7 = (kotlinx.coroutines.x0) r7
            com.tencent.mm.plugin.multitalk.model.v0 r1 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            com.tencent.mm.plugin.multitalk.model.a2 r1 = r1.n()
            if (r1 == 0) goto L57
            r6.f141263e = r7
            r6.f141262d = r4
            java.lang.Object r7 = r1.d(r6)
            if (r7 != r0) goto L3a
            return r0
        L3a:
            oh5.l r7 = (oh5.l) r7
            if (r7 == 0) goto L57
            java.lang.Object r0 = r7.f319907d
            lm0.c r0 = (lm0.c) r0
            r5.f141319p = r0
            java.lang.Object r7 = r7.f319908e
            r0 = r7
            android.graphics.SurfaceTexture r0 = (android.graphics.SurfaceTexture) r0
            r5.f141318o = r0
            android.graphics.SurfaceTexture r7 = (android.graphics.SurfaceTexture) r7
            com.tencent.mm.plugin.multitalk.model.o0 r0 = new com.tencent.mm.plugin.multitalk.model.o0
            r0.<init>(r5)
            r7.setOnFrameAvailableListener(r0)
            r7 = r2
            goto L58
        L57:
            r7 = r3
        L58:
            if (r7 != 0) goto L62
            java.lang.String r7 = "MicroMsg.MultiTalkCameraManager"
            java.lang.String r0 = "startCaptureRenderer: camera texture is null"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r3)
        L62:
            r5.g()
            boolean r7 = r6.f141265g
            if (r7 == 0) goto L70
            com.tencent.mm.app.x r7 = com.tencent.mm.app.x.INSTANCE
            com.tencent.mm.app.p2 r0 = r5.f141322s
            r7.b(r0)
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.p0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
