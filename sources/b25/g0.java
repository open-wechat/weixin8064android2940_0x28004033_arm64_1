package b25;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f11396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f11397f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e30.d f11398g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e30.d f11399h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f11400i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, w wVar, e30.d dVar, e30.d dVar2, String str, Continuation continuation) {
        super(2, continuation);
        this.f11396e = h0Var;
        this.f11397f = wVar;
        this.f11398g = dVar;
        this.f11399h = dVar2;
        this.f11400i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f11396e, this.f11397f, this.f11398g, this.f11399h, this.f11400i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f11395d
            e30.d r3 = r0.f11398g
            r4 = 2
            r5 = 1
            oh5.f0 r6 = oh5.f0.f319900a
            e30.d r7 = r0.f11399h
            b25.w r8 = r0.f11397f
            b25.h0 r9 = r0.f11396e
            if (r2 == 0) goto L2c
            if (r2 == r5) goto L26
            if (r2 != r4) goto L1e
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L4e
        L1e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L26:
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L3a
        L2c:
            kotlin.ResultKt.throwOnFailure(r19)
            r0.f11395d = r5
            java.lang.String r2 = "live-video-thumb"
            java.lang.Object r2 = b25.h0.P3(r9, r8, r3, r2, r0)
            if (r2 != r1) goto L3a
            return r1
        L3a:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L43
            return r6
        L43:
            r0.f11395d = r4
            java.lang.String r2 = "live-video"
            java.lang.Object r2 = b25.h0.P3(r9, r8, r7, r2, r0)
            if (r2 != r1) goto L4e
            return r1
        L4e:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            if (r1 != 0) goto L57
            return r6
        L57:
            java.lang.String r1 = r3.f218111f
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            r2 = 0
            java.lang.String r3 = r0.f11400i
            java.lang.String r4 = "MediaGallery.ChatLiveStateManager"
            if (r1 == 0) goto L93
            java.lang.String r1 = r7.f218111f
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            if (r1 == 0) goto L93
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "all res download finished, mediaId: "
            r1.<init>(r5)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
            java.lang.String r1 = r7.f218111f
            b25.h0.O3(r9, r8, r1)
            b25.h0 r10 = r0.f11396e
            b25.w r11 = r0.f11397f
            t43.e r12 = t43.e.f361423h
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 14
            r17 = 0
            t43.i.N3(r10, r11, r12, r13, r14, r15, r16, r17)
            goto Lb3
        L93:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "download failed, unknown error, mediaId: "
            r1.<init>(r5)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
            b25.h0 r7 = r0.f11396e
            b25.w r8 = r0.f11397f
            t43.e r9 = t43.e.f361429q
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 14
            r14 = 0
            t43.i.N3(r7, r8, r9, r10, r11, r12, r13, r14)
        Lb3:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b25.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
