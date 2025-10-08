package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class r3 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ s3 f118397a;

    public r3(s3 s3Var) {
        this.f118397a = s3Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        View view;
        View view2;
        View view3;
        TextView textView;
        View view4;
        View view5;
        View view6;
        TextView textView2;
        View view7;
        View view8;
        View view9;
        TextView textView3;
        View view10;
        View view11;
        View view12;
        TextView textView4;
        s3 s3Var = this.f118397a;
        oh5.l lVarO = ((FinderMixSearchPresenter) s3Var.f118407e).o(-1);
        boolean zBooleanValue = ((Boolean) lVarO.f319907d).booleanValue();
        if (!((Boolean) lVarO.f319908e).booleanValue()) {
            return false;
        }
        if (zBooleanValue) {
            i75.c loadMoreFooter = s3Var.f118410h.getLoadMoreFooter();
            View view13 = loadMoreFooter != null ? loadMoreFooter.getView() : null;
            if (view13 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view13, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i75.c loadMoreFooter2 = s3Var.f118410h.getLoadMoreFooter();
            if (loadMoreFooter2 != null && (view12 = loadMoreFooter2.getView()) != null && (textView4 = (TextView) view12.findViewById(R.id.ili)) != null) {
                textView4.setText(R.string.el1);
            }
            i75.c loadMoreFooter3 = s3Var.f118410h.getLoadMoreFooter();
            TextView textView5 = (loadMoreFooter3 == null || (view11 = loadMoreFooter3.getView()) == null) ? null : (TextView) view11.findViewById(R.id.ili);
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            i75.c loadMoreFooter4 = s3Var.f118410h.getLoadMoreFooter();
            View viewFindViewById = (loadMoreFooter4 == null || (view10 = loadMoreFooter4.getView()) == null) ? null : view10.findViewById(R.id.ilg);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i75.c loadMoreFooter5 = s3Var.f118411i.getLoadMoreFooter();
            View view14 = loadMoreFooter5 != null ? loadMoreFooter5.getView() : null;
            if (view14 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view14, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i75.c loadMoreFooter6 = s3Var.f118411i.getLoadMoreFooter();
            if (loadMoreFooter6 != null && (view9 = loadMoreFooter6.getView()) != null && (textView3 = (TextView) view9.findViewById(R.id.ili)) != null) {
                textView3.setText(R.string.el1);
            }
            i75.c loadMoreFooter7 = s3Var.f118411i.getLoadMoreFooter();
            TextView textView6 = (loadMoreFooter7 == null || (view8 = loadMoreFooter7.getView()) == null) ? null : (TextView) view8.findViewById(R.id.ili);
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            i75.c loadMoreFooter8 = s3Var.f118411i.getLoadMoreFooter();
            View viewFindViewById2 = (loadMoreFooter8 == null || (view7 = loadMoreFooter8.getView()) == null) ? null : view7.findViewById(R.id.ilg);
            if (viewFindViewById2 == null) {
                return true;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        i75.c loadMoreFooter9 = s3Var.f118410h.getLoadMoreFooter();
        View view15 = loadMoreFooter9 != null ? loadMoreFooter9.getView() : null;
        if (view15 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view15, arrayList5.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i75.c loadMoreFooter10 = s3Var.f118410h.getLoadMoreFooter();
        if (loadMoreFooter10 != null && (view6 = loadMoreFooter10.getView()) != null && (textView2 = (TextView) view6.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el3);
        }
        i75.c loadMoreFooter11 = s3Var.f118410h.getLoadMoreFooter();
        TextView textView7 = (loadMoreFooter11 == null || (view5 = loadMoreFooter11.getView()) == null) ? null : (TextView) view5.findViewById(R.id.ili);
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
        i75.c loadMoreFooter12 = s3Var.f118410h.getLoadMoreFooter();
        View viewFindViewById3 = (loadMoreFooter12 == null || (view4 = loadMoreFooter12.getView()) == null) ? null : view4.findViewById(R.id.ilg);
        if (viewFindViewById3 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i75.c loadMoreFooter13 = s3Var.f118411i.getLoadMoreFooter();
        View view16 = loadMoreFooter13 != null ? loadMoreFooter13.getView() : null;
        if (view16 != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view16, arrayList7.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view16.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view16, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i75.c loadMoreFooter14 = s3Var.f118411i.getLoadMoreFooter();
        if (loadMoreFooter14 != null && (view3 = loadMoreFooter14.getView()) != null && (textView = (TextView) view3.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.el3);
        }
        i75.c loadMoreFooter15 = s3Var.f118411i.getLoadMoreFooter();
        TextView textView8 = (loadMoreFooter15 == null || (view2 = loadMoreFooter15.getView()) == null) ? null : (TextView) view2.findViewById(R.id.ili);
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        i75.c loadMoreFooter16 = s3Var.f118411i.getLoadMoreFooter();
        View viewFindViewById4 = (loadMoreFooter16 == null || (view = loadMoreFooter16.getView()) == null) ? null : view.findViewById(R.id.ilg);
        if (viewFindViewById4 == null) {
            return true;
        }
        ArrayList arrayList8 = new ArrayList();
        ThreadLocal threadLocal8 = je0.c.f279565a;
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(viewFindViewById4, arrayList8.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$refreshAction$1", "onLoadMore", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }
}
