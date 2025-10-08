package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.text.ParseException;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f198875d;

    public i(o oVar) {
        this.f198875d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ParseException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MMDatePicker$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f198875d;
        int year = oVar.f198900n.getYear();
        int month = oVar.f198900n.getMonth();
        int dayOfMonth = oVar.f198900n.getDayOfMonth();
        n nVar = oVar.f198901o;
        if (nVar != null) {
            nVar.onResult(true, year, month, dayOfMonth);
        }
        oVar.b();
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MMDatePicker$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
