package com.tencent.mm.plugin.finder.feed.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f102445d;

    /* renamed from: e, reason: collision with root package name */
    public Object f102446e;

    /* renamed from: f, reason: collision with root package name */
    public int f102447f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListLoader f102448g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102449h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(FinderEmojiListLoader finderEmojiListLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f102448g = finderEmojiListLoader;
        this.f102449h = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f102448g, this.f102449h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f102447f
            r2 = 2
            r3 = 0
            com.tencent.mm.plugin.finder.feed.model.FinderEmojiListLoader r4 = r14.f102448g
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L29
            if (r1 == r5) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lcb
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            java.lang.Object r1 = r14.f102446e
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r7 = r14.f102445d
            com.tencent.mm.plugin.finder.feed.model.w0 r7 = (com.tencent.mm.plugin.finder.feed.model.w0) r7
            kotlin.ResultKt.throwOnFailure(r15)
            goto L49
        L29:
            kotlin.ResultKt.throwOnFailure(r15)
            com.tencent.mm.plugin.finder.feed.model.w0 r7 = new com.tencent.mm.plugin.finder.feed.model.w0
            java.lang.String r15 = ""
            r7.<init>(r6, r6, r15)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.tencent.wechat.aff.emoticon.i r15 = r4.f101537m
            if (r15 == 0) goto L4c
            r14.f102445d = r7
            r14.f102446e = r1
            r14.f102447f = r5
            java.lang.Object r15 = r15.a(r6, r14)
            if (r15 != r0) goto L49
            return r0
        L49:
            com.tencent.wechat.aff.emoticon.g r15 = (com.tencent.wechat.aff.emoticon.g) r15
            goto L4d
        L4c:
            r15 = r3
        L4d:
            com.tencent.wechat.aff.emoticon.i r8 = r4.f101537m
            if (r8 == 0) goto L8b
            java.util.ArrayList r8 = r8.f202713d
            if (r8 == 0) goto L8b
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = ph5.d0.q(r8, r10)
            r9.<init>(r10)
            java.util.Iterator r8 = r8.iterator()
            r10 = r6
        L65:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto L88
            java.lang.Object r11 = r8.next()
            int r12 = r10 + 1
            if (r10 < 0) goto L84
            gf5.f7 r11 = (gf5.f7) r11
            sf2.n r13 = new sf2.n
            if (r10 == 0) goto L7b
            r10 = r5
            goto L7c
        L7b:
            r10 = r6
        L7c:
            r13.<init>(r11, r10)
            r9.add(r13)
            r10 = r12
            goto L65
        L84:
            ph5.c0.p()
            throw r3
        L88:
            r1.addAll(r9)
        L8b:
            r7.setIncrementList(r1)
            com.tencent.wechat.aff.emoticon.i r1 = r4.f101537m
            if (r1 == 0) goto L99
            boolean r1 = r1.b()
            if (r1 != r5) goto L99
            goto L9a
        L99:
            r5 = r6
        L9a:
            r7.setHasMore(r5)
            com.tencent.wechat.aff.emoticon.g r1 = com.tencent.wechat.aff.emoticon.g.f202707e
            if (r15 != r1) goto La9
            com.tencent.mm.plugin.finder.feed.model.x0 r15 = com.tencent.mm.plugin.finder.feed.model.x0.f102568g
            r4.getClass()
            r4.f101532e = r15
            goto Lb0
        La9:
            com.tencent.mm.plugin.finder.feed.model.x0 r15 = com.tencent.mm.plugin.finder.feed.model.x0.f102567f
            r4.getClass()
            r4.f101532e = r15
        Lb0:
            r7.setPullType(r2)
            kotlinx.coroutines.o0 r15 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r15 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.feed.model.r0 r1 = new com.tencent.mm.plugin.finder.feed.model.r0
            com.tencent.mm.plugin.finder.feed.model.internal.n0 r4 = r14.f102449h
            r1.<init>(r4, r7, r3)
            r14.f102445d = r3
            r14.f102446e = r3
            r14.f102447f = r2
            java.lang.Object r15 = kotlinx.coroutines.l.g(r15, r1, r14)
            if (r15 != r0) goto Lcb
            return r0
        Lcb:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.s0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
