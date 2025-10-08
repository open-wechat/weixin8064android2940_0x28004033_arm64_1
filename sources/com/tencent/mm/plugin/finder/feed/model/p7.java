package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class p7 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRelatedLoader f102396d;

    public p7(FinderRelatedLoader finderRelatedLoader) {
        this.f102396d = finderRelatedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        o7 o7Var = new o7(0, 0, "");
        FinderRelatedLoader finderRelatedLoader = this.f102396d;
        s9 cache = finderRelatedLoader.getCache();
        o7Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderRelatedLoader.getCache();
        o7Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        return o7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r9, int r10, java.lang.String r11, com.tencent.mm.modelbase.n1 r12) {
        /*
            r8 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r12, r0)
            boolean r0 = r12 instanceof g32.p5
            r1 = 0
            if (r0 == 0) goto Lc3
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetRelatedListResp"
            java.lang.String r2 = "rr"
            r3 = 1
            if (r9 != 0) goto L31
            if (r10 != 0) goto L31
            r4 = r12
            g32.p5 r4 = (g32.p5) r4
            com.tencent.mm.modelbase.o r4 = r4.f235639g
            if (r4 == 0) goto L2d
            com.tencent.mm.modelbase.n r4 = r4.f66621b
            com.tencent.mm.protobuf.f r4 = r4.f66604a
            kotlin.jvm.internal.o.e(r4, r0)
            wq4.p41 r4 = (wq4.p41) r4
            r5 = 3
            int r4 = r4.getInteger(r5)
            if (r4 == 0) goto L2b
            goto L31
        L2b:
            r4 = 0
            goto L32
        L2d:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L31:
            r4 = r3
        L32:
            com.tencent.mm.plugin.finder.feed.model.o7 r5 = new com.tencent.mm.plugin.finder.feed.model.o7
            r5.<init>(r9, r10, r11)
            g32.p5 r12 = (g32.p5) r12
            java.util.LinkedList r9 = r12.Q()
            java.util.ArrayList r10 = new java.util.ArrayList
            r11 = 10
            int r11 = ph5.d0.q(r9, r11)
            r10.<init>(r11)
            java.util.Iterator r9 = r9.iterator()
        L4c:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L6a
            java.lang.Object r11 = r9.next()
            com.tencent.mm.protocal.protobuf.FinderObject r11 = (com.tencent.mm.protocal.protobuf.FinderObject) r11
            com.tencent.mm.plugin.finder.storage.o30 r6 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion
            r7 = 256(0x100, float:3.59E-43)
            com.tencent.mm.plugin.finder.storage.FinderItem r11 = r6.a(r11, r7)
            dl2.s r6 = dl2.t.f214868a
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r11 = r6.p(r11)
            r10.add(r11)
            goto L4c
        L6a:
            r5.setIncrementList(r10)
            dl2.s r9 = dl2.t.f214868a
            java.util.LinkedList r10 = r12.Q()
            com.tencent.mm.plugin.finder.feed.model.FinderRelatedLoader r11 = r8.f102396d
            wq4.al2 r11 = r11.getContextObj()
            r9.j(r10, r3, r11)
            java.lang.String r9 = r8.getTAG()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "incrementList size: "
            r10.<init>(r11)
            java.util.List r11 = r5.getIncrementList()
            if (r11 == 0) goto L96
            int r11 = r11.size()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L97
        L96:
            r11 = r1
        L97:
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r9, r10, r1)
            int r9 = r12.f235642m
            r5.setPullType(r9)
            com.tencent.mm.modelbase.o r9 = r12.f235639g
            if (r9 == 0) goto Lbf
            com.tencent.mm.modelbase.n r9 = r9.f66621b
            com.tencent.mm.protobuf.f r9 = r9.f66604a
            kotlin.jvm.internal.o.e(r9, r0)
            wq4.p41 r9 = (wq4.p41) r9
            r10 = 2
            com.tencent.mm.protobuf.g r9 = r9.getByteString(r10)
            r5.setLastBuffer(r9)
            r5.setHasMore(r4)
            return r5
        Lbf:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        Lc3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.p7.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderRelatedLoader finderRelatedLoader = this.f102396d;
        g32.p5 p5Var = new g32.p5(finderRelatedLoader.f101763d, finderRelatedLoader.getLastBuffer(), 2, finderRelatedLoader.f101764e, finderRelatedLoader.f101765f, finderRelatedLoader.f101766g, finderRelatedLoader.getContextObj());
        p5Var.f235642m = 2;
        return p5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3688);
    }
}
