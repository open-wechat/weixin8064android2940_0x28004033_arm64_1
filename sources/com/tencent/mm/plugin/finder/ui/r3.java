package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f122037d;

    public r3(EditText editText) {
        this.f122037d = editText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initEdt$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f122037d.getText().clear();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initEdt$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
