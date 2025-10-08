package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class db extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderPostAtUI f121385a;

    public db(FinderPostAtUI finderPostAtUI) {
        this.f121385a = finderPostAtUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        int i17 = FinderPostAtUI.A;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostAtUI", "onLoadMoreBegin", null);
        FinderPostAtUI finderPostAtUI = this.f121385a;
        if (finderPostAtUI.f120997z == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        if (!finderPostAtUI.f120992u) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderPostAtUI.f120996y;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x = refreshLoadMoreLayout.getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.el3);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderPostAtUI.f120996y;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x2 = refreshLoadMoreLayout2.getF200111x();
            TextView textView3 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = finderPostAtUI.f120996y;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x3 = refreshLoadMoreLayout3.getF200111x();
            viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPostAtUI$initContentView$3", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderPostAtUI$initContentView$3", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        rg0.j1.d().g(new g32.i5(finderPostAtUI.f120991t));
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = finderPostAtUI.f120996y;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x4 = refreshLoadMoreLayout4.getF200111x();
        if (f200111x4 != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el1);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = finderPostAtUI.f120996y;
        if (refreshLoadMoreLayout5 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x5 = refreshLoadMoreLayout5.getF200111x();
        TextView textView4 = f200111x5 != null ? (TextView) f200111x5.findViewById(R.id.ili) : null;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout6 = finderPostAtUI.f120996y;
        if (refreshLoadMoreLayout6 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x6 = refreshLoadMoreLayout6.getF200111x();
        viewFindViewById = f200111x6 != null ? f200111x6.findViewById(R.id.ilg) : null;
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        View view2 = viewFindViewById;
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPostAtUI$initContentView$3", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/FinderPostAtUI$initContentView$3", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
