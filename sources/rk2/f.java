package rk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ FinderMixSearchFeedFragment f346758a;

    public f(FinderMixSearchFeedFragment finderMixSearchFeedFragment) {
        this.f346758a = finderMixSearchFeedFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        oh5.l lVar;
        View view;
        View view2;
        View view3;
        TextView textView;
        View view4;
        View view5;
        View view6;
        TextView textView2;
        FinderMixSearchFeedFragment finderMixSearchFeedFragment = this.f346758a;
        FinderMixSearchPresenter finderMixSearchPresenter = finderMixSearchFeedFragment.f118486u;
        if (finderMixSearchPresenter != null) {
            lVar = finderMixSearchPresenter.o(finderMixSearchFeedFragment.f121580p);
        } else {
            Boolean bool = Boolean.FALSE;
            lVar = new oh5.l(bool, bool);
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        if (!((Boolean) lVar.f319908e).booleanValue()) {
            return false;
        }
        if (zBooleanValue) {
            i75.c loadMoreFooter = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
            View view7 = loadMoreFooter != null ? loadMoreFooter.getView() : null;
            if (view7 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view7, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i75.c loadMoreFooter2 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
            if (loadMoreFooter2 != null && (view6 = loadMoreFooter2.getView()) != null && (textView2 = (TextView) view6.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el1);
            }
            i75.c loadMoreFooter3 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
            TextView textView3 = (loadMoreFooter3 == null || (view5 = loadMoreFooter3.getView()) == null) ? null : (TextView) view5.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            i75.c loadMoreFooter4 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
            View viewFindViewById = (loadMoreFooter4 == null || (view4 = loadMoreFooter4.getView()) == null) ? null : view4.findViewById(R.id.ilg);
            if (viewFindViewById == null) {
                return true;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        i75.c loadMoreFooter5 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
        View view8 = loadMoreFooter5 != null ? loadMoreFooter5.getView() : null;
        if (view8 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view8, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i75.c loadMoreFooter6 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
        if (loadMoreFooter6 != null && (view3 = loadMoreFooter6.getView()) != null && (textView = (TextView) view3.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.el3);
        }
        i75.c loadMoreFooter7 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
        TextView textView4 = (loadMoreFooter7 == null || (view2 = loadMoreFooter7.getView()) == null) ? null : (TextView) view2.findViewById(R.id.ili);
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        i75.c loadMoreFooter8 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
        View viewFindViewById2 = (loadMoreFooter8 == null || (view = loadMoreFooter8.getView()) == null) ? null : view.findViewById(R.id.ilg);
        if (viewFindViewById2 == null) {
            return true;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment$initViews$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }
}
