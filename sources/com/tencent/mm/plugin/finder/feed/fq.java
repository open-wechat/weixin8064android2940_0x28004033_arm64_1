package com.tencent.mm.plugin.finder.feed;

import java.util.List;

/* loaded from: classes2.dex */
public final class fq extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRetransmitSourceContract$Loader f100901d;

    public fq(FinderRetransmitSourceContract$Loader finderRetransmitSourceContract$Loader) {
        this.f100901d = finderRetransmitSourceContract$Loader;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r7, int r8, java.lang.String r9, com.tencent.mm.modelbase.n1 r10) {
        /*
            r6 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r10, r0)
            g32.y5 r10 = (g32.y5) r10
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOriginalUserFeedsResponse"
            if (r7 != 0) goto L22
            if (r8 != 0) goto L22
            com.tencent.mm.modelbase.o r1 = r10.f235816m
            com.tencent.mm.modelbase.n r1 = r1.f66621b
            com.tencent.mm.protobuf.f r1 = r1.f66604a
            kotlin.jvm.internal.o.e(r1, r0)
            wq4.xf2 r1 = (wq4.xf2) r1
            r2 = 2
            int r1 = r1.getInteger(r2)
            if (r1 == 0) goto L20
            goto L22
        L20:
            r1 = 0
            goto L23
        L22:
            r1 = 1
        L23:
            java.util.List r2 = r10.f235818o
            if (r2 != 0) goto L2c
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
        L2c:
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = ph5.d0.q(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L3b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L51
            java.lang.Object r4 = r2.next()
            com.tencent.mm.plugin.finder.storage.FinderItem r4 = (com.tencent.mm.plugin.finder.storage.FinderItem) r4
            dl2.s r5 = dl2.t.f214868a
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = r5.p(r4)
            r3.add(r4)
            goto L3b
        L51:
            com.tencent.mm.plugin.finder.feed.hq r2 = new com.tencent.mm.plugin.finder.feed.hq
            r2.<init>(r7, r8, r9)
            r2.setIncrementList(r3)
            int r7 = r10.f235814h
            r2.setPullType(r7)
            com.tencent.mm.modelbase.o r7 = r10.f235816m
            com.tencent.mm.modelbase.n r7 = r7.f66621b
            com.tencent.mm.protobuf.f r7 = r7.f66604a
            kotlin.jvm.internal.o.e(r7, r0)
            wq4.xf2 r7 = (wq4.xf2) r7
            r8 = 3
            com.tencent.mm.protobuf.g r7 = r7.getByteString(r8)
            r2.setLastBuffer(r7)
            r2.setHasMore(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.fq.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderRetransmitSourceContract$Loader finderRetransmitSourceContract$Loader = this.f100901d;
        return new g32.y5(finderRetransmitSourceContract$Loader.f100307d, finderRetransmitSourceContract$Loader.f100308e, finderRetransmitSourceContract$Loader.f100309f, finderRetransmitSourceContract$Loader.getLastBuffer(), 2, finderRetransmitSourceContract$Loader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderRetransmitSourceContract$Loader finderRetransmitSourceContract$Loader = this.f100901d;
        return new g32.y5(finderRetransmitSourceContract$Loader.f100307d, finderRetransmitSourceContract$Loader.f100308e, finderRetransmitSourceContract$Loader.f100309f, finderRetransmitSourceContract$Loader.getLastBuffer(), 0, finderRetransmitSourceContract$Loader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3581);
    }
}
