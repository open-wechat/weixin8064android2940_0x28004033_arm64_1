package com.tencent.mm.plugin.finder.lottery.history;

import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class l extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f113929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderLotteryContract.ViewCallback f113930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, BaseFinderLotteryContract.ViewCallback viewCallback) {
        super(1);
        this.f113929d = nVar;
        this.f113930e = viewCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13) {
        /*
            r12 = this;
            com.tencent.mm.plugin.finder.feed.model.internal.IResponse r13 = (com.tencent.mm.plugin.finder.feed.model.internal.IResponse) r13
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.o.g(r13, r0)
            com.tencent.mm.plugin.finder.lottery.history.n r0 = r12.f113929d
            com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract$ViewCallback r1 = r0.f115639f
            r2 = 0
            if (r1 == 0) goto L13
            com.tencent.mm.view.RefreshLoadMoreLayout r1 = r1.a()
            goto L14
        L13:
            r1 = r2
        L14:
            if (r1 != 0) goto L17
            goto L1e
        L17:
            boolean r3 = r13.getHasMore()
            r1.setEnableLoadMore(r3)
        L1e:
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r1 = r0.e()
            int r1 = r1.v()
            r3 = 0
            if (r1 != 0) goto L3c
            java.util.List r1 = r13.getIncrementList()
            r4 = 1
            if (r1 == 0) goto L38
            int r1 = r1.size()
            if (r1 != 0) goto L38
            r1 = r4
            goto L39
        L38:
            r1 = r3
        L39:
            if (r1 == 0) goto L3c
            goto L3d
        L3c:
            r4 = r3
        L3d:
            boolean r1 = r13 instanceof com.tencent.mm.plugin.finder.feed.model.x3
            if (r1 == 0) goto L44
            com.tencent.mm.plugin.finder.feed.model.x3 r13 = (com.tencent.mm.plugin.finder.feed.model.x3) r13
            goto L45
        L44:
            r13 = r2
        L45:
            if (r13 == 0) goto L79
            wq4.tr1 r6 = r13.f102581a
            if (r6 == 0) goto L79
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r1 = r0.e()
            int r1 = r1.X()
            if (r1 != 0) goto L6a
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r1 = r0.e()
            sf2.z2 r11 = new sf2.z2
            java.lang.String r8 = r13.f102583c
            java.lang.String r9 = r13.f102584d
            int r10 = r13.f102585e
            r5 = r11
            r7 = r4
            r5.<init>(r6, r7, r8, r9, r10)
            r5 = 2
            c75.n0.O(r1, r11, r3, r5, r2)
        L6a:
            boolean r1 = r0.f113933h
            boolean r13 = r13.f102582b
            if (r1 == r13) goto L79
            r0.f113933h = r13
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r13 = r0.e()
            r13.notifyDataSetChanged()
        L79:
            if (r4 == 0) goto L85
            com.tencent.mm.plugin.finder.lottery.history.k r13 = new com.tencent.mm.plugin.finder.lottery.history.k
            com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract$ViewCallback r0 = r12.f113930e
            r13.<init>(r0)
            ah0.v.V(r13)
        L85:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.lottery.history.l.invoke(java.lang.Object):java.lang.Object");
    }
}
