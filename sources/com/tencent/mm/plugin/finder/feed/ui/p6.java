package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class p6 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ y6 f104620a;

    public p6(y6 y6Var) {
        this.f104620a = y6Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        boolean z16;
        View view;
        View view2;
        View view3;
        TextView textView;
        View view4;
        View view5;
        View view6;
        TextView textView2;
        y6 y6Var = this.f104620a;
        j6 j6Var = y6Var.f104913e;
        if (j6Var.f104435m == 1) {
            int i16 = j6Var.f104432g;
            MMFragmentActivity mMFragmentActivity = j6Var.f104429d;
            if (i16 != -1) {
                ma5.g gVarJ = new g32.x1(j6Var.f104437o, j6Var.f104438p, j6Var.f104434i, j6Var.f104432g, j6Var.f104436n).j();
                gVarJ.m(mMFragmentActivity);
                gVarJ.s(new f6(j6Var));
            } else {
                ma5.g gVarJ2 = new g32.f4(j6Var.f104437o, j6Var.f104431f, j6Var.f104438p, j6Var.f104439q, j6Var.f104434i, j6Var.f104436n).j();
                gVarJ2.m(mMFragmentActivity);
                gVarJ2.s(new g6(j6Var));
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            i75.c loadMoreFooter = y6Var.a().getLoadMoreFooter();
            View view7 = loadMoreFooter != null ? loadMoreFooter.getView() : null;
            if (view7 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view7, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i75.c loadMoreFooter2 = y6Var.a().getLoadMoreFooter();
            if (loadMoreFooter2 != null && (view6 = loadMoreFooter2.getView()) != null && (textView2 = (TextView) view6.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el1);
            }
            i75.c loadMoreFooter3 = y6Var.a().getLoadMoreFooter();
            TextView textView3 = (loadMoreFooter3 == null || (view5 = loadMoreFooter3.getView()) == null) ? null : (TextView) view5.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            i75.c loadMoreFooter4 = y6Var.a().getLoadMoreFooter();
            View viewFindViewById = (loadMoreFooter4 == null || (view4 = loadMoreFooter4.getView()) == null) ? null : view4.findViewById(R.id.ilg);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            return true;
        }
        i75.c loadMoreFooter5 = y6Var.a().getLoadMoreFooter();
        View view8 = loadMoreFooter5 != null ? loadMoreFooter5.getView() : null;
        if (view8 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view8, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i75.c loadMoreFooter6 = y6Var.a().getLoadMoreFooter();
        if (loadMoreFooter6 != null && (view3 = loadMoreFooter6.getView()) != null && (textView = (TextView) view3.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.el3);
        }
        i75.c loadMoreFooter7 = y6Var.a().getLoadMoreFooter();
        TextView textView4 = (loadMoreFooter7 == null || (view2 = loadMoreFooter7.getView()) == null) ? null : (TextView) view2.findViewById(R.id.ili);
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        i75.c loadMoreFooter8 = y6Var.a().getLoadMoreFooter();
        View viewFindViewById2 = (loadMoreFooter8 == null || (view = loadMoreFooter8.getView()) == null) ? null : view.findViewById(R.id.ilg);
        if (viewFindViewById2 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback$initRecyclerView$4", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return true;
    }
}
