package com.tencent.mm.ui.base.preference;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KeyValuePreference f186265d;

    public w(KeyValuePreference keyValuePreference) {
        this.f186265d = keyValuePreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/preference/KeyValuePreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KeyValuePreference keyValuePreference = this.f186265d;
        keyValuePreference.f186182f.a(keyValuePreference);
        ie0.a.h(this, "com/tencent/mm/ui/base/preference/KeyValuePreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
