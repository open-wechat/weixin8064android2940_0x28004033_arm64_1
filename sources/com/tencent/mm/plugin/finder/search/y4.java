package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y4 extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderTopicSearchUI f118546a;

    public y4(FinderTopicSearchUI finderTopicSearchUI) {
        this.f118546a = finderTopicSearchUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        TextView textView;
        TextView textView2;
        int i17 = FinderContactSearchIncludeFollowUI.F;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactSearchIncludeFollowUI", "onLoadMoreBegin", null);
        FinderTopicSearchUI finderTopicSearchUI = this.f118546a;
        String str = finderTopicSearchUI.f118153f;
        if (finderTopicSearchUI.f118155h != 1) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderTopicSearchUI.f118164t;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x = refreshLoadMoreLayout.getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.el3);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderTopicSearchUI.f118164t;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x2 = refreshLoadMoreLayout2.getF200111x();
            TextView textView3 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = finderTopicSearchUI.f118164t;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x3 = refreshLoadMoreLayout3.getF200111x();
            View viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        zo.p0 p0Var = new zo.p0(str, finderTopicSearchUI.f118154g, finderTopicSearchUI.f118158n, finderTopicSearchUI.f118156i, finderTopicSearchUI.f118159o, null, null, null, null, null, false, 0, 4064, null);
        finderTopicSearchUI.f118168x = p0Var;
        ah0.v.S(p0Var.j(), new x4(finderTopicSearchUI)).m(finderTopicSearchUI);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = finderTopicSearchUI.f118164t;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x4 = refreshLoadMoreLayout4.getF200111x();
        if (f200111x4 != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el1);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = finderTopicSearchUI.f118164t;
        if (refreshLoadMoreLayout5 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x5 = refreshLoadMoreLayout5.getF200111x();
        TextView textView4 = f200111x5 != null ? (TextView) f200111x5.findViewById(R.id.ili) : null;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout6 = finderTopicSearchUI.f118164t;
        if (refreshLoadMoreLayout6 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x6 = refreshLoadMoreLayout6.getF200111x();
        View viewFindViewById2 = f200111x6 != null ? f200111x6.findViewById(R.id.ilg) : null;
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
