package com.tencent.mm.plugin.finder.gallery;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.qg;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import s65.q3;
import xm2.j7;

/* loaded from: classes2.dex */
public final class r0 extends ji {

    /* renamed from: t, reason: collision with root package name */
    public final int f105567t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f105568u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(MMActivity context, int i16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f105567t = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void V(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        if (r0Var instanceof t0) {
            kotlin.jvm.internal.o.e(r0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.gallery.FinderGalleryTimelineContract.ViewCallback");
            t0 t0Var = (t0) r0Var;
            if (reason.f352593f) {
                RecyclerView recyclerView = t0Var.l().getRecyclerView();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
                int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
                if (iW < t0Var.e().getData().size()) {
                    recyclerView.post(new s0(recyclerView, iW));
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.gallery.FinderGalleryTimelineContract$Presenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    this.this$0.getClass();
                    return new p0(this.this$0, false, this.this$0.f101376m);
                }
                if (type == 4) {
                    r0 r0Var = this.this$0;
                    j7 j7Var = r0Var.f101378o;
                    r0Var.getClass();
                    return new o0(this.this$0, j7Var, false, this.this$0.f101376m);
                }
                if (type != 9) {
                    if (type != 2003) {
                        j42.k.a(this.this$0.f101243r, type);
                        return new l2();
                    }
                    r0 r0Var2 = this.this$0;
                    MMActivity activity = r0Var2.f101370d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    return new qg(r0Var2, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), 0);
                }
                r0 r0Var3 = this.this$0;
                j7 j7Var2 = r0Var3.f101378o;
                r0Var3.getClass();
                r0 r0Var4 = this.this$0;
                int i16 = r0Var4.f101376m;
                MMActivity context = r0Var4.f101370d;
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                return new xe(j7Var2, r0Var3, false, i16, jzVar != null ? jzVar.f126830m : 0);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        WxRecyclerAdapter wxRecyclerAdapterE = r0Var != null ? r0Var.e() : null;
        if (wxRecyclerAdapterE == null) {
            return;
        }
        wxRecyclerAdapterE.E = new q0(this);
    }
}
