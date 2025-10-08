package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class nx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx(yx yxVar) {
        super(0);
        this.f102732d = yxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0094  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC
            r2 = 0
            int r6 = r0.r(r1, r2)
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC
            int r0 = r0.r(r1, r2)
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC
            int r1 = r1.r(r3, r2)
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC
            int r3 = r3.r(r4, r2)
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r5 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FOLLOW_ACCEPT_INT_SYNC
            r4.r(r5, r2)
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r5 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC
            int r7 = r4.r(r5, r2)
            int r4 = r6 + r0
            int r4 = r4 + r1
            int r4 = r4 + r3
            int r5 = r4 + r7
            int r4 = r0 + r1
            int r8 = r4 + r3
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r9 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_AVATAR_STRING_SYNC
            java.lang.String r10 = ""
            java.lang.Object r4 = r4.m(r9, r10)
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.o.e(r4, r9)
            r9 = r4
            java.lang.String r9 = (java.lang.String) r9
            com.tencent.mm.plugin.finder.feed.yx r4 = r12.f102732d
            sf2.r r10 = r4.Z
            int r11 = r10.f355549d
            if (r11 != r5) goto L94
            java.lang.String r10 = r10.f355553h
            boolean r10 = kotlin.jvm.internal.o.b(r10, r9)
            if (r10 == 0) goto L94
            sf2.r r10 = r4.Z
            int r11 = r10.f355550e
            if (r11 != r8) goto L94
            int r11 = r10.f355551f
            if (r11 != r6) goto L94
            int r10 = r10.f355552g
            if (r10 == r7) goto L95
        L94:
            r2 = 1
        L95:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "isNeedRefresh="
            r10.<init>(r11)
            r10.append(r2)
            java.lang.String r11 = " refreshMsgNotify commentCnt "
            r10.append(r11)
            r10.append(r6)
            java.lang.String r11 = ", likeCnt "
            r10.append(r11)
            r10.append(r0)
            java.lang.String r0 = " objectLikeLikeCnt "
            r10.append(r0)
            r10.append(r1)
            java.lang.String r0 = " objectRecommendLikeCnt "
            r10.append(r0)
            r10.append(r3)
            java.lang.String r0 = " friendRecommendCnt:"
            r10.append(r0)
            r10.append(r7)
            java.lang.String r0 = " tabType "
            r10.append(r0)
            int r0 = r4.f105321p
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            r1 = 0
            java.lang.String r3 = r4.T
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            if (r2 == 0) goto Le8
            com.tencent.mm.plugin.finder.feed.mx r0 = new com.tencent.mm.plugin.finder.feed.mx
            com.tencent.mm.plugin.finder.feed.yx r4 = r12.f102732d
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            ah0.v.V(r0)
        Le8:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.nx.invoke():java.lang.Object");
    }
}
