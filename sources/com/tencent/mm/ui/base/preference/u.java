package com.tencent.mm.ui.base.preference;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ InputPreference f186263d;

    public u(InputPreference inputPreference) {
        this.f186263d = inputPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/preference/InputPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f186263d.getClass();
        ie0.a.h(this, "com/tencent/mm/ui/base/preference/InputPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
