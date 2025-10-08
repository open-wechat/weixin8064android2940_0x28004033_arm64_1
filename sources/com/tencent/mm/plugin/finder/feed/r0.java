package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderFavDrawer;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class r0 implements gj2.c {

    /* renamed from: d */
    public final MMActivity f103030d;

    /* renamed from: e */
    public final l0 f103031e;

    /* renamed from: f */
    public final oh5.g f103032f;

    /* renamed from: g */
    public FinderLikeDrawer f103033g;

    /* renamed from: h */
    public FinderLikeDrawer f103034h;

    /* renamed from: i */
    public FinderFavDrawer f103035i;

    /* renamed from: m */
    public FinderLikeDrawer f103036m;

    /* renamed from: n */
    public WxRecyclerAdapter f103037n;

    /* renamed from: o */
    public com.tencent.mm.plugin.finder.ui.i6 f103038o;

    /* renamed from: p */
    public boolean f103039p;

    public r0(MMActivity context, l0 presenter, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f103030d = context;
        this.f103031e = presenter;
        this.f103032f = oh5.h.a(new p0(this));
        this.f103039p = true;
    }

    public WxRecyclerAdapter a(c75.s convertFactory, ArrayList data, boolean z16) {
        kotlin.jvm.internal.o.g(convertFactory, "convertFactory");
        kotlin.jvm.internal.o.g(data, "data");
        return new WxRecyclerAdapter(convertFactory, data, z16);
    }

    public WxRecyclerAdapter e() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f103037n;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public com.tencent.mm.plugin.finder.view.s4 f() {
        MMActivity activity = this.f103030d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((com.tencent.mm.plugin.finder.viewmodel.component.y7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).C3();
    }

    public abstract View g();

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f103030d;
    }

    public RecyclerView getRecyclerView() {
        return l().getRecyclerView();
    }

    public FinderLikeDrawer j() {
        FinderLikeDrawer finderLikeDrawer = this.f103033g;
        if (finderLikeDrawer != null) {
            return finderLikeDrawer;
        }
        kotlin.jvm.internal.o.o("likeDrawer");
        throw null;
    }

    public final RefreshLoadMoreLayout l() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f103032f).getValue();
    }

    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        o();
        p(data);
    }

    public void o() {
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        MMActivity mMActivity = this.f103030d;
        Window window = mMActivity.getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        this.f103033g = pbVar.a(mMActivity, window, 2, false);
        Window window2 = mMActivity.getWindow();
        kotlin.jvm.internal.o.f(window2, "getWindow(...)");
        this.f103034h = pbVar.a(mMActivity, window2, 1, false);
        com.tencent.mm.plugin.finder.view.r8 r8Var = FinderFavDrawer.B;
        Window window3 = mMActivity.getWindow();
        kotlin.jvm.internal.o.f(window3, "getWindow(...)");
        this.f103035i = r8Var.a(mMActivity, window3, 0);
        Window window4 = mMActivity.getWindow();
        kotlin.jvm.internal.o.f(window4, "getWindow(...)");
        this.f103036m = pbVar.a(mMActivity, window4, 4, false);
    }

    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        final RecyclerView recyclerView = l().getRecyclerView();
        MMActivity activity = this.f103030d;
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(activity);
        finderLinearLayoutManager.f124614x = 25.0f;
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        finderLinearLayoutManager.f124615y = ((Number) a20.f118939a.w0().p()).intValue();
        finderLinearLayoutManager.f124616z = 100;
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        com.tencent.mm.plugin.finder.ui.i6 i6Var = null;
        if (recyclerView instanceof FinderRecyclerView) {
            FinderRecyclerView finderRecyclerView = (FinderRecyclerView) recyclerView;
            RecyclerView.LayoutManager layoutManager = finderRecyclerView.getLayoutManager();
            FinderRecyclerView.h1(finderRecyclerView, layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null, null, 2, null);
        }
        WxRecyclerAdapter wxRecyclerAdapterA = a(this.f103031e.f(), data, q());
        this.f103037n = wxRecyclerAdapterA;
        if (wxRecyclerAdapterA == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        recyclerView.setAdapter(wxRecyclerAdapterA);
        if (this.f103039p) {
            com.tencent.mm.plugin.finder.ui.i6 i6Var2 = this.f103038o;
            if (i6Var2 == null) {
                i6Var2 = new com.tencent.mm.plugin.finder.ui.i6();
            }
            i6Var = i6Var2;
            this.f103038o = i6Var;
        }
        if (i6Var != null) {
            i6Var.b(recyclerView);
        }
        l().setActionCallback(new o0(this, recyclerView));
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            nVarM3.d(recyclerView);
        }
        if (((Boolean) ((o32.g) ((oh5.n) a20.Wa).getValue()).p()).booleanValue()) {
            activity.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.finder.feed.FinderBaseFeedUIContract$ViewCallback$initRecyclerView$4
                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(androidx.lifecycle.y owner) {
                    kotlin.jvm.internal.o.g(owner, "owner");
                    recyclerView.setAdapter(null);
                    this.f103030d.getLifecycle().c(this);
                }
            });
        }
        s();
    }

    public boolean q() {
        return this instanceof oq;
    }

    public void r(int i16) {
    }

    public abstract void s();

    public RefreshLoadMoreLayout t() {
        View viewFindViewById = this.f103030d.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (RefreshLoadMoreLayout) viewFindViewById;
    }
}
