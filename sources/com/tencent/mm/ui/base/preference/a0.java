package com.tencent.mm.ui.base.preference;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPreference f186201d;

    public a0(MMPreference mMPreference) {
        this.f186201d = mMPreference;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/preference/MMPreference$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Preference preference = (Preference) adapterView.getAdapter().getItem(i16);
        if (preference == null) {
            ie0.a.h(this, "com/tencent/mm/ui/base/preference/MMPreference$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (preference.D() && preference.f186193t) {
            if (preference instanceof CheckBoxPreference) {
                ie0.a.h(this, "com/tencent/mm/ui/base/preference/MMPreference$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            if (preference instanceof DialogPreference) {
                DialogPreference dialogPreference = (DialogPreference) preference;
                dialogPreference.T();
                dialogPreference.M = new y(this, dialogPreference, preference);
            }
            if (preference instanceof EditPreference) {
                EditPreference editPreference = (EditPreference) preference;
                editPreference.T();
                editPreference.L = new z(this, editPreference, preference);
            }
            MMPreference mMPreference = this.f186201d;
            mMPreference.dispatchClick(mMPreference.adapter, preference);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/preference/MMPreference$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
