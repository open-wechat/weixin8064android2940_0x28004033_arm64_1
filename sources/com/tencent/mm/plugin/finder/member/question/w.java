package com.tencent.mm.plugin.finder.member.question;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.i70;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import hf2.a0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class w implements gj2.c {

    /* renamed from: d */
    public final View f114446d;

    /* renamed from: e */
    public final s f114447e;

    /* renamed from: f */
    public final String f114448f;

    /* renamed from: g */
    public final int f114449g;

    /* renamed from: h */
    public final int f114450h;

    /* renamed from: i */
    public final MMActivity f114451i;

    /* renamed from: m */
    public View f114452m;

    /* renamed from: n */
    public View f114453n;

    /* renamed from: o */
    public View f114454o;

    /* renamed from: p */
    public View f114455p;

    /* renamed from: q */
    public FinderRefreshLayout f114456q;

    /* renamed from: r */
    public RecyclerView f114457r;

    /* renamed from: s */
    public View f114458s;

    /* renamed from: t */
    public com.tencent.mm.plugin.finder.member.convert.c f114459t;

    public w(MMActivity activity, View rootView, s presenter, String finderAuthorUsername, int i16, int i17) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        this.f114446d = rootView;
        this.f114447e = presenter;
        this.f114448f = finderAuthorUsername;
        this.f114449g = i16;
        this.f114450h = i17;
        this.f114451i = activity;
    }

    public final FinderRefreshLayout a() {
        FinderRefreshLayout finderRefreshLayout = this.f114456q;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        kotlin.jvm.internal.o.o("refreshLayout");
        throw null;
    }

    public final void e() {
        View view = this.f114452m;
        if (view == null) {
            kotlin.jvm.internal.o.o("emptyLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f114455p;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f114454o;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("retryTip");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f114453n;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("progress");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void f(boolean z16, boolean z17) {
        if (z16) {
            if (this.f114449g == 5) {
                MMActivity activity = this.f114451i;
                kotlin.jvm.internal.o.g(activity, "activity");
                a0 a0Var = (a0) z.f207384a.a(activity).e(a0.class);
                if (a0Var != null) {
                    ah0.v.T(0L, new i70(a0Var, 1, false));
                }
            }
            View view = this.f114452m;
            if (view == null) {
                kotlin.jvm.internal.o.o("emptyLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f114455p;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f114454o;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("retryTip");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f114453n;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("progress");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = this.f114452m;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("emptyLayout");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!z17) {
                View view6 = this.f114458s;
                if (view6 == null) {
                    kotlin.jvm.internal.o.o("footer");
                    throw null;
                }
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showSuccess", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            a().z(true);
        }
        View view7 = this.f114452m;
        if (view7 != null) {
            view7.setOnClickListener(null);
        } else {
            kotlin.jvm.internal.o.o("emptyLayout");
            throw null;
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f114451i;
    }
}
