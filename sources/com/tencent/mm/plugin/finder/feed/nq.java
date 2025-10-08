package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class nq extends ji {

    /* renamed from: t */
    public final boolean f102721t;

    /* renamed from: u */
    public boolean f102722u;

    /* renamed from: v */
    public int f102723v;

    /* renamed from: w */
    public di5.l f102724w;

    /* renamed from: x */
    public di5.a f102725x;

    /* renamed from: y */
    public BaseFinderFeed f102726y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq(MMActivity context, boolean z16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f102721t = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void V(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        r0 r0Var = this.f101373g;
        if (r0Var instanceof oq) {
            kotlin.jvm.internal.o.e(r0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderRingtoneTimelineContract.ViewCallback");
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderRingtoneTimelineContract$Presenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != 4) {
                    j42.k.a(this.this$0.f101243r, type);
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                nq nqVar = this.this$0;
                xm2.j7 j7Var = nqVar.f101378o;
                nqVar.getClass();
                return new lq(this.this$0, j7Var, false, this.this$0.f101376m);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        if (this.f102721t || this.f102726y != null) {
            di5.a aVar = this.f102725x;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            baseFeedLoader.requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        r0 r0Var = this.f101373g;
        WxRecyclerAdapter wxRecyclerAdapterE = r0Var != null ? r0Var.e() : null;
        if (wxRecyclerAdapterE == null) {
            return;
        }
        wxRecyclerAdapterE.E = new mq(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        di5.a aVar = this.f102725x;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
