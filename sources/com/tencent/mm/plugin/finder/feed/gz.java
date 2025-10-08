package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class gz implements or, s65.l1 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f100992d;

    /* renamed from: e, reason: collision with root package name */
    public final nr f100993e;

    /* renamed from: f, reason: collision with root package name */
    public final View f100994f;

    /* renamed from: g, reason: collision with root package name */
    public final Fragment f100995g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f100996h;

    /* renamed from: i, reason: collision with root package name */
    public FinderLikeDrawer f100997i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f100998m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f100999n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f101000o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f101001p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f101002q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f101003r;

    /* renamed from: s, reason: collision with root package name */
    public s65.o3 f101004s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f101005t;

    /* renamed from: u, reason: collision with root package name */
    public int f101006u;

    public gz(MMActivity baseContext, nr presenter, View parent, Fragment fragment) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f100992d = baseContext;
        this.f100993e = presenter;
        this.f100994f = parent;
        this.f100995g = fragment;
        this.f100996h = oh5.h.a(new cz(this));
        this.f100998m = oh5.h.a(new dz(this));
        this.f100999n = oh5.h.a(new ty(this));
        oh5.h.a(new ez(this));
        this.f101000o = oh5.h.a(new sy(this));
        this.f101001p = oh5.h.a(new fz(this));
        this.f101002q = oh5.h.a(new bz(this));
        this.f101005t = oh5.h.a(new vy(this));
    }

    @Override // s65.l1
    public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }

    @Override // s65.l1
    public void e(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineViewCallback", "[onOverStop]", null);
    }

    @Override // s65.l1
    public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }

    public final RefreshLoadMoreLayout g() {
        Object value = ((oh5.n) this.f100996h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RefreshLoadMoreLayout) value;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f100992d;
    }

    public RecyclerView getRecyclerView() {
        return g().getRecyclerView();
    }

    public final boolean j() {
        return ((Boolean) ((oh5.n) this.f101002q).getValue()).booleanValue() && this.f101006u == 4 && !this.f101003r;
    }

    public void l(boolean z16) {
        View viewFindViewById = this.f100994f.findViewById(R.id.f40934e04);
        if (viewFindViewById != null) {
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineViewCallback", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderTimelineViewCallback", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineViewCallback", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderTimelineViewCallback", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
