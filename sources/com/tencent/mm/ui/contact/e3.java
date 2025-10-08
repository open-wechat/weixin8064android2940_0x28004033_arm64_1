package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ui.tools.MMGestureGallery;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactSayHiImagePreviewUI f193753d;

    public e3(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        this.f193753d = contactSayHiImagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$btnFav$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactSayHiImagePreviewUI.f193486t;
        ContactSayHiImagePreviewUI contactSayHiImagePreviewUI = this.f193753d;
        contactSayHiImagePreviewUI.getClass();
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ArrayList arrayList2 = contactSayHiImagePreviewUI.f193490h;
        kotlin.jvm.internal.o.d(arrayList2);
        MMGestureGallery mMGestureGallery = contactSayHiImagePreviewUI.f193487e;
        kotlin.jvm.internal.o.d(mMGestureGallery);
        com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 6, (String) arrayList2.get(mMGestureGallery.getSelectedItemPosition()));
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = contactSayHiImagePreviewUI;
        d4Var.f212569m = 46;
        doFavoriteEvent.e();
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI$btnFav$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
