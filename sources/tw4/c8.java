package tw4;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.OverScroller;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class c8 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ MMViewPager f367595d;

    public c8(MMViewPager mMViewPager, v7 v7Var) {
        this.f367595d = mMViewPager;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        MMViewPager mMViewPager = this.f367595d;
        if (mMViewPager.f186011d == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            return false;
        }
        y7 y7Var = mMViewPager.I;
        if (y7Var != null && y7Var.a(motionEvent)) {
            ie0.a.i(true, this, "com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (mMViewPager.f186011d.getScale() <= mMViewPager.f186011d.getScaleRate()) {
            float fB = mMViewPager.f186011d.b(s.b(motionEvent, 0), s.c(motionEvent, 0));
            d8 d8Var = mMViewPager.f186010J;
            if (d8Var != null) {
                d8Var.onScaleFinish(fB);
            }
            SubsamplingScaleImageView.ScaleChangeReportListener scaleChangeReportListener = mMViewPager.K;
            if (scaleChangeReportListener != null) {
                scaleChangeReportListener.onDoubleClickScale(fB);
            }
        } else {
            mMViewPager.f186011d.d(s.b(motionEvent, 0), s.c(motionEvent, 0));
            SubsamplingScaleImageView.ScaleChangeReportListener scaleChangeReportListener2 = mMViewPager.K;
            if (scaleChangeReportListener2 != null) {
                scaleChangeReportListener2.onDoubleClickScale(1.0f);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        OverScroller overScroller = this.f367595d.f186039z;
        if (overScroller != null) {
            overScroller.forceFinished(true);
        }
        return super.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        MMViewPager mMViewPager = this.f367595d;
        f0 selectedImageView = mMViewPager.getSelectedImageView();
        if (selectedImageView != null) {
            if (selectedImageView instanceof MultiTouchImageView) {
                selectedImageView = (MultiTouchImageView) selectedImageView;
            } else if (selectedImageView instanceof WxImageView) {
                selectedImageView = (WxImageView) selectedImageView;
            }
            float scale = selectedImageView.getScale() * selectedImageView.getImageWidth();
            float scale2 = selectedImageView.getScale() * selectedImageView.getImageHeight();
            if (selectedImageView.g() || selectedImageView.j() || ((int) scale) > mMViewPager.f186015h || ((int) scale2) > mMViewPager.f186016i) {
                float[] fArr = new float[9];
                selectedImageView.getImageMatrix().getValues(fArr);
                float f18 = fArr[2];
                float f19 = f18 + scale;
                float f26 = fArr[5];
                float f27 = f26 + scale2;
                mMViewPager.q(motionEvent, motionEvent2);
                float f28 = (((float) Math.round(f18)) >= mMViewPager.C.left || ((float) Math.round(f19)) <= mMViewPager.C.right) ? 0.0f : f16;
                float f29 = (((float) Math.round(f26)) >= mMViewPager.C.top || ((float) Math.round(f27)) <= mMViewPager.C.bottom) ? 0.0f : f17;
                RectF rectF = mMViewPager.C;
                float f36 = rectF.right;
                float f37 = rectF.bottom;
                OverScroller overScroller = mMViewPager.f186039z;
                overScroller.fling(overScroller.getCurrX(), mMViewPager.f186039z.getCurrY(), (int) f28, (int) f29, (int) (f36 - scale), (int) (f36 + scale), (int) (f37 - scale2), (int) (f37 + scale2), 0, 0);
                if ((!mMViewPager.q(motionEvent, motionEvent2) || f18 < 0.0f) && (mMViewPager.q(motionEvent, motionEvent2) || f19 > mMViewPager.f186015h)) {
                    return false;
                }
            }
        }
        if (mMViewPager.f186019n) {
            return false;
        }
        mMViewPager.getClass();
        if (motionEvent == null || motionEvent2 == null) {
            return false;
        }
        float x16 = motionEvent.getX() - motionEvent2.getX();
        float y16 = motionEvent.getY() - motionEvent2.getY();
        boolean zQ = mMViewPager.q(motionEvent, motionEvent2);
        float fAbs = Math.abs(x16);
        float fAbs2 = Math.abs(y16);
        if (Math.abs(f16) <= 500.0f || fAbs < 60.0f || fAbs < fAbs2) {
            return false;
        }
        if (zQ) {
            mMViewPager.onKeyDown(21, null);
        } else {
            mMViewPager.onKeyDown(22, null);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        MMViewPager mMViewPager = this.f367595d;
        mMViewPager.f186036x0 = true;
        b8 b8Var = mMViewPager.H;
        if (b8Var != null) {
            b8Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        e8 e8Var = this.f367595d.G;
        if (e8Var == null) {
            return true;
        }
        e8Var.a();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/ui/base/MMViewPager$MySimpleGesture", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
