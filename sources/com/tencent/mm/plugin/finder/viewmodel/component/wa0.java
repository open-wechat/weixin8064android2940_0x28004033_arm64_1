package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class wa0 implements com.tencent.mm.plugin.finder.search.p5 {

    /* renamed from: a */
    public final /* synthetic */ ib0 f128179a;

    public wa0(ib0 ib0Var) {
        this.f128179a = ib0Var;
    }

    public void a(int i16) {
        if (i16 == 0) {
            ib0 ib0Var = this.f128179a;
            View viewB3 = ib0Var.B3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC3 = ib0Var.C3();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewC3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewC3, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$initSuggestion$2", "onVisibleChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
