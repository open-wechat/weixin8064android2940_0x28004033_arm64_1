package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactSayHiImagePreviewUI f193823d;

    public h3(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        this.f193823d = contactSayHiImagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactSayHiImagePreviewUI.f193486t;
        this.f193823d.L6();
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
