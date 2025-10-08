package p62;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ProgressBar;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class q1 implements k0 {

    /* renamed from: d */
    public final View f325067d;

    /* renamed from: e */
    public final MMActivity f325068e;

    /* renamed from: f */
    public final tb2.e f325069f;

    /* renamed from: g */
    public final j0 f325070g;

    /* renamed from: h */
    public final String f325071h;

    /* renamed from: i */
    public com.tencent.mm.plugin.finder.live.widget.u5 f325072i;

    /* renamed from: m */
    public com.tencent.mm.plugin.finder.live.widget.y5 f325073m;

    public q1(View root, MMActivity activity, tb2.e liveData, j0 j0Var) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f325067d = root;
        this.f325068e = activity;
        this.f325069f = liveData;
        this.f325070g = j0Var;
        this.f325071h = "FinderLiveAnchorMusicViewCallback";
    }

    public void a(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.widget.u5 u5Var = this.f325072i;
        if (u5Var != null) {
            if (z16) {
                com.tencent.mm.plugin.finder.live.widget.d0.J(u5Var, null, true, (int) (nk.b(u5Var.f111497e).y * 0.75f), 1, null);
            }
            View view = u5Var.P;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = u5Var.T;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = u5Var.U;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ProgressBar progressBar = u5Var.f113280x0;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            u5Var.Q(false);
        }
    }

    public void e(List musicData) throws Resources.NotFoundException {
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.o.g(musicData, "musicData");
        com.tencent.mm.plugin.finder.live.widget.u5 u5Var = this.f325072i;
        if (u5Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.J(u5Var, null, true, (int) (nk.b(u5Var.f111497e).y * 0.75f), 1, null);
            com.tencent.mm.sdk.platformtools.m2.j(u5Var.K, "showMusicView size:" + musicData.size(), null);
            View view = u5Var.P;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = u5Var.T;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = u5Var.U;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            WxRecyclerView wxRecyclerView = u5Var.f113281y0;
            if (wxRecyclerView != null) {
                wxRecyclerView.setVisibility(0);
            }
            ProgressBar progressBar = u5Var.f113280x0;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            u5Var.Q(false);
            WxRecyclerView wxRecyclerView2 = u5Var.f113281y0;
            if (wxRecyclerView2 == null || (viewTreeObserver = wxRecyclerView2.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(new com.tencent.mm.plugin.finder.live.widget.r5(u5Var));
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f325068e;
    }
}
