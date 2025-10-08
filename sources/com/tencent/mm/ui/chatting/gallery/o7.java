package com.tencent.mm.ui.chatting.gallery;

import android.view.Display;
import android.view.View;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class o7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189220d;

    public o7(ImageGalleryUI imageGalleryUI) {
        this.f189220d = imageGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189220d;
        Animation animationT7 = imageGalleryUI.t7(1000);
        animationT7.setAnimationListener(new n7(this));
        if (w9.I()) {
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        } else {
            Display display = imageGalleryUI.getContentView().getDisplay();
            if (display != null && display.getRotation() != 0 && display.getRotation() != 2) {
                ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
            }
        }
        imageGalleryUI.W8(imageGalleryUI.M, 8);
        imageGalleryUI.N.setVisibility(8);
        View view = imageGalleryUI.Q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$89", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$89", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = imageGalleryUI.S;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$89", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$89", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageGalleryUI.S.startAnimation(animationT7);
        imageGalleryUI.H8(imageGalleryUI.A7());
        imageGalleryUI.e9(false);
        n0 n0Var = imageGalleryUI.f188641h;
        com.tencent.mm.storage.i8 i8VarY = n0Var == null ? null : n0Var.y(imageGalleryUI.M3);
        if (i8VarY != null && imageGalleryUI.e8()) {
            u40.s sVar = (u40.s) ((v40.v) bv4.n0.c(v40.v.class));
            sVar.getClass();
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("chat_msg_witch_to_original", sVar.ma(i8VarY), 32337);
        }
        t2.c(imageGalleryUI.Y2, new ImageGalleryUI$$y(), 100, Boolean.TRUE);
    }
}
