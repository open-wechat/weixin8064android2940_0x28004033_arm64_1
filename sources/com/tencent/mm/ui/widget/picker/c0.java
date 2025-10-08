package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes12.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f198858d;

    public c0(g0 g0Var) {
        this.f198858d = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ParseException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MMTimePicker$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f198858d;
        CustomTimePickerNew customTimePickerNew = g0Var.f198871n;
        if (customTimePickerNew == null) {
            str = null;
        } else {
            customTimePickerNew.f198815e.f();
            str = String.format(Locale.US, "%02d:%02d", Integer.valueOf(customTimePickerNew.f198823p), Integer.valueOf(customTimePickerNew.f198824q));
        }
        g0.a(g0Var, true, str);
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MMTimePicker$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
