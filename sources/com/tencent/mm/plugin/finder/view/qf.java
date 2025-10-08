package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class qf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostOriginView f124838d;

    public qf(FinderPostOriginView finderPostOriginView) {
        this.f124838d = finderPostOriginView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPostOriginView$initEntrance$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPostOriginView finderPostOriginView = this.f124838d;
        MMSwitchBtn view2 = finderPostOriginView.f123560e;
        Map originStatementMap = finderPostOriginView.getOriginStatementMap();
        com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
        kotlin.jvm.internal.o.g(view2, "view");
        j42.o0.b(view2, "original_statement", "view_clk", 0, originStatementMap, null, 20, null);
        finderPostOriginView.h(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPostOriginView$initEntrance$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
