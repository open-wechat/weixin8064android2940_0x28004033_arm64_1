package ot2;

import android.view.MotionEvent;
import com.tencent.mm.plugin.gallery.picker.tab.view.MediaTabPickerViewPager;
import tw4.w5;

/* loaded from: classes3.dex */
public final class a extends w5 {

    /* renamed from: d */
    public final /* synthetic */ MediaTabPickerViewPager f322327d;

    public a(MediaTabPickerViewPager mediaTabPickerViewPager) {
        this.f322327d = mediaTabPickerViewPager;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        MediaTabPickerViewPager mediaTabPickerViewPager = this.f322327d;
        return mediaTabPickerViewPager.f130074d && !mediaTabPickerViewPager.isCanSlide();
    }
}
