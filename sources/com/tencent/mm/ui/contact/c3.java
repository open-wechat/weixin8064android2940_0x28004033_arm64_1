package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.ui.tools.MMGestureGallery;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactSayHiImagePreviewUI f193701d;

    public c3(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        this.f193701d = contactSayHiImagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$btnDownloadAndSave$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        ContactSayHiImagePreviewUI contactSayHiImagePreviewUI = this.f193701d;
        ArrayList arrayList2 = contactSayHiImagePreviewUI.f193490h;
        kotlin.jvm.internal.o.d(arrayList2);
        MMGestureGallery mMGestureGallery = contactSayHiImagePreviewUI.f193487e;
        kotlin.jvm.internal.o.d(mMGestureGallery);
        String str = (String) arrayList2.get(mMGestureGallery.getSelectedItemPosition());
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.a(str, contactSayHiImagePreviewUI);
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$btnDownloadAndSave$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
