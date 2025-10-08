package l32;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f295568a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f295569b;

    /* renamed from: c, reason: collision with root package name */
    public FinderRefreshLayout f295570c;

    /* renamed from: d, reason: collision with root package name */
    public WxRecyclerView f295571d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f295572e;

    /* renamed from: f, reason: collision with root package name */
    public View f295573f;

    /* renamed from: g, reason: collision with root package name */
    public View f295574g;

    /* renamed from: h, reason: collision with root package name */
    public View f295575h;

    public l0(Activity context, i0 presenter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f295568a = context;
        this.f295569b = presenter;
    }

    public final FrameLayout a() {
        FrameLayout frameLayout = this.f295572e;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("loadingLayout");
        throw null;
    }

    public final WxRecyclerView b() {
        WxRecyclerView wxRecyclerView = this.f295571d;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final View c() {
        View view = this.f295575h;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final FinderRefreshLayout d() {
        FinderRefreshLayout finderRefreshLayout = this.f295570c;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    public final void e() {
        a().setVisibility(8);
        c().setOnClickListener(null);
    }

    public final void f() {
        a().setVisibility(0);
        View view = this.f295573f;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/collection/FinderCollectionViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f295574g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/collection/FinderCollectionViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewC = c();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewC, arrayList3.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewC, "com/tencent/mm/plugin/finder/collection/FinderCollectionViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
