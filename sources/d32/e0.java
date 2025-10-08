package d32;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.e4;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.m0;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.a8;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import p62.b4;
import pp2.h7;
import pp2.i7;
import pp2.k9;
import s65.q3;

/* loaded from: classes2.dex */
public final class e0 extends ji {

    /* renamed from: t */
    public final m0 f207757t;

    /* renamed from: u */
    public final i7 f207758u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f207757t = ((a8) d05.z.f207384a.a(context).a(a8.class)).f125721d;
        this.f207758u = ((b4) ((h7) d05.z.f207384a.a(context).c(h7.class))).f324651d;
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
        r0 r0Var;
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (!reason.f352596i || !reason.f352593f || (r0Var = this.f101373g) == null || (recyclerView = r0Var.getRecyclerView()) == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
        m2.j(this.f101243r, "[smoothScrollToNextPosition] nextPosition=" + iW, null);
        recyclerView.post(new d0(recyclerView, iW));
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        b0 b0Var = new b0(this);
        m0 m0Var = this.f207757t;
        m0Var.v0(2, this.f101371e, b0Var);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar != null && (cVarO02 = k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(m0Var);
        }
        i7 i7Var = this.f207758u;
        c0 c0Var = new c0(this);
        r0 r0Var = this.f101373g;
        ((e4) i7Var).x0(c0Var, r0Var != null ? r0Var.getRecyclerView() : null);
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar2 = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar2 == null || (cVarO0 = k9.O0(jzVar2, 0, 1, null)) == null) {
            return;
        }
        e4 e4Var = (e4) i7Var;
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        h42.c cVarO02;
        m0 m0Var = this.f207757t;
        m0Var.onDetach();
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar != null && (cVarO02 = k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.d(m0Var);
        }
        i7 i7Var = this.f207758u;
        ((e4) i7Var).onDetach();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar2 = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar2 != null && (cVarO0 = k9.O0(jzVar2, 0, 1, null)) != null) {
            e4 e4Var = (e4) i7Var;
            e4Var.getClass();
            cVarO0.d(e4Var);
        }
        super.onDetach();
    }
}
