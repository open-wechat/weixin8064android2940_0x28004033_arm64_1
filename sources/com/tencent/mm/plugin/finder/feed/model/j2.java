package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class j2 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFriendLikeLoader f102222d;

    public j2(FinderFriendLikeLoader finderFriendLikeLoader) {
        this.f102222d = finderFriendLikeLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        k2 k2Var = new k2(0, 0, "");
        Collection arrayList = (List) FinderFriendLikeLoader.f101593g.get(this.f102222d.f101594d);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        k2Var.setIncrementList(arrayList);
        k2Var.setLastBuffer(null);
        return k2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r8, int r9, java.lang.String r10, com.tencent.mm.modelbase.n1 r11) {
        /*
            r7 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r11, r0)
            g32.m5 r11 = (g32.m5) r11
            r0 = 3
            com.tencent.mm.plugin.finder.feed.model.FinderFriendLikeLoader r1 = r7.f102222d
            r2 = 0
            r3 = -4100(0xffffffffffffeffc, float:NaN)
            if (r9 != r3) goto L26
            com.tencent.mm.plugin.finder.assist.p8 r4 = com.tencent.mm.plugin.finder.assist.p8.f96987a
            java.lang.String r5 = r1.f101594d
            java.lang.String r6 = "wxUsername"
            kotlin.jvm.internal.o.g(r5, r6)
            wq4.mj6 r4 = r4.a(r5)
            if (r4 != 0) goto L1f
            goto L26
        L1f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r4.set(r0, r5)
        L26:
            java.lang.String r4 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse"
            r5 = 1
            if (r8 != 0) goto L3f
            if (r9 != 0) goto L3f
            com.tencent.mm.modelbase.o r6 = r11.f235561g
            com.tencent.mm.modelbase.n r6 = r6.f66621b
            com.tencent.mm.protobuf.f r6 = r6.f66604a
            kotlin.jvm.internal.o.e(r6, r4)
            wq4.s11 r6 = (wq4.s11) r6
            int r0 = r6.getInteger(r0)
            if (r0 != r5) goto L42
            goto L43
        L3f:
            if (r9 == r3) goto L42
            goto L43
        L42:
            r5 = r2
        L43:
            if (r9 == r3) goto L4b
            com.tencent.mm.plugin.finder.feed.model.k2 r0 = new com.tencent.mm.plugin.finder.feed.model.k2
            r0.<init>(r8, r9, r10)
            goto L52
        L4b:
            com.tencent.mm.plugin.finder.feed.model.k2 r0 = new com.tencent.mm.plugin.finder.feed.model.k2
            java.lang.String r8 = ""
            r0.<init>(r2, r2, r8)
        L52:
            java.util.List r8 = r11.f235564m
            if (r8 == 0) goto L7d
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = ph5.d0.q(r8, r10)
            r9.<init>(r10)
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.util.Iterator r8 = r8.iterator()
        L67:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L7e
            java.lang.Object r10 = r8.next()
            com.tencent.mm.plugin.finder.storage.FinderItem r10 = (com.tencent.mm.plugin.finder.storage.FinderItem) r10
            dl2.s r2 = dl2.t.f214868a
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r10 = r2.p(r10)
            r9.add(r10)
            goto L67
        L7d:
            r9 = 0
        L7e:
            r0.setIncrementList(r9)
            int r8 = r11.f235565n
            r0.setPullType(r8)
            com.tencent.mm.modelbase.o r9 = r11.f235561g
            com.tencent.mm.modelbase.n r9 = r9.f66621b
            com.tencent.mm.protobuf.f r9 = r9.f66604a
            kotlin.jvm.internal.o.e(r9, r4)
            wq4.s11 r9 = (wq4.s11) r9
            r10 = 2
            com.tencent.mm.protobuf.g r9 = r9.getByteString(r10)
            r0.setLastBuffer(r9)
            r0.setHasMore(r5)
            if (r8 != 0) goto Lae
            java.util.List r8 = r0.getIncrementList()
            if (r8 == 0) goto Lae
            java.util.concurrent.ConcurrentHashMap r9 = com.tencent.mm.plugin.finder.feed.model.FinderFriendLikeLoader.f101593g
            java.lang.String r10 = r1.f101594d
            java.lang.Object r8 = r9.put(r10, r8)
            java.util.List r8 = (java.util.List) r8
        Lae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.j2.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderFriendLikeLoader finderFriendLikeLoader = this.f102222d;
        return new g32.m5(0L, finderFriendLikeLoader.getLastBuffer(), 2, finderFriendLikeLoader.f101594d, finderFriendLikeLoader.getContextObj(), 0, false, 32, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderFriendLikeLoader finderFriendLikeLoader = this.f102222d;
        return new g32.m5(0L, finderFriendLikeLoader.getLastBuffer(), 0, finderFriendLikeLoader.f101594d, finderFriendLikeLoader.getContextObj(), 0, false, 32, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3965);
    }
}
