package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageGalleryGridUI f189349d;

    public t1(ImageGalleryGridUI imageGalleryGridUI) {
        this.f189349d = imageGalleryGridUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryGridUI imageGalleryGridUI = this.f189349d;
        View view = imageGalleryGridUI.f188611x;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageGalleryGridUI.f188611x = null;
        }
    }
}
