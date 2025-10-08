package w83;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f389814a;

    /* renamed from: b, reason: collision with root package name */
    public final int f389815b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f389817d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f389818e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f389819f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f389820g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f389821h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f389822i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f389823j;

    /* renamed from: k, reason: collision with root package name */
    public int f389824k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f389825l;

    /* renamed from: m, reason: collision with root package name */
    public float f389826m;

    /* renamed from: n, reason: collision with root package name */
    public float f389827n;

    /* renamed from: o, reason: collision with root package name */
    public final int f389828o;

    /* renamed from: p, reason: collision with root package name */
    public int f389829p;

    /* renamed from: q, reason: collision with root package name */
    public final OverScroller f389830q;

    /* renamed from: r, reason: collision with root package name */
    public final b f389831r;

    /* renamed from: s, reason: collision with root package name */
    public View f389832s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f389833t;

    /* renamed from: u, reason: collision with root package name */
    public final ViewGroup f389834u;

    /* renamed from: c, reason: collision with root package name */
    public int f389816c = -1;

    /* renamed from: v, reason: collision with root package name */
    public Rect f389835v = new Rect();

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f389836w = new c(this);

    public d(Context context, ViewGroup viewGroup, b bVar, Interpolator interpolator, i iVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null".toString());
        }
        if (bVar == null) {
            throw new IllegalArgumentException("Callback may not be null".toString());
        }
        this.f389834u = viewGroup;
        this.f389831r = bVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f389828o = (int) ((20 * context.getResources().getDisplayMetrics().density) + 0.5f);
        this.f389815b = viewConfiguration.getScaledTouchSlop();
        this.f389826m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f389827n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f389830q = new OverScroller(context, interpolator);
    }

    public final void a() {
        b();
        if (this.f389814a == 2) {
            OverScroller overScroller = this.f389830q;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX2 = overScroller.getCurrX();
            int currY2 = overScroller.getCurrY();
            this.f389831r.e(this.f389832s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        o(0);
    }

    public final void b() {
        this.f389816c = -1;
        float[] fArr = this.f389817d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f389818e, 0.0f);
            Arrays.fill(this.f389819f, 0.0f);
            Arrays.fill(this.f389820g, 0.0f);
            Arrays.fill(this.f389821h, 0);
            Arrays.fill(this.f389822i, 0);
            Arrays.fill(this.f389823j, 0);
            this.f389824k = 0;
        }
        VelocityTracker velocityTracker = this.f389825l;
        if (velocityTracker != null) {
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.f389825l = null;
        }
    }

    public final boolean c(float f16, float f17, int i16, int i17) {
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        int[] iArr = this.f389821h;
        if (((iArr != null ? iArr[i16] : 0) & i17) != i17 || (this.f389829p & i17) == 0) {
            return false;
        }
        int[] iArr2 = this.f389823j;
        if (((iArr2 != null ? iArr2[i16] : 0) & i17) == i17) {
            return false;
        }
        int[] iArr3 = this.f389822i;
        if (((iArr3 != null ? iArr3[i16] : 0) & i17) == i17) {
            return false;
        }
        int i18 = this.f389815b;
        if (fAbs <= i18 && fAbs2 <= i18) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f389831r.getClass();
        }
        int[] iArr4 = this.f389822i;
        return ((iArr4 != null ? iArr4[i16] : 0) & i17) == 0 && fAbs > ((float) i18);
    }

    public final boolean d(int i16, int i17) {
        if (!(((this.f389824k & 1) << i17) != 0)) {
            return false;
        }
        boolean z16 = (i16 & 1) == 1;
        boolean z17 = (i16 & 2) == 2;
        boolean z18 = (i16 & 8) == 8;
        boolean z19 = (i16 & 4) == 4;
        float[] fArr = this.f389819f;
        float[] fArr2 = this.f389820g;
        float[] fArr3 = this.f389817d;
        float[] fArr4 = this.f389818e;
        if (fArr != null && fArr2 != null && fArr3 != null && fArr4 != null) {
            float f16 = fArr[i17] - fArr3[i17];
            float f17 = fArr2[i17] - fArr4[i17];
            int i18 = this.f389815b;
            if (z16 && z17) {
                return (f16 * f16) + (f17 * f17) > ((float) (i18 * i18));
            }
            if (z19) {
                return f16 < ((float) i18) && Math.abs(f16) > Math.abs(f17);
            }
            if (z18) {
                return f16 > ((float) i18) && Math.abs(f16) > Math.abs(f17);
            }
            if (z16) {
                return Math.abs(f16) > ((float) i18);
            }
            if (z17 && Math.abs(f17) > i18) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(View view, float f16, float f17) {
        if (view == null) {
            return false;
        }
        b bVar = this.f389831r;
        boolean z16 = bVar.b(view) > 0;
        bVar.getClass();
        return z16 && Math.abs(f16) > ((float) this.f389815b);
    }

    public final void f(int i16) {
        float[] fArr = this.f389817d;
        if (fArr != null) {
            if ((fArr != null ? fArr.length : 0) <= i16) {
                return;
            }
            if (fArr != null) {
                fArr[i16] = 0.0f;
            }
            float[] fArr2 = this.f389818e;
            if (fArr2 != null) {
                fArr2[i16] = 0.0f;
            }
            float[] fArr3 = this.f389819f;
            if (fArr3 != null) {
                fArr3[i16] = 0.0f;
            }
            float[] fArr4 = this.f389820g;
            if (fArr4 != null) {
                fArr4[i16] = 0.0f;
            }
            int[] iArr = this.f389821h;
            if (iArr != null) {
                iArr[i16] = 0;
            }
            int[] iArr2 = this.f389822i;
            if (iArr2 != null) {
                iArr2[i16] = 0;
            }
            int[] iArr3 = this.f389823j;
            if (iArr3 != null) {
                iArr3[i16] = 0;
            }
            this.f389824k = (~(1 << i16)) & this.f389824k;
        }
    }

    public final int g(int i16, int i17, int i18) {
        if (i16 == 0) {
            return 0;
        }
        float width = this.f389834u.getWidth() / 2;
        float fSin = width + (((float) Math.sin((Math.min(1.0f, Math.abs(i16) / r0) - 0.5f) * 0.4712389f)) * width);
        int iAbs = Math.abs(i17);
        return Math.min(iAbs > 0 ? Math.round(1000 * Math.abs(fSin / iAbs)) * 4 : (int) (((Math.abs(i16) / i18) + 1) * 256), TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE);
    }

    public final View h(int i16, int i17) {
        ViewGroup viewGroup = this.f389834u;
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return null;
            }
            this.f389831r.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && i17 >= childAt.getTop() && i17 < childAt.getBottom()) {
                return childAt;
            }
        }
    }

    public final boolean i(int i16, int i17, int i18, int i19, long j16, boolean z16) {
        float f16;
        float f17;
        float f18;
        float f19;
        View view = this.f389832s;
        int left = view != null ? view.getLeft() : 0;
        View view2 = this.f389832s;
        int top = view2 != null ? view2.getTop() : 0;
        int i26 = i16 - left;
        int i27 = i17 - top;
        OverScroller overScroller = this.f389830q;
        if (i26 == 0 && i27 == 0) {
            overScroller.abortAnimation();
            o(0);
            return false;
        }
        overScroller.forceFinished(true);
        long jG = 0;
        if (j16 == 0 && !z16) {
            View view3 = this.f389832s;
            int i28 = (int) this.f389827n;
            int i29 = (int) this.f389826m;
            int iAbs = Math.abs(i18);
            int i36 = iAbs < i28 ? 0 : iAbs > i29 ? i18 > 0 ? i29 : -i29 : i18;
            int i37 = (int) this.f389827n;
            int i38 = (int) this.f389826m;
            int iAbs2 = Math.abs(i19);
            int i39 = iAbs2 < i37 ? 0 : iAbs2 > i38 ? i19 > 0 ? i38 : -i38 : i19;
            int iAbs3 = Math.abs(i26);
            int iAbs4 = Math.abs(i27);
            int iAbs5 = Math.abs(i36);
            int iAbs6 = Math.abs(i39);
            int i46 = iAbs5 + iAbs6;
            int i47 = iAbs3 + iAbs4;
            if (i36 != 0) {
                f16 = iAbs5;
                f17 = i46;
            } else {
                f16 = iAbs3;
                f17 = i47;
            }
            float f26 = f16 / f17;
            if (i39 != 0) {
                f19 = iAbs6;
                f18 = i46;
            } else {
                float f27 = iAbs4;
                f18 = i47;
                f19 = f27;
            }
            jG = (int) ((g(i26, i36, this.f389831r.b(view3)) * f26) + (g(i27, i39, 0) * (f19 / f18)));
        } else if (!z16) {
            jG = j16;
        }
        overScroller.startScroll(left, top, i26, i27, (int) jG);
        o(2);
        return true;
    }

    public final void j(MotionEvent ev5) {
        int i16;
        int i17;
        o.g(ev5, "ev");
        int actionMasked = ev5.getActionMasked();
        int actionIndex = ev5.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f389825l == null) {
            this.f389825l = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f389825l;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev5);
        }
        b bVar = this.f389831r;
        if (actionMasked == 0) {
            float x16 = ev5.getX();
            float y16 = ev5.getY();
            int pointerId = ev5.getPointerId(0);
            View viewH = h((int) x16, (int) y16);
            m(x16, y16, pointerId);
            q(viewH, pointerId);
            int[] iArr = this.f389821h;
            Integer numValueOf = iArr != null ? Integer.valueOf(iArr[pointerId]) : null;
            if (numValueOf != null) {
                numValueOf.intValue();
                if ((numValueOf.intValue() & this.f389829p) != 0) {
                    numValueOf.intValue();
                    bVar.getClass();
                    return;
                }
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f389814a == 1) {
                float[] fArr = this.f389817d;
                if (fArr == null) {
                    return;
                }
                int length = fArr.length;
                int i18 = this.f389816c;
                if (length <= i18) {
                    return;
                }
                int iFindPointerIndex = ev5.findPointerIndex(i18);
                i = iFindPointerIndex >= 0 ? iFindPointerIndex : 0;
                float x17 = ev5.getX(i);
                float y17 = ev5.getY(i);
                float[] fArr2 = this.f389817d;
                float f16 = x17 - (fArr2 != null ? fArr2[this.f389816c] : 0.0f);
                float[] fArr3 = this.f389818e;
                k(f16, y17 - (fArr3 != null ? fArr3[this.f389816c] : 0.0f));
            }
            b();
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f389814a == 1) {
                    float[] fArr4 = this.f389817d;
                    if (fArr4 == null) {
                        return;
                    }
                    int length2 = fArr4.length;
                    int i19 = this.f389816c;
                    if (length2 <= i19) {
                        return;
                    }
                    int iFindPointerIndex2 = ev5.findPointerIndex(i19);
                    if (iFindPointerIndex2 < 0) {
                        iFindPointerIndex2 = 0;
                    }
                    float x18 = ev5.getX(iFindPointerIndex2);
                    float y18 = ev5.getY(iFindPointerIndex2);
                    float[] fArr5 = this.f389817d;
                    float f17 = x18 - (fArr5 != null ? fArr5[this.f389816c] : 0.0f);
                    float[] fArr6 = this.f389818e;
                    float f18 = fArr6 != null ? fArr6[this.f389816c] : 0.0f;
                    this.f389833t = true;
                    this.f389831r.f(this.f389832s, 0.0f, 0.0f, f17, y18 - f18);
                    this.f389833t = false;
                    if (this.f389814a == 1) {
                        o(0);
                    }
                }
                b();
                return;
            }
            if (actionMasked != 5) {
                if (actionMasked != 6) {
                    return;
                }
                int pointerId2 = ev5.getPointerId(actionIndex);
                if (this.f389814a == 1 && pointerId2 == this.f389816c) {
                    int pointerCount = ev5.getPointerCount();
                    while (true) {
                        if (i >= pointerCount) {
                            i17 = -1;
                            break;
                        }
                        int pointerId3 = ev5.getPointerId(i);
                        if (pointerId3 != this.f389816c) {
                            View viewH2 = h((int) ev5.getX(i), (int) ev5.getY(i));
                            View view = this.f389832s;
                            if (viewH2 == view && q(view, pointerId3)) {
                                i17 = this.f389816c;
                                break;
                            }
                        }
                        i++;
                    }
                    if (i17 == -1) {
                        k(0.0f, 0.0f);
                    }
                }
                f(pointerId2);
                return;
            }
            int pointerId4 = ev5.getPointerId(actionIndex);
            float x19 = ev5.getX(actionIndex);
            float y19 = ev5.getY(actionIndex);
            m(x19, y19, pointerId4);
            if (this.f389814a == 0) {
                q(h((int) x19, (int) y19), pointerId4);
                int[] iArr2 = this.f389821h;
                if (iArr2 == null || (iArr2[pointerId4] & this.f389829p) == 0) {
                    return;
                }
                bVar.getClass();
                return;
            }
            int i26 = (int) x19;
            int i27 = (int) y19;
            View view2 = this.f389832s;
            if (view2 != null && i26 >= view2.getLeft() && i26 < view2.getRight() && i27 >= view2.getTop() && i27 < view2.getBottom()) {
                i = 1;
            }
            if (i != 0) {
                q(this.f389832s, pointerId4);
                return;
            }
            return;
        }
        if (this.f389814a != 1) {
            int pointerCount2 = ev5.getPointerCount();
            for (int i28 = 0; i28 < pointerCount2; i28++) {
                int pointerId5 = ev5.getPointerId(i28);
                float[] fArr7 = this.f389817d;
                if (fArr7 == null || fArr7.length <= pointerId5) {
                    break;
                }
                float x26 = ev5.getX(i28);
                float y26 = ev5.getY(i28);
                float[] fArr8 = this.f389817d;
                float f19 = x26 - (fArr8 != null ? fArr8[pointerId5] : 0.0f);
                float[] fArr9 = this.f389818e;
                float f26 = y26 - (fArr9 != null ? fArr9[pointerId5] : 0.0f);
                l(f19, f26, pointerId5);
                if (this.f389814a == 1) {
                    break;
                }
                float[] fArr10 = this.f389817d;
                int i29 = fArr10 != null ? (int) fArr10[pointerId5] : 0;
                float[] fArr11 = this.f389818e;
                View viewH3 = h(i29, fArr11 != null ? (int) fArr11[pointerId5] : 0);
                if (e(viewH3, f19, f26) && q(viewH3, pointerId5)) {
                    break;
                }
            }
            n(ev5);
            return;
        }
        float[] fArr12 = this.f389817d;
        if (fArr12 != null) {
            int length3 = fArr12.length;
            int i36 = this.f389816c;
            if (length3 <= i36) {
                return;
            }
            int iFindPointerIndex3 = ev5.findPointerIndex(i36);
            if (iFindPointerIndex3 < 0) {
                iFindPointerIndex3 = 0;
            }
            float x27 = ev5.getX(iFindPointerIndex3);
            float y27 = ev5.getY(iFindPointerIndex3);
            float[] fArr13 = this.f389819f;
            int i37 = (int) ((x27 - (fArr13 != null ? fArr13[this.f389816c] : 0.0f)) / 1.6666666f);
            float[] fArr14 = this.f389820g;
            int i38 = (int) ((y27 - (fArr14 != null ? fArr14[this.f389816c] : 0.0f)) / 1.6666666f);
            View view3 = this.f389832s;
            int left = (view3 != null ? view3.getLeft() : 0) + i37;
            View view4 = this.f389832s;
            int top = (view4 != null ? view4.getTop() : 0) + i38;
            View view5 = this.f389832s;
            int left2 = view5 != null ? view5.getLeft() : 0;
            View view6 = this.f389832s;
            int top2 = view6 != null ? view6.getTop() : 0;
            if (i37 != 0) {
                left = bVar.a(this.f389832s, left, i37);
                View view7 = this.f389832s;
                if (view7 != null) {
                    view7.offsetLeftAndRight(left - left2);
                }
            }
            int i39 = left;
            if (i38 != 0) {
                bVar.getClass();
                View view8 = this.f389832s;
                if (view8 != null) {
                    view8.offsetTopAndBottom(0 - top2);
                }
                i16 = 0;
            } else {
                i16 = top;
            }
            if (i37 != 0 || i38 != 0) {
                this.f389831r.e(this.f389832s, i39, i16, i39 - left2, i16 - top2);
            }
            float[] fArr15 = this.f389817d;
            float f27 = x27 - (fArr15 != null ? fArr15[this.f389816c] : 0.0f);
            float[] fArr16 = this.f389818e;
            this.f389831r.g(x27, y27, i37, i38, (int) f27, (int) (y27 - (fArr16 != null ? fArr16[this.f389816c] : 0.0f)));
            n(ev5);
        }
    }

    public final void k(float f16, float f17) {
        float f18;
        VelocityTracker velocityTracker = this.f389825l;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.f389826m);
        }
        float xVelocity = this.f389825l.getXVelocity(this.f389816c);
        float f19 = this.f389827n;
        float f26 = this.f389826m;
        float fAbs = Math.abs(xVelocity);
        float f27 = 0.0f;
        if (fAbs < f19) {
            f18 = 0.0f;
        } else {
            if (fAbs > f26) {
                xVelocity = xVelocity > 0.0f ? f26 : -f26;
            }
            f18 = xVelocity;
        }
        float yVelocity = this.f389825l.getYVelocity(this.f389816c);
        float f28 = this.f389827n;
        float f29 = this.f389826m;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f28) {
            if (fAbs2 <= f29) {
                f27 = yVelocity;
            } else if (yVelocity > 0.0f) {
                f27 = f29;
            } else {
                yVelocity = -f29;
                f27 = yVelocity;
            }
        }
        float f36 = f27;
        this.f389833t = true;
        this.f389831r.f(this.f389832s, f18, f36, f16, f17);
        this.f389833t = false;
        if (this.f389814a == 1) {
            o(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void l(float f16, float f17, int i16) {
        boolean zC = c(f16, f17, i16, 1);
        boolean z16 = zC;
        if (c(f17, f16, i16, 4)) {
            z16 = (zC ? 1 : 0) | 4;
        }
        boolean z17 = z16;
        if (c(f16, f17, i16, 2)) {
            z17 = (z16 ? 1 : 0) | 2;
        }
        ?? r06 = z17;
        if (c(f17, f16, i16, 8)) {
            r06 = (z17 ? 1 : 0) | 8;
        }
        if (r06 != 0) {
            int[] iArr = this.f389822i;
            if (iArr != null) {
                iArr[i16] = iArr[i16] | r06;
            }
            this.f389831r.getClass();
        }
    }

    public final void m(float f16, float f17, int i16) {
        float[] fArr = this.f389817d;
        if (fArr == null || fArr.length <= i16) {
            int i17 = i16 + 1;
            float[] fArr2 = new float[i17];
            float[] fArr3 = new float[i17];
            float[] fArr4 = new float[i17];
            float[] fArr5 = new float[i17];
            int[] iArr = new int[i17];
            int[] iArr2 = new int[i17];
            int[] iArr3 = new int[i17];
            float[] fArr6 = this.f389818e;
            float[] fArr7 = this.f389819f;
            float[] fArr8 = this.f389820g;
            if (fArr != null && fArr6 != null && fArr7 != null && fArr8 != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
            }
            int[] iArr4 = this.f389821h;
            int[] iArr5 = this.f389822i;
            int[] iArr6 = this.f389823j;
            if (iArr4 != null && iArr5 != null && iArr6 != null) {
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f389817d = fArr2;
            this.f389818e = fArr3;
            this.f389819f = fArr4;
            this.f389820g = fArr5;
            this.f389821h = iArr;
            this.f389822i = iArr2;
            this.f389823j = iArr3;
        }
        float[] fArr9 = this.f389819f;
        if (fArr9 != null) {
            fArr9[i16] = f16;
        }
        float[] fArr10 = this.f389817d;
        if (fArr10 != null) {
            fArr10[i16] = f16;
        }
        float[] fArr11 = this.f389820g;
        if (fArr11 != null) {
            fArr11[i16] = f17;
        }
        float[] fArr12 = this.f389818e;
        if (fArr12 != null) {
            fArr12[i16] = f17;
        }
        int[] iArr7 = this.f389821h;
        if (iArr7 != null) {
            int i18 = (int) f16;
            int i19 = (int) f17;
            ViewGroup viewGroup = this.f389834u;
            int left = viewGroup.getLeft();
            int i26 = this.f389828o;
            int i27 = i18 < left + i26 ? 1 : 0;
            if (i19 < viewGroup.getTop() + i26) {
                i27 |= 4;
            }
            if (i18 > viewGroup.getRight() - i26) {
                i27 |= 2;
            }
            if (i19 > viewGroup.getBottom() - i26) {
                i27 |= 8;
            }
            iArr7[i16] = i27;
        }
        this.f389824k |= 1 << i16;
    }

    public final void n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i16 = 0; i16 < pointerCount; i16++) {
            int pointerId = motionEvent.getPointerId(i16);
            float x16 = motionEvent.getX(i16);
            float y16 = motionEvent.getY(i16);
            float[] fArr = this.f389819f;
            float[] fArr2 = this.f389820g;
            if (fArr != null && fArr2 != null && fArr.length > pointerId && fArr2.length > pointerId) {
                fArr[pointerId] = x16;
                fArr2[pointerId] = y16;
            }
        }
    }

    public final void o(int i16) {
        if (this.f389814a != i16) {
            this.f389814a = i16;
            this.f389831r.d(i16);
            if (i16 == 0) {
                this.f389832s = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w83.d.p(android.view.MotionEvent):boolean");
    }

    public final boolean q(View view, int i16) {
        if (view == this.f389832s && this.f389816c == i16) {
            return true;
        }
        if (view != null) {
            b bVar = this.f389831r;
            if (bVar.h(view, i16)) {
                this.f389816c = i16;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = this.f389834u;
                if (!(parent == viewGroup)) {
                    throw new IllegalArgumentException(("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ')').toString());
                }
                this.f389832s = view;
                this.f389816c = i16;
                bVar.c(view, i16);
                o(1);
                return true;
            }
        }
        return false;
    }
}
