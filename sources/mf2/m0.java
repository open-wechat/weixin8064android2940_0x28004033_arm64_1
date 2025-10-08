package mf2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberSearchUI f304812d;

    public m0(FinderMemberSearchUI finderMemberSearchUI) {
        this.f304812d = finderMemberSearchUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        FTSSearchView fTSSearchView = this.f304812d.f114498y;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return;
        }
        FinderMemberSearchUI finderMemberSearchUI = this.f304812d;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(string.hashCode());
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        String string2 = sb6.toString();
        FrameLayout frameLayout = finderMemberSearchUI.f114492s;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = finderMemberSearchUI.loadingView;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = finderMemberSearchUI.nothingView;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = finderMemberSearchUI.retryView;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("Finder.FinderMemberSearchUI", "requestInit CgiGetFinderSearchMemberZone " + string + ' ' + string2, null);
        finderMemberSearchUI.f114497x.clear();
        WxRecyclerAdapter wxRecyclerAdapter = finderMemberSearchUI.f114496w;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
        finderMemberSearchUI.C = null;
        finderMemberSearchUI.A = string;
        finderMemberSearchUI.B = string2;
        finderMemberSearchUI.W6().E(false);
        kotlinx.coroutines.l.d(finderMemberSearchUI.getLifecycleAsyncScope(), null, null, new i0(finderMemberSearchUI, string, string2, null), 3, null);
    }
}
