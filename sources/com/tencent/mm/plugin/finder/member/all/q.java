package com.tencent.mm.plugin.finder.member.all;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class q implements gj2.c {

    /* renamed from: d */
    public final View f114179d;

    /* renamed from: e */
    public final m f114180e;

    /* renamed from: f */
    public final String f114181f;

    /* renamed from: g */
    public final int f114182g;

    /* renamed from: h */
    public final MMActivity f114183h;

    /* renamed from: i */
    public View f114184i;

    /* renamed from: m */
    public View f114185m;

    /* renamed from: n */
    public View f114186n;

    /* renamed from: o */
    public View f114187o;

    /* renamed from: p */
    public FinderRefreshLayout f114188p;

    /* renamed from: q */
    public RecyclerView f114189q;

    /* renamed from: r */
    public View f114190r;

    /* renamed from: s */
    public com.tencent.mm.plugin.finder.member.convert.c f114191s;

    public q(MMActivity activity, View rootView, m presenter, String finderAuthorUsername, int i16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        this.f114179d = rootView;
        this.f114180e = presenter;
        this.f114181f = finderAuthorUsername;
        this.f114182g = i16;
        this.f114183h = activity;
    }

    public final FinderRefreshLayout a() {
        FinderRefreshLayout finderRefreshLayout = this.f114188p;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        kotlin.jvm.internal.o.o("refreshLayout");
        throw null;
    }

    public final void e(boolean z16, boolean z17) {
        if (z16) {
            View view = this.f114184i;
            if (view == null) {
                kotlin.jvm.internal.o.o("emptyLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f114187o;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f114186n;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("retryTip");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f114185m;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("progress");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = this.f114184i;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("emptyLayout");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!z17) {
                View view6 = this.f114190r;
                if (view6 == null) {
                    kotlin.jvm.internal.o.o("footer");
                    throw null;
                }
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            a().z(true);
        }
        View view7 = this.f114184i;
        if (view7 != null) {
            view7.setOnClickListener(null);
        } else {
            kotlin.jvm.internal.o.o("emptyLayout");
            throw null;
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f114183h;
    }
}
