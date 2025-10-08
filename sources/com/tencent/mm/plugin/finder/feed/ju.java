package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.view.FinderTagView;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.sr0;
import wq4.tr0;
import wq4.vb5;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class ju implements ut {

    /* renamed from: d */
    public final MMActivity f101270d;

    /* renamed from: e */
    public final FinderFeedRelTimelineLoader f101271e;

    /* renamed from: f */
    public final to2.l0 f101272f;

    /* renamed from: g */
    public final to2.y1 f101273g;

    /* renamed from: h */
    public final boolean f101274h;

    /* renamed from: i */
    public vt f101275i;

    /* renamed from: m */
    public int f101276m;

    /* renamed from: n */
    public final sf2.s f101277n;

    /* renamed from: o */
    public tr0 f101278o;

    /* renamed from: p */
    public vr2 f101279p;

    /* renamed from: q */
    public final FinderTimelineFeedLoader f101280q;

    /* renamed from: r */
    public final s65.q1 f101281r;

    /* renamed from: s */
    public final sf2.t f101282s;

    /* renamed from: t */
    public IListener f101283t;

    /* renamed from: u */
    public final sf2.r f101284u;

    public ju(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f101270d = activity;
        com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
        int i16 = l0Var.a(4).f102173d;
        d05.u uVar = d05.u.f207372a;
        this.f101271e = new FinderFeedRelTimelineLoader(0L, "", 4, null, i16, false, null, null, null, null, 0, null, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) uVar.c(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), 0.0f, 0.0f, 28648, null);
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var2 = (to2.l0) c1VarA;
        this.f101272f = l0Var2;
        androidx.lifecycle.c1 c1VarA2 = uVar.e(dz0.w6.class).a(to2.y1.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        this.f101273g = (to2.y1) c1VarA2;
        boolean zF3 = l0Var2.F3(4);
        this.f101274h = zF3;
        this.f101277n = new sf2.s();
        FinderTimelineFeedLoader finderTimelineFeedLoader = new FinderTimelineFeedLoader(l0Var.a(4), !zF3 ? 1 : 0, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) uVar.c(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), null, null, 24, null);
        finderTimelineFeedLoader.setInitDone(new yt(finderTimelineFeedLoader, this));
        this.f101280q = finderTimelineFeedLoader;
        this.f101281r = new iu(this);
        this.f101282s = new sf2.t(new vb5());
        this.f101284u = new sf2.r();
    }

    public final vt c() {
        vt vtVar = this.f101275i;
        if (vtVar != null) {
            return vtVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    public final void e() {
        if (this.f101278o != null) {
            vb5 vb5Var = new vb5();
            vb5Var.set(0, new LinkedList());
            tr0 tr0Var = this.f101278o;
            kotlin.jvm.internal.o.d(tr0Var);
            LinkedList<sr0> list = tr0Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getCategoryInfo(...)");
            for (sr0 sr0Var : list) {
                vr2 vr2Var = new vr2();
                vr2Var.set(0, sr0Var.getString(0));
                vb5Var.getList(0).add(vr2Var);
            }
            sf2.t tVar = this.f101282s;
            tVar.getClass();
            tVar.f355599d = vb5Var;
            c75.n0.f0(((ou) c()).e(), tVar.hashCode(), false, 2, null);
            ou ouVar = (ou) c();
            FinderTagView.f123659w.a();
            View viewFindViewById = ouVar.f102813f.findViewById(R.id.egh);
            if (viewFindViewById != null) {
                View view = ((ou) c()).f102813f;
                kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).removeView(viewFindViewById);
            }
            c75.n0.O(((ou) c()).e(), tVar, false, 2, null);
        }
    }

    public final void f(di5.a aVar) {
        RecyclerView.LayoutManager layoutManager = ((ou) c()).getRecyclerView().getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineMachinePresenter", "scrollToTop", "(Lkotlin/jvm/functions/Function0;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelineMachinePresenter", "scrollToTop", "(Lkotlin/jvm/functions/Function0;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            ((ou) c()).getRecyclerView().post(new hu(layoutManager, aVar));
        }
    }

    @Override // gj2.a
    public void onDetach() {
        this.f101280q.unregister(((ou) c()).f());
        IListener iListener = this.f101283t;
        if (iListener != null) {
            iListener.dead();
        }
    }
}
