package com.tencent.mm.plugin.mmsight.segment;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class j1 implements View.OnTouchListener {

    /* renamed from: d */
    public int f140238d = -1;

    /* renamed from: e */
    public int f140239e = -1;

    /* renamed from: f */
    public int f140240f;

    /* renamed from: g */
    public int f140241g;

    /* renamed from: h */
    public float f140242h;

    /* renamed from: i */
    public float f140243i;

    /* renamed from: m */
    public final /* synthetic */ SliderSeekBar f140244m;

    public j1(SliderSeekBar sliderSeekBar) {
        this.f140244m = sliderSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        SliderSeekBar sliderSeekBar = this.f140244m;
        if (!sliderSeekBar.f140137e) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (!sliderSeekBar.c(true) && !sliderSeekBar.c(false)) {
                        ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return false;
                    }
                    if (sliderSeekBar.f140138f) {
                        ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return true;
                    }
                    this.f140241g = 0;
                    boolean z16 = false;
                    while (this.f140241g < motionEvent.getPointerCount()) {
                        int pointerId = motionEvent.getPointerId(this.f140241g);
                        this.f140240f = pointerId;
                        int i16 = this.f140238d;
                        if (pointerId == i16 || pointerId == this.f140239e) {
                            boolean zF = sliderSeekBar.f(pointerId == i16, motionEvent.getX(this.f140241g));
                            if (sliderSeekBar.f140142m && zF && !sliderSeekBar.f140141i) {
                                sliderSeekBar.performHapticFeedback(0, 2);
                            }
                            sliderSeekBar.f140141i = zF;
                            k1 k1Var = sliderSeekBar.f140136d;
                            if (k1Var != null) {
                                k1Var.a(this.f140240f == this.f140238d);
                            }
                            z16 = true;
                        }
                        this.f140241g++;
                    }
                    ie0.a.i(z16, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return z16;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                            return false;
                        }
                    }
                }
            }
            int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f140240f = pointerId2;
            int i17 = this.f140238d;
            if (pointerId2 != i17 && pointerId2 != this.f140239e) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            k1 k1Var2 = sliderSeekBar.f140136d;
            if (k1Var2 != null) {
                k1Var2.c(pointerId2 == i17);
            }
            SliderSeekBar.a(sliderSeekBar, this.f140240f == this.f140238d, false);
            if (this.f140240f == this.f140238d) {
                this.f140238d = -1;
            } else {
                this.f140239e = -1;
            }
            sliderSeekBar.f140141i = false;
            ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        int actionIndex = motionEvent.getActionIndex();
        this.f140241g = actionIndex;
        this.f140240f = motionEvent.getPointerId(actionIndex);
        this.f140242h = motionEvent.getX(this.f140241g);
        float y16 = motionEvent.getY(this.f140241g);
        this.f140243i = y16;
        if (SliderSeekBar.b(sliderSeekBar, sliderSeekBar.f140143n, this.f140242h, y16)) {
            if (sliderSeekBar.c(true)) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            k1 k1Var3 = sliderSeekBar.f140136d;
            if (k1Var3 != null) {
                k1Var3.b(true);
            }
            this.f140238d = this.f140240f;
            int i18 = sliderSeekBar.f140143n.getBounds().left;
            sliderSeekBar.getClass();
            SliderSeekBar.a(sliderSeekBar, true, true);
            ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (!SliderSeekBar.b(sliderSeekBar, sliderSeekBar.f140144o, this.f140242h, this.f140243i)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (sliderSeekBar.c(false)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        k1 k1Var4 = sliderSeekBar.f140136d;
        if (k1Var4 != null) {
            k1Var4.b(false);
        }
        this.f140239e = this.f140240f;
        int i19 = sliderSeekBar.f140144o.getBounds().right;
        sliderSeekBar.getClass();
        SliderSeekBar.a(sliderSeekBar, false, true);
        ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
