package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188989d;

    public h4(ImageGalleryUI imageGalleryUI) {
        this.f188989d = imageGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImageGalleryUI imageGalleryUI = this.f188989d;
        imageGalleryUI.onBackPressed();
        imageGalleryUI.overridePendingTransition(0, 0);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
