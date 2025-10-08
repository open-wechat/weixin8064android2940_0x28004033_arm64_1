package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o30 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f112676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v30 f112677f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o30(boolean z16, v30 v30Var, Continuation continuation) {
        super(2, continuation);
        this.f112676e = z16;
        this.f112677f = v30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o30(this.f112676e, this.f112677f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o30) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0099 -> B:30:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a1 -> B:30:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a3 -> B:30:0x009c). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f112675d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r12)
            r1 = r0
            r0 = r11
            goto L9c
        L14:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1c:
            kotlin.ResultKt.throwOnFailure(r12)
            r1 = r0
            r0 = r11
            goto L6b
        L22:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r11
        L26:
            boolean r1 = r12.f112676e
            com.tencent.mm.plugin.finder.live.widget.v30 r5 = r12.f112677f
            if (r1 == 0) goto L3c
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r5.P0(r1)
            zd2.v0 r1 = (zd2.v0) r1
            long r6 = r1.f444259z1
            int r8 = r5.B
            long r8 = (long) r8
            long r6 = r6 + r8
            r1.f444259z1 = r6
        L3c:
            int r1 = r5.B
            r6 = 0
            r5.B = r6
            java.lang.String r6 = r5.f113376r
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "[startUpLoadLike] upload count = "
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r4)
            com.tencent.mm.plugin.finder.live.plugin.i r5 = r5.f113375q
            qb2.dd r5 = r5.V0()
            if (r5 == 0) goto L6e
            r12.f112675d = r3
            qb2.e4 r5 = (qb2.e4) r5
            java.lang.Object r1 = r5.D(r1, r3, r12)
            if (r1 != r0) goto L67
            return r0
        L67:
            r10 = r0
            r0 = r12
            r12 = r1
            r1 = r10
        L6b:
            wq4.c81 r12 = (wq4.c81) r12
            goto L71
        L6e:
            r1 = r0
            r0 = r12
            r12 = r4
        L71:
            com.tencent.mm.plugin.finder.live.widget.v30 r5 = r0.f112677f
            if (r12 == 0) goto L9f
            int r12 = r12.getInteger(r2)
            if (r12 >= r3) goto L7c
            r12 = r3
        L7c:
            long r6 = (long) r12
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r8
            java.lang.String r12 = r5.f113376r
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "[startUpLoadLike] delay = "
            r5.<init>(r8)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r12, r5, r4)
            r0.f112675d = r2
            java.lang.Object r12 = kotlinx.coroutines.j1.b(r6, r0)
            if (r12 != r1) goto L9c
            return r1
        L9c:
            r12 = r0
            r0 = r1
            goto La7
        L9f:
            kotlinx.coroutines.q2 r12 = r5.L
            if (r12 == 0) goto L9c
            kotlinx.coroutines.o2.a(r12, r4, r3, r4)
            goto L9c
        La7:
            com.tencent.mm.plugin.finder.live.widget.v30 r1 = r12.f112677f
            int r5 = r1.B
            if (r5 > 0) goto L26
            java.lang.String r12 = r1.f113376r
            java.lang.String r0 = "[startUpLoadLike] stop"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r0, r4)
            kotlinx.coroutines.q2 r12 = r1.L
            if (r12 == 0) goto Lbb
            kotlinx.coroutines.o2.a(r12, r4, r3, r4)
        Lbb:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.o30.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
