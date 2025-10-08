package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class w5 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiRelateLoader f102551d;

    public w5(FinderPoiRelateLoader finderPoiRelateLoader) {
        this.f102551d = finderPoiRelateLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        v5 v5Var = new v5(0, 0, "");
        FinderPoiRelateLoader finderPoiRelateLoader = this.f102551d;
        s9 cache = finderPoiRelateLoader.getCache();
        v5Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderPoiRelateLoader.getCache();
        v5Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        return v5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0029  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r6, int r7, java.lang.String r8, com.tencent.mm.modelbase.n1 r9) {
        /*
            r5 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r9, r0)
            boolean r0 = r9 instanceof g32.e6
            r1 = 0
            if (r0 == 0) goto L83
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetFinderRelativePoiListResponse"
            r2 = 1
            if (r6 != 0) goto L29
            if (r7 != 0) goto L29
            r3 = r9
            g32.e6 r3 = (g32.e6) r3
            com.tencent.mm.modelbase.o r3 = r3.f235444g
            com.tencent.mm.modelbase.n r3 = r3.f66621b
            com.tencent.mm.protobuf.f r3 = r3.f66604a
            kotlin.jvm.internal.o.e(r3, r0)
            wq4.t63 r3 = (wq4.t63) r3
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
            com.tencent.mm.plugin.finder.feed.model.v5 r4 = new com.tencent.mm.plugin.finder.feed.model.v5
            r4.<init>(r6, r7, r8)
            r4.setHasMore(r3)
            g32.e6 r9 = (g32.e6) r9
            com.tencent.mm.modelbase.o r6 = r9.f235444g
            com.tencent.mm.modelbase.n r7 = r6.f66621b
            com.tencent.mm.protobuf.f r7 = r7.f66604a
            kotlin.jvm.internal.o.e(r7, r0)
            wq4.t63 r7 = (wq4.t63) r7
            java.util.LinkedList r7 = r7.getList(r2)
            if (r7 == 0) goto L69
            java.util.ArrayList r1 = new java.util.ArrayList
            r8 = 10
            int r8 = ph5.d0.q(r7, r8)
            r1.<init>(r8)
            java.util.Iterator r7 = r7.iterator()
        L54:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L69
            java.lang.Object r8 = r7.next()
            wq4.yb5 r8 = (wq4.yb5) r8
            sf2.j4 r2 = new sf2.j4
            r2.<init>(r8)
            r1.add(r2)
            goto L54
        L69:
            r4.setIncrementList(r1)
            com.tencent.mm.modelbase.n r6 = r6.f66621b
            com.tencent.mm.protobuf.f r6 = r6.f66604a
            kotlin.jvm.internal.o.e(r6, r0)
            wq4.t63 r6 = (wq4.t63) r6
            r7 = 2
            com.tencent.mm.protobuf.g r6 = r6.getByteString(r7)
            r4.setLastBuffer(r6)
            int r6 = r9.f235446i
            r4.setPullType(r6)
            return r4
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.w5.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderPoiRelateLoader finderPoiRelateLoader = this.f102551d;
        g32.e6 e6Var = new g32.e6(finderPoiRelateLoader.f101692d, finderPoiRelateLoader.getLastBuffer(), finderPoiRelateLoader.getContextObj());
        e6Var.f235446i = 2;
        return e6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderPoiRelateLoader finderPoiRelateLoader = this.f102551d;
        g32.e6 e6Var = new g32.e6(finderPoiRelateLoader.f101692d, finderPoiRelateLoader.getLastBuffer(), finderPoiRelateLoader.getContextObj());
        e6Var.f235446i = 0;
        return e6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(6208);
    }
}
