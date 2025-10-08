package com.tencent.mm.plugin.finder.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ai extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f123810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f123811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f123812f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(long j16, com.tencent.mm.ipcinvoker.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f123811e = j16;
        this.f123812f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ai(this.f123811e, this.f123812f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ai) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws org.json.JSONException {
        /*
            r15 = this;
            r9 = r15
            uh5.a r10 = uh5.a.f373049d
            int r0 = r9.f123810d
            java.lang.String r11 = ""
            com.tencent.mm.ipcinvoker.r r12 = r9.f123812f
            r13 = 2
            r14 = 1
            if (r0 == 0) goto L26
            if (r0 == r14) goto L20
            if (r0 != r13) goto L18
            kotlin.ResultKt.throwOnFailure(r16)
            r0 = r16
            goto L8a
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            kotlin.ResultKt.throwOnFailure(r16)
            r0 = r16
            goto L52
        L26:
            kotlin.ResultKt.throwOnFailure(r16)
            java.lang.ref.WeakReference r0 = com.tencent.mm.app.x.k()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L38
            goto L3a
        L38:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L3a:
            r1 = r0
            md2.w r0 = md2.w.f304256a
            kotlin.jvm.internal.o.d(r1)
            java.lang.String r2 = ""
            long r3 = r9.f123811e
            java.lang.String r5 = ""
            r6 = 2
            r7 = 0
            r9.f123810d = r14
            r8 = r15
            java.lang.Object r0 = r0.j(r1, r2, r3, r5, r6, r7, r8)
            if (r0 != r10) goto L52
            return r10
        L52:
            wq4.t41 r0 = (wq4.t41) r0
            r1 = 0
            if (r0 == 0) goto L60
            r2 = 3
            int r2 = r0.getInteger(r2)
            if (r2 != r14) goto L60
            r2 = r14
            goto L61
        L60:
            r2 = r1
        L61:
            if (r2 == 0) goto Lc5
            if (r0 == 0) goto L6c
            int r2 = r0.getInteger(r13)
            if (r2 != r14) goto L6c
            goto L6d
        L6c:
            r14 = r1
        L6d:
            if (r14 == 0) goto Lc5
            java.lang.Class<s00.a1> r1 = s00.a1.class
            bv4.m r1 = bv4.n0.c(r1)
            s00.a1 r1 = (s00.a1) r1
            r2 = 6
            java.lang.String r0 = r0.getString(r2)
            if (r0 != 0) goto L7f
            r0 = r11
        L7f:
            r9.f123810d = r13
            com.tencent.mm.feature.finder.live.z5 r1 = (com.tencent.mm.feature.finder.live.z5) r1
            java.lang.Object r0 = r1.ga(r0, r15)
            if (r0 != r10) goto L8a
            return r10
        L8a:
            com.tencent.mm.protocal.protobuf.FinderObject r0 = (com.tencent.mm.protocal.protobuf.FinderObject) r0
            if (r0 == 0) goto L93
            long r1 = r0.getId()
            goto L95
        L93:
            r1 = 0
        L95:
            java.lang.String r1 = ah0.v.t(r1)
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getObjectNonceId()
            if (r0 != 0) goto La2
            goto La3
        La2:
            r11 = r0
        La3:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r2 = "feedId"
            r0.put(r2, r1)
            java.lang.String r1 = "nonceId"
            r0.put(r1, r11)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.ipcinvoker.type.IPCString r1 = new com.tencent.mm.ipcinvoker.type.IPCString
            r1.<init>(r0)
            r12.a(r1)
            goto Lcd
        Lc5:
            com.tencent.mm.ipcinvoker.type.IPCString r0 = new com.tencent.mm.ipcinvoker.type.IPCString
            r0.<init>()
            r12.a(r0)
        Lcd:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.ai.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
