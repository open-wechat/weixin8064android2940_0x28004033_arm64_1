package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.AbstractList;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class ji extends l0 {

    /* renamed from: r */
    public final String f101243r;

    /* renamed from: s */
    public BaseFeedLoader f101244s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(MMActivity context) {
        super(context, 0, 2, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f101243r = "Finder.FinderLoaderFeedUIContract.Presenter";
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void J() {
        BaseFeedLoader baseFeedLoader;
        r0 r0Var = this.f101373g;
        kotlin.jvm.internal.o.e(r0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderLoaderFeedUIContract.ViewCallback");
        s65.q1 q1VarU = ((mi) r0Var).u();
        if (q1VarU != null && (baseFeedLoader = this.f101244s) != null) {
            Dispatcher.register$default(baseFeedLoader, q1VarU, false, 2, null);
        }
        r0 r0Var2 = this.f101373g;
        kotlin.jvm.internal.o.d(r0Var2);
        BaseFeedLoader baseFeedLoader2 = this.f101244s;
        kotlin.jvm.internal.o.d(baseFeedLoader2);
        r0Var2.n(baseFeedLoader2.getDataListJustForAdapter());
    }

    @Override // com.tencent.mm.plugin.finder.feed.nn
    public int c(BaseFinderFeed feed) {
        AbstractList dataListJustForAdapter;
        kotlin.jvm.internal.o.g(feed, "feed");
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == null) {
            return -1;
        }
        return dataListJustForAdapter.indexOf(feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.nn
    public ArrayList e() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            return baseFeedLoader.getDataListJustForAdapter();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new FinderLoaderFeedUIContract$Presenter$buildItemCoverts$1(this);
    }

    public boolean l0() {
        return false;
    }

    public void m0() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestInit$default(baseFeedLoader, false, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader r11, com.tencent.mm.plugin.finder.feed.mi r12) {
        /*
            r10 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.o.g(r12, r0)
            r10.f101244s = r11
            super.M(r12)
            androidx.recyclerview.widget.RecyclerView r12 = r12.getRecyclerView()
            r0 = 2131304635(0x7f0920bb, float:1.8227418E38)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r12.setTag(r0, r1)
            com.tencent.mm.ui.MMActivity r0 = r10.f101370d
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.o.g(r0, r1)
            d05.z r2 = d05.z.f207384a
            d05.v r2 = r2.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC> r3 = com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC.class
            androidx.lifecycle.c1 r2 = r2.a(r3)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC r2 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC) r2
            r2.C3(r12)
            com.tencent.mm.plugin.finder.storage.a20 r12 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r12 = com.tencent.mm.plugin.finder.storage.a20.f119015f0
            oh5.n r12 = (oh5.n) r12
            java.lang.Object r12 = r12.getValue()
            q32.a r12 = (q32.a) r12
            java.lang.Object r12 = r12.p()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r2 = 0
            r3 = 1
            if (r12 != 0) goto L68
            com.tencent.mm.plugin.finder.storage.a20 r12 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r12 = com.tencent.mm.plugin.finder.storage.a20.f119030g0
            oh5.n r12 = (oh5.n) r12
            java.lang.Object r12 = r12.getValue()
            q32.a r12 = (q32.a) r12
            java.lang.Object r12 = r12.p()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L66
            goto L68
        L66:
            r12 = r2
            goto L69
        L68:
            r12 = r3
        L69:
            if (r12 == 0) goto La5
            kotlin.jvm.internal.o.g(r0, r1)
            d05.z r12 = d05.z.f207384a
            d05.v r12 = r12.a(r0)
            java.lang.Class<f73.n> r1 = f73.n.class
            androidx.lifecycle.c1 r12 = r12.a(r1)
            r4 = r12
            f73.n r4 = (f73.n) r4
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r5 = r11.getDataListJustForAdapter()
            r6 = 0
            xm2.j7 r7 = r10.f101378o
            java.lang.String r11 = "context"
            kotlin.jvm.internal.o.g(r0, r11)
            d05.z r11 = d05.z.f207384a
            d05.v r11 = r11.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r12 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r11 = r11.a(r12)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r11 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r11
            r12 = 0
            if (r11 == 0) goto La0
            h42.c r11 = pp2.k9.O0(r11, r2, r3, r12)
            r8 = r11
            goto La1
        La0:
            r8 = r12
        La1:
            r9 = -1
            r4.C3(r5, r6, r7, r8, r9)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ji.n0(com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.mi):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        BaseFeedLoader baseFeedLoader;
        r0 r0Var = this.f101373g;
        kotlin.jvm.internal.o.e(r0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderLoaderFeedUIContract.ViewCallback");
        s65.q1 q1VarU = ((mi) r0Var).u();
        if (q1VarU != null && (baseFeedLoader = this.f101244s) != null) {
            baseFeedLoader.unregister(q1VarU);
        }
        super.onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public sf2.j5 r(int i16) {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            return (sf2.j5) baseFeedLoader.safeGet(i16);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public String s() {
        return this.f101243r;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public DataBuffer t() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        kotlin.jvm.internal.o.d(baseFeedLoader);
        return baseFeedLoader.getDataListJustForAdapter();
    }
}
