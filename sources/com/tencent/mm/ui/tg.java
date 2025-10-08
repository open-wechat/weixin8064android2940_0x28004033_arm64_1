package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class tg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ xg f196687d;

    public tg(xg xgVar) {
        this.f196687d = xgVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/SearchBarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wg wgVar = this.f196687d.f199199h;
        if (wgVar != null) {
            wgVar.onClickBackBtn(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/SearchBarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
