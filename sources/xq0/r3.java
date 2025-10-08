package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426677d;

    /* renamed from: e, reason: collision with root package name */
    public int f426678e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f426679f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s3 f426680g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f426681h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(s3 s3Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f426680g = s3Var;
        this.f426681h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r3 r3Var = new r3(this.f426680g, this.f426681h, continuation);
        r3Var.f426679f = obj;
        return r3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f426678e
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 != r4) goto L18
            java.lang.Object r0 = r9.f426677d
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r0 = (com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo) r0
            java.lang.Object r1 = r9.f426679f
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r1 = (com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5f
        L18:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f426679f
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            xq0.s3 r10 = r9.f426680g
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r1 = r10.f426700d
            if (r1 != 0) goto L33
            po0.c0 r10 = r10.f426698b
            r10.f()
            return r2
        L33:
            boolean r10 = r1.f146501m
            if (r10 != 0) goto L6b
            java.lang.String r10 = r1.f146497f
            if (r10 == 0) goto L44
            int r10 = r10.length()
            if (r10 != 0) goto L42
            goto L44
        L42:
            r10 = r3
            goto L45
        L44:
            r10 = r4
        L45:
            if (r10 != 0) goto L6b
            long r5 = r9.f426681h
            xq0.q3 r10 = new xq0.q3
            xq0.s3 r7 = r9.f426680g
            r8 = 0
            r10.<init>(r7, r8)
            r9.f426679f = r1
            r9.f426677d = r1
            r9.f426678e = r4
            java.lang.Object r10 = kotlinx.coroutines.y3.c(r5, r10, r9)
            if (r10 != r0) goto L5e
            return r0
        L5e:
            r0 = r1
        L5f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            if (r10 == 0) goto L68
            boolean r10 = r10.booleanValue()
            goto L69
        L68:
            r10 = r3
        L69:
            r0.f146501m = r10
        L6b:
            java.lang.String r10 = r1.f146500i
            java.lang.String r10 = com.tencent.mm.vfs.w6.i(r10, r3)
            boolean r0 = com.tencent.mm.vfs.w6.k(r10)
            if (r0 == 0) goto L7c
            r1.f146500i = r10
            r1.f146501m = r4
            goto L7e
        L7c:
            r1.f146501m = r3
        L7e:
            xq0.s3 r10 = r9.f426680g
            po0.c0 r10 = r10.f426698b
            r10.f()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.r3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
