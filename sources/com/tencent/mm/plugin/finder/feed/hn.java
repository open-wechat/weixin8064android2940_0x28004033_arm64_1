package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderPostPreviewUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class hn extends ji {

    /* renamed from: t */
    public final FinderPostPreviewUI f101073t;

    /* renamed from: u */
    public final int f101074u;

    /* renamed from: v */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f101075v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(FinderPostPreviewUI activity, boolean z16, String username, int i16, int i17, al2 al2Var) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(username, "username");
        this.f101073t = activity;
        this.f101074u = i16;
        this.f101376m = Integer.MIN_VALUE;
        MMActivity activity2 = this.f101370d;
        kotlin.jvm.internal.o.g(activity2, "activity");
        this.f101075v = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(activity2).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new fn(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderPreviewTimelineUIContract$Presenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    hn hnVar = this.this$0;
                    hnVar.getClass();
                    return new com.tencent.mm.plugin.finder.convert.ee(hnVar, false, Integer.MIN_VALUE, false, 8, null);
                }
                if (type != 4) {
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                hn hnVar2 = this.this$0;
                xm2.j7 j7Var = hnVar2.f101378o;
                hnVar2.getClass();
                return new com.tencent.mm.plugin.finder.convert.ag(j7Var, hnVar2, false, Integer.MIN_VALUE, false, 16, null);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            baseFeedLoader.requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        gn gnVar = new gn(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101075v;
        m0Var.v0(this.f101074u, this.f101371e, gnVar);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) == null) {
            return;
        }
        cVarO0.a(m0Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101075v;
        m0Var.onDetach();
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO0.d(m0Var);
        }
        super.onDetach();
    }
}
