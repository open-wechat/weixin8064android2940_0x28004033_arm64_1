package com.tencent.mm.ui.base.preference;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubPreference f186262d;

    public s0(SubPreference subPreference) {
        this.f186262d = subPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/preference/SubPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SubPreference subPreference = this.f186262d;
        subPreference.f186182f.a(subPreference);
        ie0.a.h(this, "com/tencent/mm/ui/base/preference/SubPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
