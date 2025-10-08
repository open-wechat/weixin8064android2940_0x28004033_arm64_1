package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f198877d;

    public j(o oVar) {
        this.f198877d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MMDatePicker$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f198877d;
        n nVar = oVar.f198901o;
        if (nVar != null) {
            nVar.onResult(false, 0, 0, 0);
        }
        oVar.b();
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MMDatePicker$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
