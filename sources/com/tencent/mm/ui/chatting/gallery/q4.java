package com.tencent.mm.ui.chatting.gallery;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class q4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189268d;

    public q4(ImageGalleryUI imageGalleryUI) {
        this.f189268d = imageGalleryUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$30", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "gallery ACTION_DOWN!", null);
            nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
            ImageGalleryUI imageGalleryUI = this.f189268d;
            PointF pointFC = go3.z2.c(imageGalleryUI.C7(imageGalleryUI.f188641h, imageGalleryUI.f188665o), motionEvent.getRawX(), motionEvent.getRawY());
            if (pointFC != null) {
                i2VarC.i("key_basescanui_touch_normalize_x", Float.valueOf(pointFC.x));
                i2VarC.i("key_basescanui_touch_normalize_y", Float.valueOf(pointFC.y));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "get touchCoordinate is invalid", null);
                i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
                i2VarC.i("key_basescanui_screen_x", Float.valueOf(motionEvent.getRawX()));
                i2VarC.i("key_basescanui_screen_y", Float.valueOf(motionEvent.getRawY()));
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$30", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
