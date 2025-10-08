package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class a6 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiTimelineLoader f101829d;

    public a6(FinderPoiTimelineLoader finderPoiTimelineLoader) {
        this.f101829d = finderPoiTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        z5 z5Var = new z5(0, 0, "");
        FinderPoiTimelineLoader finderPoiTimelineLoader = this.f101829d;
        s9 cache = finderPoiTimelineLoader.getCache();
        z5Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderPoiTimelineLoader.getCache();
        z5Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        return z5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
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
            boolean r0 = r11 instanceof g32.f6
            r1 = 0
            if (r0 == 0) goto Lc8
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamResponse"
            r2 = 1
            if (r8 != 0) goto L29
            if (r9 != 0) goto L29
            r3 = r11
            g32.f6 r3 = (g32.f6) r3
            com.tencent.mm.modelbase.o r3 = r3.f235459m
            com.tencent.mm.modelbase.n r3 = r3.f66621b
            com.tencent.mm.protobuf.f r3 = r3.f66604a
            kotlin.jvm.internal.o.e(r3, r0)
            wq4.zg2 r3 = (wq4.zg2) r3
            r4 = 3
            int r3 = r3.getInteger(r4)
            if (r3 == 0) goto L27
            goto L29
        L27:
            r3 = 0
            goto L2a
        L29:
            r3 = r2
        L2a:
            com.tencent.mm.plugin.finder.feed.model.z5 r4 = new com.tencent.mm.plugin.finder.feed.model.z5
            r4.<init>(r8, r9, r10)
            g32.f6 r11 = (g32.f6) r11
            java.util.List r8 = r11.Q()
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = ph5.d0.q(r8, r10)
            r9.<init>(r10)
            java.util.Iterator r8 = r8.iterator()
        L44:
            boolean r10 = r8.hasNext()
            r5 = 33040(0x8110, float:4.6299E-41)
            if (r10 == 0) goto L63
            java.lang.Object r10 = r8.next()
            com.tencent.mm.protocal.protobuf.FinderObject r10 = (com.tencent.mm.protocal.protobuf.FinderObject) r10
            com.tencent.mm.plugin.finder.storage.o30 r6 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion
            com.tencent.mm.plugin.finder.storage.FinderItem r10 = r6.a(r10, r5)
            dl2.s r5 = dl2.t.f214868a
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r10 = r5.p(r10)
            r9.add(r10)
            goto L44
        L63:
            r4.setIncrementList(r9)
            dl2.s r8 = dl2.t.f214868a
            java.util.List r9 = r11.Q()
            com.tencent.mm.plugin.finder.feed.model.FinderPoiTimelineLoader r10 = r7.f101829d
            wq4.al2 r10 = r10.getContextObj()
            r8.j(r9, r5, r10)
            int r9 = r11.f235461o
            r10 = 2
            if (r9 == r10) goto L88
            java.util.List r9 = r4.getIncrementList()
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.finder.model.BaseFinderFeed>"
            kotlin.jvm.internal.o.e(r9, r6)
            java.lang.String r6 = ""
            r8.m(r9, r5, r6, r2)
        L88:
            java.lang.String r8 = r7.getTAG()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "incrementList size: "
            r9.<init>(r2)
            java.util.List r2 = r4.getIncrementList()
            if (r2 == 0) goto La2
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto La3
        La2:
            r2 = r1
        La3:
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r9, r1)
            int r8 = r11.f235461o
            r4.setPullType(r8)
            com.tencent.mm.modelbase.o r8 = r11.f235459m
            com.tencent.mm.modelbase.n r8 = r8.f66621b
            com.tencent.mm.protobuf.f r8 = r8.f66604a
            kotlin.jvm.internal.o.e(r8, r0)
            wq4.zg2 r8 = (wq4.zg2) r8
            com.tencent.mm.protobuf.g r8 = r8.getByteString(r10)
            r4.setLastBuffer(r8)
            r4.setHasMore(r3)
            return r4
        Lc8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.a6.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderPoiTimelineLoader finderPoiTimelineLoader = this.f101829d;
        kw5 kw5Var = finderPoiTimelineLoader.f101694d;
        pp2.l8 l8Var = finderPoiTimelineLoader.f101695e;
        if (kw5Var == null || l8Var == null) {
            return null;
        }
        g32.f6 f6Var = new g32.f6(kw5Var, l8Var, finderPoiTimelineLoader.getLastBuffer(), finderPoiTimelineLoader.f101696f, null, finderPoiTimelineLoader.f101698h, 0, 0L, null, com.tencent.mm.plugin.appbrand.jsapi.share.o1.CTRL_INDEX, null);
        f6Var.f235461o = 2;
        return f6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderPoiTimelineLoader finderPoiTimelineLoader = this.f101829d;
        kw5 kw5Var = finderPoiTimelineLoader.f101694d;
        pp2.l8 l8Var = finderPoiTimelineLoader.f101695e;
        if (kw5Var == null || l8Var == null) {
            return null;
        }
        g32.f6 f6Var = new g32.f6(kw5Var, l8Var, finderPoiTimelineLoader.getLastBuffer(), finderPoiTimelineLoader.f101696f, null, finderPoiTimelineLoader.f101698h, 0, 0L, null, com.tencent.mm.plugin.appbrand.jsapi.share.o1.CTRL_INDEX, null);
        f6Var.f235461o = 0;
        return f6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(5225);
    }
}
