package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ou implements vt {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f102811d;

    /* renamed from: e, reason: collision with root package name */
    public final ut f102812e;

    /* renamed from: f, reason: collision with root package name */
    public final View f102813f;

    /* renamed from: g, reason: collision with root package name */
    public final Fragment f102814g;

    /* renamed from: h, reason: collision with root package name */
    public final String f102815h;

    /* renamed from: i, reason: collision with root package name */
    public final jd0 f102816i;

    /* renamed from: m, reason: collision with root package name */
    public WxRecyclerAdapter f102817m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f102818n;

    public ou(MMActivity baseContext, ut presenter, View parent, Fragment fragment) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f102811d = baseContext;
        this.f102812e = presenter;
        this.f102813f = parent;
        this.f102814g = fragment;
        this.f102815h = "FinderTimelineMachineContract.ViewCallback";
        this.f102816i = new xc0(0, null, 3, null);
        this.f102818n = oh5.h.a(new nu(this));
    }

    @Override // gj2.b
    public View a() {
        return this.f102813f;
    }

    public final WxRecyclerAdapter e() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f102817m;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public final RefreshLoadMoreLayout f() {
        Object value = ((oh5.n) this.f102818n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RefreshLoadMoreLayout) value;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f102811d;
    }

    public RecyclerView getRecyclerView() {
        return f().getRecyclerView();
    }
}
