package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class ug implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ xg f197711d;

    public ug(xg xgVar) {
        this.f197711d = xgVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/SearchBarView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xg xgVar = this.f197711d;
        xgVar.f199196e.setText("");
        xgVar.f199196e.setHint(xgVar.f199198g);
        xgVar.f199197f.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/ui/SearchBarView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
