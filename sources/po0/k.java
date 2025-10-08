package po0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f329140d;

    /* renamed from: e, reason: collision with root package name */
    public int f329141e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f329142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f329143g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f329144h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f329143g = lVar;
        this.f329144h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f329143g, this.f329144h, continuation);
        kVar.f329142f = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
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
            int r1 = r9.f329141e
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 != r4) goto L18
            java.lang.Object r0 = r9.f329140d
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r0 = (com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo) r0
            java.lang.Object r1 = r9.f329142f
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
            java.lang.Object r10 = r9.f329142f
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            po0.l r10 = r9.f329143g
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r1 = r10.f329149d
            if (r1 != 0) goto L33
            po0.c0 r10 = r10.f329147b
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
            if (r10 == 0) goto L6b
            long r5 = r9.f329144h
            po0.j r10 = new po0.j
            po0.l r7 = r9.f329143g
            r8 = 0
            r10.<init>(r7, r8)
            r9.f329142f = r1
            r9.f329140d = r1
            r9.f329141e = r4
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
            po0.l r10 = r9.f329143g
            po0.c0 r10 = r10.f329147b
            r10.f()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: po0.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
