package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class i4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189020d;

    public i4(ImageGalleryUI imageGalleryUI) {
        this.f189020d = imageGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImageGalleryUI.R6(this.f189020d);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
