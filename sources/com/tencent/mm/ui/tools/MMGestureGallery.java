package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Gallery;
import android.widget.OverScroller;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class MMGestureGallery extends Gallery {
    public float A;
    public int B;
    public long C;
    public long D;
    public float E;
    public float F;
    public final OverScroller G;
    public int H;
    public int I;

    /* renamed from: J */
    public final RectF f196832J;
    public h4 K;
    public final com.tencent.mm.sdk.platformtools.q3 L;
    public m4 M;
    public j4 N;
    public boolean P;
    public float Q;
    public float R;
    public boolean S;
    public boolean T;
    public boolean U;
    public VelocityTracker V;
    public i4 W;

    /* renamed from: d */
    public final GestureDetector f196833d;

    /* renamed from: e */
    public MultiTouchImageView f196834e;

    /* renamed from: f */
    public int f196835f;

    /* renamed from: g */
    public int f196836g;

    /* renamed from: h */
    public final d5 f196837h;

    /* renamed from: i */
    public final d5 f196838i;

    /* renamed from: m */
    public final d5 f196839m;

    /* renamed from: n */
    public boolean f196840n;

    /* renamed from: o */
    public boolean f196841o;

    /* renamed from: p */
    public boolean f196842p;

    /* renamed from: p0 */
    public boolean f196843p0;

    /* renamed from: q */
    public boolean f196844q;

    /* renamed from: r */
    public boolean f196845r;

    /* renamed from: s */
    public boolean f196846s;

    /* renamed from: t */
    public boolean f196847t;

    /* renamed from: u */
    public boolean f196848u;

    /* renamed from: v */
    public boolean f196849v;

    /* renamed from: w */
    public boolean f196850w;

    /* renamed from: x */
    public boolean f196851x;

    /* renamed from: y */
    public boolean f196852y;

    /* renamed from: z */
    public float f196853z;

    public MMGestureGallery(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f196840n = false;
        this.f196841o = false;
        this.f196842p = false;
        this.f196844q = false;
        this.f196845r = false;
        this.f196846s = false;
        this.f196847t = false;
        this.f196848u = false;
        this.f196849v = false;
        this.f196850w = false;
        this.f196851x = false;
        this.f196852y = false;
        this.B = 0;
        this.C = 0L;
        this.D = 0L;
        this.E = 0.0f;
        this.F = 0.0f;
        this.f196832J = new RectF();
        this.L = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.P = true;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.S = false;
        this.T = false;
        this.U = false;
        this.f196843p0 = false;
        setStaticTransformationsEnabled(true);
    }

    public static void a(MMGestureGallery mMGestureGallery, long j16) {
        mMGestureGallery.f196837h.removeMessages(1);
        d5 d5Var = mMGestureGallery.f196837h;
        d5Var.f197080b = j16;
        d5Var.sendEmptyMessageDelayed(1, j16);
    }

    public final void b(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        try {
            float x16 = motionEvent.getX() - motionEvent2.getX();
            float y16 = motionEvent.getY() - motionEvent2.getY();
            boolean z16 = motionEvent.getX() - motionEvent2.getX() < 0.0f;
            float fAbs = Math.abs(x16);
            float fAbs2 = Math.abs(y16);
            if (Math.abs(f16) > 500.0f && fAbs >= 60.0f && fAbs >= fAbs2) {
                if (z16) {
                    onKeyDown(21, null);
                } else {
                    onKeyDown(22, null);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final boolean c(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        if (this.f196842p || this.f196841o) {
            return true;
        }
        this.f196844q = true;
        return super.onScroll(motionEvent, motionEvent2, f16, f17);
    }

    @Override // android.view.View
    public void computeScroll() {
        OverScroller overScroller = this.G;
        overScroller.computeScrollOffset();
        if (this.f196834e != null && overScroller.computeScrollOffset()) {
            overScroller.getCurrX();
            overScroller.getCurrY();
            int currX = overScroller.getCurrX() - this.H;
            int currY = overScroller.getCurrY() - this.I;
            this.H = overScroller.getCurrX();
            this.I = overScroller.getCurrY();
            float scale = this.f196834e.getScale() * this.f196834e.getImageWidth();
            float scale2 = this.f196834e.getScale() * this.f196834e.getImageHeight();
            float[] fArr = new float[9];
            this.f196834e.getImageMatrix().getValues(fArr);
            float f16 = scale + fArr[2];
            float f17 = fArr[5] + scale2;
            RectF rectF = this.f196832J;
            if (currX < 0 && currX < rectF.right - Math.round(f16)) {
                currX = (int) (rectF.right - Math.round(f16));
            }
            if (currX > 0 && currX > rectF.left - Math.round(r5)) {
                currX = (int) (rectF.left - Math.round(r5));
            }
            if (currY < 0 && currY < rectF.bottom - Math.round(f17)) {
                currY = (int) (rectF.bottom - Math.round(f17));
            }
            if (currY > 0 && currY > rectF.top - Math.round(r4)) {
                currY = (int) (rectF.top - Math.round(r4));
            }
            if (Math.round(r5) >= rectF.left || Math.round(f16) <= rectF.right) {
                currX = 0;
            } else if (Math.round(r4) >= rectF.top || Math.round(f17) <= rectF.bottom) {
                currY = 0;
            }
            this.f196834e.c(currX, scale2 >= ((float) this.f196836g) ? currY : 0);
            postInvalidate();
        }
    }

    public final boolean d(float f16, float f17, View view, float f18) {
        boolean z16;
        boolean z17;
        if (this.f196844q || this.f196842p) {
            z16 = false;
        } else if (getPositionForView(view) != getAdapter().getCount() - 1) {
            this.f196847t = false;
            z16 = false;
        } else {
            if (this.f196847t) {
                if (f18 > 0.0f) {
                    float f19 = this.f196835f;
                    if (f17 >= f19) {
                        this.f196834e.c(-f18, 0.0f);
                    } else if (f17 > f19 * 0.7f && f17 < this.f196836g) {
                        this.f196834e.c(-(f18 * 0.3f), 0.0f);
                    }
                }
                z16 = false;
            } else {
                if (f18 > 0.0f) {
                    float f26 = this.f196835f;
                    if (f17 < f26) {
                        this.f196847t = true;
                    }
                    if (f17 >= f26) {
                        this.f196834e.c(-f18, 0.0f);
                    } else if (f17 > f26 * 0.7f && f17 < this.f196836g) {
                        this.f196834e.c(-(f18 * 0.3f), 0.0f);
                    }
                }
                this.f196847t = false;
                z16 = false;
            }
            z16 = true;
        }
        if (z16) {
            return true;
        }
        if (this.f196844q || this.f196842p) {
            z17 = false;
        } else if (getPositionForView(view) != 0) {
            this.f196845r = false;
            z17 = false;
        } else {
            if (this.f196845r) {
                if (f18 < 0.0f) {
                    if (f16 > 0.0f && f16 < this.f196835f * 0.3f) {
                        this.f196834e.c(-(f18 * 0.3f), 0.0f);
                    } else if (f16 <= 0.0f) {
                        this.f196834e.c(-f18, 0.0f);
                    }
                }
                z17 = false;
            } else {
                if (f18 < 0.0f) {
                    if (f16 > 0.0f) {
                        this.f196845r = true;
                    }
                    if (f16 > 0.0f && f16 < this.f196835f * 0.3f) {
                        this.f196834e.c(-(f18 * 0.3f), 0.0f);
                    } else if (f16 <= 0.0f) {
                        this.f196834e.c(-f18, 0.0f);
                    }
                }
                this.f196845r = false;
                z17 = false;
            }
            z17 = true;
        }
        return z17;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMGestureGallery", "MMGallery dispatchTouchEvent " + String.valueOf(motionEvent.getActionMasked()), null);
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Throwable unused) {
            return false;
        }
    }

    public int getScreenWidth() {
        return this.f196835f;
    }

    @Override // android.widget.AbsSpinner, android.widget.AdapterView
    public View getSelectedView() {
        View selectedView = super.getSelectedView();
        if (selectedView == null) {
            return null;
        }
        View viewFindViewById = selectedView.findViewById(R.id.jut);
        View viewFindViewById2 = selectedView.findViewById(R.id.pr8);
        return (viewFindViewById == null || viewFindViewById.getVisibility() != 0) ? (viewFindViewById2 == null || viewFindViewById2.getVisibility() != 0) ? selectedView : viewFindViewById2 : viewFindViewById;
    }

    public m4 getSingleClickOverListener() {
        return this.M;
    }

    public int getXDown() {
        return (int) this.Q;
    }

    public int getYDown() {
        return (int) this.R;
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        OverScroller overScroller = this.G;
        if (overScroller != null) {
            overScroller.forceFinished(true);
        }
        return super.onDown(motionEvent);
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        View selectedView = getSelectedView();
        if (selectedView instanceof ViewGroup) {
            View viewFindViewById = selectedView.findViewById(R.id.h9e);
            if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
                b(motionEvent, motionEvent2, f16, f17);
                return false;
            }
            selectedView = viewFindViewById.findViewById(R.id.h88);
            if (selectedView == null) {
                b(motionEvent, motionEvent2, f16, f17);
                return false;
            }
        }
        if (selectedView instanceof MultiTouchImageView) {
            MultiTouchImageView multiTouchImageView = (MultiTouchImageView) selectedView;
            float scale = multiTouchImageView.getScale() * multiTouchImageView.getImageWidth();
            float scale2 = multiTouchImageView.getScale() * multiTouchImageView.getImageHeight();
            if (multiTouchImageView.F || multiTouchImageView.G || ((int) scale) > this.f196835f || ((int) scale2) > this.f196836g) {
                float[] fArr = new float[9];
                multiTouchImageView.getImageMatrix().getValues(fArr);
                float f18 = fArr[2];
                float f19 = f18 + scale;
                float f26 = fArr[5] + scale2;
                float fRound = Math.round(f18);
                RectF rectF = this.f196832J;
                float f27 = 0.0f;
                float f28 = (fRound >= rectF.left || ((float) Math.round(f19)) <= rectF.right) ? 0.0f : f16;
                if (Math.round(r6) < rectF.top && Math.round(f26) > rectF.bottom) {
                    f27 = f17;
                }
                if (Math.round(r6) < rectF.top) {
                    this.f196843p0 = true;
                } else {
                    this.f196843p0 = false;
                }
                float f29 = rectF.right;
                int i16 = (int) (f29 - scale);
                int i17 = (int) (f29 + scale);
                float f36 = rectF.bottom;
                OverScroller overScroller = this.G;
                overScroller.forceFinished(true);
                overScroller.fling(overScroller.getCurrX(), overScroller.getCurrY(), (int) f28, (int) f27, i16, i17, (int) (f36 - scale2), (int) (f36 + scale2), 0, 0);
            }
        }
        if (this.f196840n) {
            return true;
        }
        b(motionEvent, motionEvent2, f16, f17);
        return true;
    }

    @Override // android.widget.Gallery, android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        if (z16) {
            super.onFocusChanged(z16, i16, rect);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View selectedView = getSelectedView();
        return (selectedView instanceof WxImageView) && !((WxImageView) selectedView).getInternalTouchEventConsumed();
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.U = true;
        super.onLongPress(motionEvent);
    }

    @Override // android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f196835f = View.MeasureSpec.getSize(i16);
        int size = View.MeasureSpec.getSize(i17);
        this.f196836g = size;
        this.f196832J.set(0.0f, 0.0f, this.f196835f, size);
    }

    /* JADX WARN: Code restructure failed: missing block: B:367:0x0163, code lost:
    
        if (r10 < (r1 * 0.3f)) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0187, code lost:
    
        if (r14 < r1) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0189, code lost:
    
        r2 = r20 * 0.3f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0278, code lost:
    
        if (r12 < (r1 * 0.3f)) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x029c, code lost:
    
        if (r13 < r1) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x029e, code lost:
    
        r2 = r19 * 0.3f;
     */
    /* JADX WARN: Removed duplicated region for block: B:293:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x02fd  */
    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        /*
            Method dump skipped, instructions count: 829
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.MMGestureGallery.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override // android.widget.Gallery, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f196833d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/tools/MMGestureGallery", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/tools/MMGestureGallery", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        motionEvent.getAction();
        if (motionEvent.getAction() == 1) {
            View selectedView = getSelectedView();
            if (selectedView instanceof MultiTouchImageView) {
                MultiTouchImageView multiTouchImageView = (MultiTouchImageView) selectedView;
                this.f196834e = multiTouchImageView;
                float scale = multiTouchImageView.getScale() * this.f196834e.getImageWidth();
                float scale2 = this.f196834e.getScale() * this.f196834e.getImageHeight();
                if (((int) scale) > this.f196835f || ((int) scale2) > this.f196836g) {
                    this.f196834e.getImageMatrix().getValues(new float[9]);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("dktest", "onTouchEvent width:" + scale + "height:" + scale2, null);
                }
            }
        }
        computeScroll();
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        if (z16) {
            super.onWindowFocusChanged(z16);
        }
    }

    public void setGalleryScaleListener(i4 i4Var) {
        this.W = i4Var;
    }

    public void setLoadQuit(boolean z16) {
        this.P = z16;
    }

    public void setLongClickOverListener(j4 j4Var) {
        this.N = j4Var;
    }

    public void setScrollLeftRightListener(l4 l4Var) {
    }

    public void setSingleClickOverListener(m4 m4Var) {
        this.M = m4Var;
    }

    public MMGestureGallery(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196840n = false;
        this.f196841o = false;
        this.f196842p = false;
        this.f196844q = false;
        this.f196845r = false;
        this.f196846s = false;
        this.f196847t = false;
        this.f196848u = false;
        this.f196849v = false;
        this.f196850w = false;
        this.f196851x = false;
        this.f196852y = false;
        this.B = 0;
        this.C = 0L;
        this.D = 0L;
        this.E = 0.0f;
        this.F = 0.0f;
        this.f196832J = new RectF();
        this.L = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.P = true;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.S = false;
        this.T = false;
        this.U = false;
        this.f196843p0 = false;
        setStaticTransformationsEnabled(true);
        this.f196833d = new GestureDetector(context, new k4(this, null));
        this.f196837h = new d5(new WeakReference(this));
        this.f196838i = new d5(new WeakReference(this));
        this.f196839m = new d5(new WeakReference(this));
        this.G = new OverScroller(context, new DecelerateInterpolator(2.0f));
        float f16 = getResources().getDisplayMetrics().density;
        setOnTouchListener(new g4(this));
    }
}
