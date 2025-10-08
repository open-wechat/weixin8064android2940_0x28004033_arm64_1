package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class h2 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d */
    public final /* synthetic */ FinderFriendFoldedFeedLoader f102043d;

    public h2(FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader) {
        this.f102043d = finderFriendFoldedFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        g2 g2Var = new g2(0, 0, "");
        FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader = this.f102043d;
        s9 cache = finderFriendFoldedFeedLoader.getCache();
        g2Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderFriendFoldedFeedLoader.getCache();
        g2Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        List<sf2.j5> incrementList = g2Var.getIncrementList();
        if (incrementList != null) {
            for (sf2.j5 j5Var : incrementList) {
                if (j5Var instanceof BaseFinderFeed) {
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((fk2.f3) mVarC).se(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject(), 14, null);
                }
            }
        }
        return g2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0023  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r7, int r8, java.lang.String r9, com.tencent.mm.modelbase.n1 r10) {
        /*
            r6 = this;
            java.lang.String r0 = "scene1"
            kotlin.jvm.internal.o.g(r10, r0)
            g32.h5 r10 = (g32.h5) r10
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFoldedListResponse"
            r1 = 1
            if (r7 != 0) goto L23
            if (r8 != 0) goto L23
            com.tencent.mm.modelbase.o r2 = r10.f235483i
            com.tencent.mm.modelbase.n r2 = r2.f66621b
            com.tencent.mm.protobuf.f r2 = r2.f66604a
            kotlin.jvm.internal.o.e(r2, r0)
            wq4.w01 r2 = (wq4.w01) r2
            r3 = 3
            int r2 = r2.getInteger(r3)
            if (r2 == 0) goto L21
            goto L23
        L21:
            r2 = 0
            goto L24
        L23:
            r2 = r1
        L24:
            com.tencent.mm.plugin.finder.feed.model.g2 r3 = new com.tencent.mm.plugin.finder.feed.model.g2
            r3.<init>(r7, r8, r9)
            java.util.LinkedList r7 = r10.Q()
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r9 = ph5.d0.q(r7, r9)
            r8.<init>(r9)
            java.util.Iterator r7 = r7.iterator()
        L3c:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L5a
            java.lang.Object r9 = r7.next()
            com.tencent.mm.protocal.protobuf.FinderObject r9 = (com.tencent.mm.protocal.protobuf.FinderObject) r9
            com.tencent.mm.plugin.finder.storage.o30 r4 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion
            r5 = 256(0x100, float:3.59E-43)
            com.tencent.mm.plugin.finder.storage.FinderItem r9 = r4.a(r9, r5)
            dl2.s r4 = dl2.t.f214868a
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r9 = r4.p(r9)
            r8.add(r9)
            goto L3c
        L5a:
            r3.setIncrementList(r8)
            dl2.s r7 = dl2.t.f214868a
            java.util.LinkedList r8 = r10.Q()
            com.tencent.mm.plugin.finder.feed.model.FinderFriendFoldedFeedLoader r9 = r6.f102043d
            wq4.al2 r9 = r9.getContextObj()
            r7.j(r8, r1, r9)
            java.lang.String r7 = r6.getTAG()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "incrementList size: "
            r8.<init>(r9)
            java.util.List r9 = r3.getIncrementList()
            r1 = 0
            if (r9 == 0) goto L87
            int r9 = r9.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L88
        L87:
            r9 = r1
        L88:
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r1)
            int r7 = r10.f235486o
            r3.setPullType(r7)
            com.tencent.mm.modelbase.o r7 = r10.f235483i
            com.tencent.mm.modelbase.n r7 = r7.f66621b
            com.tencent.mm.protobuf.f r7 = r7.f66604a
            kotlin.jvm.internal.o.e(r7, r0)
            wq4.w01 r7 = (wq4.w01) r7
            r8 = 2
            com.tencent.mm.protobuf.g r7 = r7.getByteString(r8)
            r3.setLastBuffer(r7)
            r3.setHasMore(r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.h2.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader = this.f102043d;
        g32.h5 h5Var = new g32.h5(finderFriendFoldedFeedLoader.f101589d, finderFriendFoldedFeedLoader.f101590e, finderFriendFoldedFeedLoader.f101591f, finderFriendFoldedFeedLoader.getLastBuffer(), finderFriendFoldedFeedLoader.getContextObj());
        h5Var.f235486o = 2;
        return h5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader = this.f102043d;
        g32.h5 h5Var = new g32.h5(finderFriendFoldedFeedLoader.f101589d, finderFriendFoldedFeedLoader.f101590e, finderFriendFoldedFeedLoader.f101591f, finderFriendFoldedFeedLoader.getLastBuffer(), finderFriendFoldedFeedLoader.getContextObj());
        h5Var.f235486o = 0;
        return h5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3904);
    }
}
