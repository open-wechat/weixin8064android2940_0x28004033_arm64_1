package com.tencent.mm.plugin.mv.ui.view;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c4 implements View.OnTouchListener {

    /* renamed from: d */
    public int f142984d = -1;

    /* renamed from: e */
    public int f142985e = -1;

    /* renamed from: f */
    public int f142986f;

    /* renamed from: g */
    public int f142987g;

    /* renamed from: h */
    public float f142988h;

    /* renamed from: i */
    public float f142989i;

    /* renamed from: m */
    public final /* synthetic */ SliderSeekBar f142990m;

    public c4(SliderSeekBar sliderSeekBar) {
        this.f142990m = sliderSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        SliderSeekBar sliderSeekBar = this.f142990m;
        if (!sliderSeekBar.f142923d) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (!sliderSeekBar.e(true) && !sliderSeekBar.e(false)) {
                        ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return false;
                    }
                    if (sliderSeekBar.f142924e) {
                        ie0.a.i(true, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return true;
                    }
                    this.f142987g = 0;
                    boolean z16 = false;
                    while (this.f142987g < motionEvent.getPointerCount()) {
                        int pointerId = motionEvent.getPointerId(this.f142987g);
                        this.f142986f = pointerId;
                        int i16 = this.f142984d;
                        if (pointerId == i16 || pointerId == this.f142985e) {
                            boolean zF = sliderSeekBar.f(pointerId == i16, motionEvent.getX(this.f142987g));
                            if (sliderSeekBar.f142928i && zF && !sliderSeekBar.f142927h) {
                                sliderSeekBar.performHapticFeedback(0, 2);
                            }
                            sliderSeekBar.f142927h = zF;
                            sliderSeekBar.getClass();
                            z16 = true;
                        }
                        this.f142987g++;
                    }
                    ie0.a.i(z16, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return z16;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                            return false;
                        }
                    }
                }
            }
            int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f142986f = pointerId2;
            if (pointerId2 != this.f142984d && pointerId2 != this.f142985e) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            sliderSeekBar.getClass();
            SliderSeekBar.a(sliderSeekBar, this.f142986f == this.f142984d, false);
            if (this.f142986f == this.f142984d) {
                this.f142984d = -1;
            } else {
                this.f142985e = -1;
            }
            sliderSeekBar.f142927h = false;
            ie0.a.i(true, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        int actionIndex = motionEvent.getActionIndex();
        this.f142987g = actionIndex;
        this.f142986f = motionEvent.getPointerId(actionIndex);
        this.f142988h = motionEvent.getX(this.f142987g);
        float y16 = motionEvent.getY(this.f142987g);
        this.f142989i = y16;
        if (SliderSeekBar.b(sliderSeekBar, sliderSeekBar.f142929m, this.f142988h, y16)) {
            if (sliderSeekBar.e(true)) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            sliderSeekBar.getClass();
            this.f142984d = this.f142986f;
            int i17 = sliderSeekBar.f142929m.getBounds().left;
            sliderSeekBar.getClass();
            SliderSeekBar.a(sliderSeekBar, true, true);
            ie0.a.i(true, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (!SliderSeekBar.b(sliderSeekBar, sliderSeekBar.f142930n, this.f142988h, this.f142989i)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (sliderSeekBar.e(false)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        sliderSeekBar.getClass();
        this.f142985e = this.f142986f;
        int i18 = sliderSeekBar.f142930n.getBounds().right;
        sliderSeekBar.getClass();
        SliderSeekBar.a(sliderSeekBar, false, true);
        ie0.a.i(true, this, "com/tencent/mm/plugin/mv/ui/view/SliderSeekBar$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
