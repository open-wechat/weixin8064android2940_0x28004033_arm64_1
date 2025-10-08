package com.tencent.mm.plugin.finder.nearby.video;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bg2.u1;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import wq4.al2;

/* loaded from: classes9.dex */
public final class d0 implements b {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f115238d;

    /* renamed from: e, reason: collision with root package name */
    public final AbsNearByFragment f115239e;

    /* renamed from: f, reason: collision with root package name */
    public final a f115240f;

    /* renamed from: g, reason: collision with root package name */
    public final View f115241g;

    /* renamed from: h, reason: collision with root package name */
    public final jd0 f115242h;

    /* renamed from: i, reason: collision with root package name */
    public int f115243i;

    /* renamed from: m, reason: collision with root package name */
    public final u1 f115244m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f115245n;

    /* renamed from: o, reason: collision with root package name */
    public final dj2.f f115246o;

    public d0(MMActivity baseContext, AbsNearByFragment fragment, a presenter, View parent) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f115238d = baseContext;
        this.f115239e = fragment;
        this.f115240f = presenter;
        this.f115241g = parent;
        this.f115242h = new r(baseContext);
        this.f115243i = -1;
        this.f115244m = new u1(baseContext, fragment, 15, null);
        this.f115245n = oh5.h.a(new c0(this));
        this.f115246o = new dj2.f(baseContext, a().getInteger(5));
    }

    public final al2 a() {
        AbsNearByFragment fragment = this.f115239e;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        return ((jz) d05.z.f207384a.b(fragment).a(jz.class)).J3();
    }

    public RefreshLoadMoreLayout c() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutE = e();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutE, "<get-rlLayout>(...)");
        return refreshLoadMoreLayoutE;
    }

    public final RefreshLoadMoreLayout e() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f115245n).getValue();
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f115238d;
    }

    public RecyclerView getRecyclerView() {
        return e().getRecyclerView();
    }
}
