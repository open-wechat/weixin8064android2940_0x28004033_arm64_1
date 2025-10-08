package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class p7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchViewNotRealTimeHelper f197339d;

    public p7(SearchViewNotRealTimeHelper searchViewNotRealTimeHelper) {
        this.f197339d = searchViewNotRealTimeHelper;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SearchViewNotRealTimeHelper searchViewNotRealTimeHelper = this.f197339d;
        q7 q7Var = searchViewNotRealTimeHelper.f196904h;
        if (q7Var != null) {
            ((ck1.j2) q7Var).a(searchViewNotRealTimeHelper.getSearchContent());
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
