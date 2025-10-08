package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class p7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f189248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189249e;

    public p7(ImageGalleryUI imageGalleryUI, String str) {
        this.f189249e = imageGalleryUI;
        this.f189248d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryUI imageGalleryUI = this.f189249e;
        imageGalleryUI.W8(imageGalleryUI.M, 8);
        imageGalleryUI.N.setVisibility(8);
        View view = imageGalleryUI.Q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$90", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$90", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageGalleryUI.H8(imageGalleryUI.A7());
        imageGalleryUI.e9(false);
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(imageGalleryUI);
        b4Var.f198353c = this.f189248d;
        b4Var.c();
        t2.c(imageGalleryUI.Y2, new ImageGalleryUI$$y(), null, Boolean.FALSE);
    }
}
