package s65;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import com.tencent.mm.view.PhotoView;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class z2 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ PhotoView f352732d;

    public z2(PhotoView photoView) {
        this.f352732d = photoView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        float f16;
        float f17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        PhotoView photoView = this.f352732d;
        photoView.S.b();
        RectF rectF = photoView.L;
        float fWidth = rectF.left + (rectF.width() / 2.0f);
        RectF rectF2 = photoView.L;
        float fHeight = rectF2.top + (rectF2.height() / 2.0f);
        photoView.Q.set(fWidth, fHeight);
        photoView.R.set(fWidth, fHeight);
        photoView.F = 0;
        photoView.G = 0;
        if (photoView.f200083z) {
            f16 = photoView.E;
            f17 = 1.0f;
        } else {
            float f18 = photoView.E;
            float f19 = photoView.f200062g;
            photoView.Q.set(motionEvent.getX(), motionEvent.getY());
            f16 = f18;
            f17 = f19;
        }
        photoView.f200072q.reset();
        Matrix matrix = photoView.f200072q;
        RectF rectF3 = photoView.K;
        matrix.postTranslate(-rectF3.left, -rectF3.top);
        Matrix matrix2 = photoView.f200072q;
        PointF pointF = photoView.R;
        matrix2.postTranslate(pointF.x, pointF.y);
        photoView.f200072q.postTranslate(-photoView.H, -photoView.I);
        Matrix matrix3 = photoView.f200072q;
        float f26 = photoView.D;
        PointF pointF2 = photoView.R;
        matrix3.postRotate(f26, pointF2.x, pointF2.y);
        Matrix matrix4 = photoView.f200072q;
        PointF pointF3 = photoView.Q;
        matrix4.postScale(f17, f17, pointF3.x, pointF3.y);
        photoView.f200072q.postTranslate(photoView.F, photoView.G);
        photoView.f200072q.mapRect(photoView.M, photoView.K);
        photoView.t(photoView.M);
        photoView.f200083z = !photoView.f200083z;
        h3 h3Var = photoView.S;
        h3Var.f352483g.startScroll((int) (f16 * 10000.0f), 0, (int) ((f17 - f16) * 10000.0f), 0, h3Var.f352493t.f200061f);
        h3Var.f352480d = true;
        h3Var.f352493t.post(h3Var);
        ie0.a.i(false, this, "com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        PhotoView photoView = this.f352732d;
        photoView.f200078w = false;
        photoView.f200075t = false;
        photoView.A = false;
        photoView.removeCallbacks(photoView.f200082y0);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        int i16;
        int i17;
        int i18;
        int i19;
        PhotoView photoView = this.f352732d;
        if (photoView.f200075t) {
            return false;
        }
        if (!photoView.B && !photoView.C) {
            return false;
        }
        h3 h3Var = photoView.S;
        if (h3Var.f352480d) {
            return false;
        }
        float f18 = (((float) Math.round(photoView.L.left)) >= photoView.f200060J.left || ((float) Math.round(photoView.L.right)) <= photoView.f200060J.right) ? 0.0f : f16;
        float f19 = (((float) Math.round(photoView.L.top)) >= photoView.f200060J.top || ((float) Math.round(photoView.L.bottom)) <= photoView.f200060J.bottom) ? 0.0f : f17;
        if (photoView.A || photoView.D % 90.0f != 0.0f) {
            float f26 = photoView.D;
            float f27 = ((int) (f26 / 90.0f)) * 90;
            float f28 = f26 % 90.0f;
            if (f28 > 45.0f) {
                f27 += 90.0f;
            } else if (f28 < -45.0f) {
                f27 -= 90.0f;
            }
            int i26 = (int) f26;
            h3Var.f352485i.startScroll(i26, 0, ((int) f27) - i26, 0, h3Var.f352493t.f200061f);
            photoView.D = f27;
        }
        photoView.t(photoView.L);
        h3Var.getClass();
        h3Var.f352487n = f18 < 0.0f ? Integer.MAX_VALUE : 0;
        PhotoView photoView2 = h3Var.f352493t;
        int iAbs = (int) (f18 > 0.0f ? Math.abs(photoView2.L.left) : photoView2.L.right - photoView2.f200060J.right);
        if (f18 < 0.0f) {
            iAbs = Integer.MAX_VALUE - iAbs;
        }
        int i27 = f18 < 0.0f ? iAbs : 0;
        int i28 = f18 < 0.0f ? Integer.MAX_VALUE : iAbs;
        if (f18 < 0.0f) {
            iAbs = Integer.MAX_VALUE - i27;
        }
        h3Var.f352488o = f19 < 0.0f ? Integer.MAX_VALUE : 0;
        int iAbs2 = (int) (f19 > 0.0f ? Math.abs(photoView2.L.top) : photoView2.L.bottom - photoView2.f200060J.bottom);
        if (f19 < 0.0f) {
            iAbs2 = Integer.MAX_VALUE - iAbs2;
        }
        int i29 = f19 < 0.0f ? iAbs2 : 0;
        int i36 = f19 < 0.0f ? Integer.MAX_VALUE : iAbs2;
        if (f19 < 0.0f) {
            iAbs2 = Integer.MAX_VALUE - i29;
        }
        if (f18 == 0.0f) {
            i16 = 0;
            i17 = 0;
        } else {
            i16 = i27;
            i17 = i28;
        }
        if (f19 == 0.0f) {
            i18 = 0;
            i19 = 0;
        } else {
            i18 = i29;
            i19 = i36;
        }
        OverScroller overScroller = h3Var.f352482f;
        int i37 = h3Var.f352487n;
        int i38 = h3Var.f352488o;
        int i39 = (int) f18;
        int i46 = (int) f19;
        int iAbs3 = Math.abs(iAbs);
        int i47 = photoView2.f200063h;
        int i48 = iAbs3 < i47 * 2 ? 0 : i47;
        int iAbs4 = Math.abs(iAbs2);
        int i49 = photoView2.f200063h;
        overScroller.fling(i37, i38, i39, i46, i16, i17, i18, i19, i48, iAbs4 < i49 * 2 ? 0 : i49);
        h3Var.f352480d = true;
        h3Var.f352493t.post(h3Var);
        return super.onFling(motionEvent, motionEvent2, f16, f17);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        PhotoView photoView = this.f352732d;
        View.OnLongClickListener onLongClickListener = photoView.f200070p0;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(photoView);
        }
        ie0.a.h(this, "com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        PhotoView photoView = this.f352732d;
        h3 h3Var = photoView.S;
        if (h3Var.f352480d) {
            h3Var.b();
        }
        if (photoView.r(f16)) {
            if (f16 < 0.0f) {
                float f18 = photoView.L.left;
                if (f18 - f16 > photoView.f200060J.left) {
                    f16 = f18;
                }
            }
            if (f16 > 0.0f) {
                float f19 = photoView.L.right;
                float f26 = f19 - f16;
                float f27 = photoView.f200060J.right;
                if (f26 < f27) {
                    f16 = f19 - f27;
                }
            }
            photoView.f200068o.postTranslate(-f16, 0.0f);
            photoView.F = (int) (photoView.F - f16);
        } else if (photoView.B || photoView.f200075t || photoView.f200078w) {
            PhotoView.p(photoView);
            if (!photoView.f200075t) {
                if (f16 < 0.0f) {
                    float f28 = photoView.L.left;
                    float f29 = f28 - f16;
                    float f36 = photoView.N.left;
                    if (f29 > f36) {
                        f16 *= Math.abs(Math.abs(f28 - f36) - photoView.f200064i) / photoView.f200064i;
                    }
                }
                if (f16 > 0.0f) {
                    float f37 = photoView.L.right;
                    float f38 = f37 - f16;
                    float f39 = photoView.N.right;
                    if (f38 < f39) {
                        f16 *= Math.abs(Math.abs(f37 - f39) - photoView.f200064i) / photoView.f200064i;
                    }
                }
            }
            photoView.F = (int) (photoView.F - f16);
            photoView.f200068o.postTranslate(-f16, 0.0f);
            photoView.f200078w = true;
        }
        if (photoView.s(f17)) {
            if (f17 < 0.0f) {
                float f46 = photoView.L.top;
                if (f46 - f17 > photoView.f200060J.top) {
                    f17 = f46;
                }
            }
            if (f17 > 0.0f) {
                float f47 = photoView.L.bottom;
                float f48 = f47 - f17;
                float f49 = photoView.f200060J.bottom;
                if (f48 < f49) {
                    f17 = f47 - f49;
                }
            }
            photoView.f200068o.postTranslate(0.0f, -f17);
            photoView.G = (int) (photoView.G - f17);
        } else if (photoView.C || photoView.f200078w || photoView.f200075t) {
            PhotoView.p(photoView);
            if (!photoView.f200075t) {
                if (f17 < 0.0f) {
                    float f56 = photoView.L.top;
                    float f57 = f56 - f17;
                    float f58 = photoView.N.top;
                    if (f57 > f58) {
                        f17 *= Math.abs(Math.abs(f56 - f58) - photoView.f200064i) / photoView.f200064i;
                    }
                }
                if (f17 > 0.0f) {
                    float f59 = photoView.L.bottom;
                    float f66 = f59 - f17;
                    float f67 = photoView.N.bottom;
                    if (f66 < f67) {
                        f17 *= Math.abs(Math.abs(f59 - f67) - photoView.f200064i) / photoView.f200064i;
                    }
                }
            }
            photoView.f200068o.postTranslate(0.0f, -f17);
            photoView.G = (int) (photoView.G - f17);
            photoView.f200078w = true;
        }
        photoView.u();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        PhotoView photoView = this.f352732d;
        photoView.postDelayed(photoView.f200082y0, 250L);
        ie0.a.i(false, this, "com/tencent/mm/view/PhotoView$4", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
