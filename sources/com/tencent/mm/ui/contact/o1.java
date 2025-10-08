package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkImagePreviewUI f194110d;

    public o1(ContactRemarkImagePreviewUI contactRemarkImagePreviewUI) {
        this.f194110d = contactRemarkImagePreviewUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkImagePreviewUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ContactRemarkImagePreviewUI contactRemarkImagePreviewUI = this.f194110d;
        if (contactRemarkImagePreviewUI.isTitleShowing()) {
            contactRemarkImagePreviewUI.hideTitleView();
        } else {
            contactRemarkImagePreviewUI.showTitleView();
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactRemarkImagePreviewUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
