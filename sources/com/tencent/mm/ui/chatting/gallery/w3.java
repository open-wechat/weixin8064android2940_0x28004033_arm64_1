package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189480d;

    public w3(ImageGalleryUI imageGalleryUI) {
        this.f189480d = imageGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImageGalleryUI imageGalleryUI = this.f189480d;
        if (!imageGalleryUI.isFinishing() && !imageGalleryUI.isDestroyed() && !imageGalleryUI.N1) {
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
