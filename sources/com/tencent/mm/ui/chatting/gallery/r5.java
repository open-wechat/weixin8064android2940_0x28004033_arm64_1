package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class r5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189300d;

    public r5(ImageGalleryUI imageGalleryUI) {
        this.f189300d = imageGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$53", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ImageGalleryUI.f188615m4;
        this.f189300d.g7(5);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$53", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
