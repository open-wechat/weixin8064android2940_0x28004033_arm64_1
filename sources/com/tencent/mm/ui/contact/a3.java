package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.ui.tools.MMGestureGallery;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactSayHiImagePreviewUI f193651d;

    public a3(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        this.f193651d = contactSayHiImagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int count;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$btnDelete$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContactSayHiImagePreviewUI contactSayHiImagePreviewUI = this.f193651d;
        MMGestureGallery mMGestureGallery = contactSayHiImagePreviewUI.f193487e;
        if (mMGestureGallery == null || contactSayHiImagePreviewUI.f193494o == null) {
            count = -1;
        } else {
            contactSayHiImagePreviewUI.f193493n = true;
            int selectedItemPosition = mMGestureGallery.getSelectedItemPosition();
            if (selectedItemPosition >= 0) {
                MMGestureGallery mMGestureGallery2 = contactSayHiImagePreviewUI.f193487e;
                kotlin.jvm.internal.o.d(mMGestureGallery2);
                if (selectedItemPosition < mMGestureGallery2.getCount()) {
                    y2 y2Var = contactSayHiImagePreviewUI.f193494o;
                    kotlin.jvm.internal.o.d(y2Var);
                    ArrayList arrayList2 = y2Var.f194305d;
                    if (arrayList2 != null) {
                        arrayList2.remove(selectedItemPosition);
                    }
                    y2 y2Var2 = contactSayHiImagePreviewUI.f193494o;
                    kotlin.jvm.internal.o.d(y2Var2);
                    y2Var2.notifyDataSetChanged();
                }
            }
            y2 y2Var3 = contactSayHiImagePreviewUI.f193494o;
            kotlin.jvm.internal.o.d(y2Var3);
            count = y2Var3.getCount();
        }
        if (count == 0) {
            contactSayHiImagePreviewUI.L6();
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$btnDelete$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
