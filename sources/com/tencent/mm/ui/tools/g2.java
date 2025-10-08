package com.tencent.mm.ui.tools;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ CropImageView f197133d;

    public g2(CropImageView cropImageView) {
        this.f197133d = cropImageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        CropImageView cropImageView = this.f197133d;
        if (!cropImageView.B) {
            ie0.a.i(false, this, "com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (cropImageView.f196790e == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int action = motionEvent.getAction() & 255;
        CropImageView cropImageView2 = this.f197133d;
        if (!cropImageView2.f196800r && action != 0) {
            ie0.a.i(false, this, "com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (action == 0) {
            cropImageView2.f196792g = motionEvent.getRawX();
            this.f197133d.f196793h = motionEvent.getRawY();
            CropImageView cropImageView3 = this.f197133d;
            float f16 = cropImageView3.f196792g;
            float f17 = cropImageView3.f196793h;
            cropImageView3.f196794i = f16;
            cropImageView3.f196795m = f17;
            Matrix imageMatrix = cropImageView3.getImageMatrix();
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.f197133d.f196790e.getWidth(), this.f197133d.f196790e.getHeight());
            imageMatrix.mapRect(rectF);
            CropImageView cropImageView4 = this.f197133d;
            cropImageView4.f196800r = rectF.contains(cropImageView4.f196792g, cropImageView4.f196793h);
            this.f197133d.f196807y = System.currentTimeMillis();
        } else if (action != 1) {
            if (action == 2) {
                if (cropImageView2.f196799q) {
                    cropImageView2.f196798p = tw4.s.a(motionEvent);
                    CropImageView cropImageView5 = this.f197133d;
                    float f18 = cropImageView5.f196798p;
                    float f19 = f18 - cropImageView5.f196797o;
                    if (f18 > 5.0f && Math.abs(f19) > 5.0f) {
                        tw4.s.d(this.f197133d.f196796n, motionEvent);
                        CropImageView cropImageView6 = this.f197133d;
                        PointF pointF = cropImageView6.f196796n;
                        float f26 = pointF.x;
                        float f27 = pointF.y;
                        if (f19 > 0.0f) {
                            cropImageView6.a();
                        } else {
                            cropImageView6.b();
                        }
                    }
                    CropImageView cropImageView7 = this.f197133d;
                    cropImageView7.f196797o = cropImageView7.f196798p;
                }
                if (!this.f197133d.f196791f) {
                    float rawX = motionEvent.getRawX() - this.f197133d.f196792g;
                    float rawY = motionEvent.getRawY() - this.f197133d.f196793h;
                    if (Math.abs(rawX) > 5.0f || Math.abs(rawY) > 5.0f) {
                        this.f197133d.getImageMatrix().postTranslate(rawX, rawY);
                    }
                    this.f197133d.invalidate();
                }
                CropImageView cropImageView8 = this.f197133d;
                cropImageView8.f196791f = false;
                cropImageView8.f196792g = motionEvent.getRawX();
                this.f197133d.f196793h = motionEvent.getRawY();
            } else if (action == 5) {
                cropImageView2.f196791f = true;
                cropImageView2.f196797o = tw4.s.a(motionEvent);
                CropImageView cropImageView9 = this.f197133d;
                if (cropImageView9.f196797o > 5.0f) {
                    cropImageView9.f196799q = true;
                    tw4.s.d(cropImageView9.f196796n, motionEvent);
                    ie0.a.i(true, this, "com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return true;
                }
            } else if (action == 6) {
                cropImageView2.f196799q = false;
                cropImageView2.f196791f = true;
                ie0.a.i(true, this, "com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return true;
            }
        } else if (cropImageView2.f196803u) {
            cropImageView2.f196803u = false;
            if (cropImageView2.f196802t) {
                cropImageView2.f196802t = false;
                cropImageView2.b();
                this.f197133d.b();
                this.f197133d.b();
                this.f197133d.b();
                this.f197133d.b();
            } else {
                cropImageView2.f196802t = true;
                cropImageView2.a();
                this.f197133d.a();
                this.f197133d.a();
                this.f197133d.a();
                this.f197133d.a();
            }
        } else {
            cropImageView2.f196803u = true;
            de5.c cVar = cropImageView2.f196804v;
            if (cVar != null) {
                cVar.cancel(true);
            }
            this.f197133d.f196804v = ((rd5.t0) rd5.t0.f344539d).j(new f2(this, motionEvent), 200L);
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/tools/CropImageView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
