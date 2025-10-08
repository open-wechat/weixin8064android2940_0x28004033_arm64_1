package com.tencent.mm.ui.chatting.gallery;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class v3 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189422d;

    public v3(ImageGalleryUI imageGalleryUI) {
        this.f189422d = imageGalleryUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189422d;
        if (!imageGalleryUI.e8() || imageGalleryUI.isFinishing() || imageGalleryUI.isDestroyed() || !imageGalleryUI.p8()) {
            ie0.a.i(false, this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (imageGalleryUI.K1 && motionEvent.getAction() == 0 && imageGalleryUI.e8()) {
            motionEvent.offsetLocation(view.getScrollX() - imageGalleryUI.D1.getLeft(), view.getScrollY() - imageGalleryUI.D1.getTop());
            ((RedesignVideoPlayerSeekBarWithAnimation) imageGalleryUI.D1).E(motionEvent);
            ie0.a.i(true, this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (!(imageGalleryUI.K1 && imageGalleryUI.e8()) && motionEvent.getAction() == 2) {
            ie0.a.i(false, this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        motionEvent.offsetLocation(view.getScrollX() - imageGalleryUI.D1.getLeft(), view.getScrollY() - imageGalleryUI.D1.getTop());
        boolean zE = ((RedesignVideoPlayerSeekBarWithAnimation) imageGalleryUI.D1).E(motionEvent);
        if (motionEvent.getAction() == 1) {
            if (!zE) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(imageGalleryUI.J1, "panel_status", Integer.valueOf(imageGalleryUI.f188628d4 ? 2 : 1));
            }
            if (!imageGalleryUI.f188628d4 || zE) {
                imageGalleryUI.e9(false);
            } else {
                imageGalleryUI.Z7();
            }
        } else if (motionEvent.getAction() == 2 && zE) {
            imageGalleryUI.e9(false);
            imageGalleryUI.k9();
        }
        ie0.a.i(zE, this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zE;
    }
}
