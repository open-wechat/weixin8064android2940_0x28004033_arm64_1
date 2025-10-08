package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class o7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchViewNotRealTimeHelper f197318d;

    public o7(SearchViewNotRealTimeHelper searchViewNotRealTimeHelper) {
        this.f197318d = searchViewNotRealTimeHelper;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SearchViewNotRealTimeHelper searchViewNotRealTimeHelper = this.f197318d;
        q7 q7Var = searchViewNotRealTimeHelper.f196904h;
        if (q7Var != null) {
            q7Var.getClass();
        }
        n nVar = searchViewNotRealTimeHelper.f196905i;
        if (nVar != null) {
            ((b7) nVar).a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
