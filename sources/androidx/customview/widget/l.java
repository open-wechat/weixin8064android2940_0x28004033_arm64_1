package androidx.customview.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import g4.o1;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class l {

    /* renamed from: w, reason: collision with root package name */
    public static final Interpolator f6794w = new i();

    /* renamed from: a, reason: collision with root package name */
    public int f6795a;

    /* renamed from: b, reason: collision with root package name */
    public int f6796b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f6798d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f6799e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f6800f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f6801g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f6802h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f6803i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f6804j;

    /* renamed from: k, reason: collision with root package name */
    public int f6805k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f6806l;

    /* renamed from: m, reason: collision with root package name */
    public final float f6807m;

    /* renamed from: n, reason: collision with root package name */
    public float f6808n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6809o;

    /* renamed from: p, reason: collision with root package name */
    public int f6810p;

    /* renamed from: q, reason: collision with root package name */
    public final OverScroller f6811q;

    /* renamed from: r, reason: collision with root package name */
    public final k f6812r;

    /* renamed from: s, reason: collision with root package name */
    public View f6813s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6814t;

    /* renamed from: u, reason: collision with root package name */
    public final ViewGroup f6815u;

    /* renamed from: c, reason: collision with root package name */
    public int f6797c = -1;

    /* renamed from: v, reason: collision with root package name */
    public final Runnable f6816v = new j(this);

    public l(Context context, ViewGroup viewGroup, k kVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f6815u = viewGroup;
        this.f6812r = kVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6809o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f6796b = viewConfiguration.getScaledTouchSlop();
        this.f6807m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6808n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6811q = new OverScroller(context, f6794w);
    }

    public static l i(ViewGroup viewGroup, float f16, k kVar) {
        l lVar = new l(viewGroup.getContext(), viewGroup, kVar);
        lVar.f6796b = (int) (lVar.f6796b * (1.0f / f16));
        return lVar;
    }

    public void a() {
        b();
        if (this.f6795a == 2) {
            OverScroller overScroller = this.f6811q;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX2 = overScroller.getCurrX();
            int currY2 = overScroller.getCurrY();
            this.f6812r.i(this.f6813s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        r(0);
    }

    public void b() {
        this.f6797c = -1;
        float[] fArr = this.f6798d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f6799e, 0.0f);
            Arrays.fill(this.f6800f, 0.0f);
            Arrays.fill(this.f6801g, 0.0f);
            Arrays.fill(this.f6802h, 0);
            Arrays.fill(this.f6803i, 0);
            Arrays.fill(this.f6804j, 0);
            this.f6805k = 0;
        }
        VelocityTracker velocityTracker = this.f6806l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6806l = null;
        }
    }

    public void c(View view, int i16) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f6815u;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f6813s = view;
        this.f6797c = i16;
        this.f6812r.g(view, i16);
        r(1);
    }

    public final boolean d(float f16, float f17, int i16, int i17) {
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        if ((this.f6802h[i16] & i17) != i17 || (this.f6810p & i17) == 0 || (this.f6804j[i16] & i17) == i17 || (this.f6803i[i16] & i17) == i17) {
            return false;
        }
        int i18 = this.f6796b;
        if (fAbs <= i18 && fAbs2 <= i18) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f6812r.getClass();
        }
        return (this.f6803i[i16] & i17) == 0 && fAbs > ((float) this.f6796b);
    }

    public final boolean e(View view, float f16, float f17) {
        if (view == null) {
            return false;
        }
        k kVar = this.f6812r;
        boolean z16 = kVar.c(view) > 0;
        boolean z17 = kVar.d(view) > 0;
        if (!z16 || !z17) {
            return z16 ? Math.abs(f16) > ((float) this.f6796b) : z17 && Math.abs(f17) > ((float) this.f6796b);
        }
        float f18 = (f16 * f16) + (f17 * f17);
        int i16 = this.f6796b;
        return f18 > ((float) (i16 * i16));
    }

    public final void f(int i16) {
        float[] fArr = this.f6798d;
        if (fArr != null) {
            int i17 = this.f6805k;
            int i18 = 1 << i16;
            if ((i18 & i17) != 0) {
                fArr[i16] = 0.0f;
                this.f6799e[i16] = 0.0f;
                this.f6800f[i16] = 0.0f;
                this.f6801g[i16] = 0.0f;
                this.f6802h[i16] = 0;
                this.f6803i[i16] = 0;
                this.f6804j[i16] = 0;
                this.f6805k = (~i18) & i17;
            }
        }
    }

    public final int g(int i16, int i17, int i18) {
        if (i16 == 0) {
            return 0;
        }
        float width = this.f6815u.getWidth() / 2;
        float fSin = width + (((float) Math.sin((Math.min(1.0f, Math.abs(i16) / r0) - 0.5f) * 0.47123894f)) * width);
        int iAbs = Math.abs(i17);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i16) / i18) + 1.0f) * 256.0f), 600);
    }

    public boolean h(boolean z16) {
        if (this.f6795a == 2) {
            OverScroller overScroller = this.f6811q;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f6813s.getLeft();
            int top = currY - this.f6813s.getTop();
            if (left != 0) {
                View view = this.f6813s;
                WeakHashMap weakHashMap = o1.f235921a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f6813s;
                WeakHashMap weakHashMap2 = o1.f235921a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f6812r.i(this.f6813s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z16) {
                    this.f6815u.post(this.f6816v);
                } else {
                    r(0);
                }
            }
        }
        return this.f6795a == 2;
    }

    public View j(int i16, int i17) {
        ViewGroup viewGroup = this.f6815u;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f6812r.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && i17 >= childAt.getTop() && i17 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean k(int i16, int i17, int i18, int i19) {
        float f16;
        float f17;
        float f18;
        float f19;
        int left = this.f6813s.getLeft();
        int top = this.f6813s.getTop();
        int i26 = i16 - left;
        int i27 = i17 - top;
        OverScroller overScroller = this.f6811q;
        int i28 = 0;
        if (i26 == 0 && i27 == 0) {
            overScroller.abortAnimation();
            r(0);
            return false;
        }
        View view = this.f6813s;
        int i29 = (int) this.f6808n;
        int i36 = (int) this.f6807m;
        int iAbs = Math.abs(i18);
        if (iAbs < i29) {
            i18 = 0;
        } else if (iAbs > i36) {
            i18 = i18 > 0 ? i36 : -i36;
        }
        int i37 = (int) this.f6808n;
        int iAbs2 = Math.abs(i19);
        if (iAbs2 < i37) {
            i19 = i28;
        } else if (iAbs2 > i36) {
            if (i19 > 0) {
                i19 = i36;
            } else {
                i28 = -i36;
                i19 = i28;
            }
        }
        int iAbs3 = Math.abs(i26);
        int iAbs4 = Math.abs(i27);
        int iAbs5 = Math.abs(i18);
        int iAbs6 = Math.abs(i19);
        int i38 = iAbs5 + iAbs6;
        int i39 = iAbs3 + iAbs4;
        if (i18 != 0) {
            f16 = iAbs5;
            f17 = i38;
        } else {
            f16 = iAbs3;
            f17 = i39;
        }
        float f26 = f16 / f17;
        if (i19 != 0) {
            f18 = iAbs6;
            f19 = i38;
        } else {
            f18 = iAbs4;
            f19 = i39;
        }
        float f27 = f18 / f19;
        k kVar = this.f6812r;
        overScroller.startScroll(left, top, i26, i27, (int) ((g(i26, i18, kVar.c(view)) * f26) + (g(i27, i19, kVar.d(view)) * f27)));
        r(2);
        return true;
    }

    public boolean l(View view, int i16, int i17) {
        return view != null && i16 >= view.getLeft() && i16 < view.getRight() && i17 >= view.getTop() && i17 < view.getBottom();
    }

    public void m(MotionEvent motionEvent) {
        int i16;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f6806l == null) {
            this.f6806l = VelocityTracker.obtain();
        }
        this.f6806l.addMovement(motionEvent);
        k kVar = this.f6812r;
        if (actionMasked == 0) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewJ = j((int) x16, (int) y16);
            p(x16, y16, pointerId);
            v(viewJ, pointerId);
            int i17 = this.f6802h[pointerId] & this.f6810p;
            if (i17 != 0) {
                kVar.f(i17, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f6795a == 1) {
                n();
            }
            b();
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f6795a == 1) {
                    this.f6814t = true;
                    kVar.j(this.f6813s, 0.0f, 0.0f);
                    this.f6814t = false;
                    if (this.f6795a == 1) {
                        r(0);
                    }
                }
                b();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x17 = motionEvent.getX(actionIndex);
                float y17 = motionEvent.getY(actionIndex);
                p(x17, y17, pointerId2);
                if (this.f6795a != 0) {
                    if (l(this.f6813s, (int) x17, (int) y17)) {
                        v(this.f6813s, pointerId2);
                        return;
                    }
                    return;
                } else {
                    v(j((int) x17, (int) y17), pointerId2);
                    int i18 = this.f6802h[pointerId2] & this.f6810p;
                    if (i18 != 0) {
                        kVar.f(i18, pointerId2);
                        return;
                    }
                    return;
                }
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f6795a == 1 && pointerId3 == this.f6797c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i >= pointerCount) {
                        i16 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i);
                    if (pointerId4 != this.f6797c) {
                        View viewJ2 = j((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                        View view = this.f6813s;
                        if (viewJ2 == view && v(view, pointerId4)) {
                            i16 = this.f6797c;
                            break;
                        }
                    }
                    i++;
                }
                if (i16 == -1) {
                    n();
                }
            }
            f(pointerId3);
            return;
        }
        if (this.f6795a != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            for (int i19 = 0; i19 < pointerCount2; i19++) {
                int pointerId5 = motionEvent.getPointerId(i19);
                if ((this.f6805k & (1 << pointerId5)) != 0) {
                    float x18 = motionEvent.getX(i19);
                    float y18 = motionEvent.getY(i19);
                    float f16 = x18 - this.f6798d[pointerId5];
                    float f17 = y18 - this.f6799e[pointerId5];
                    o(f16, f17, pointerId5);
                    if (this.f6795a == 1) {
                        break;
                    }
                    View viewJ3 = j((int) x18, (int) y18);
                    if (e(viewJ3, f16, f17) && v(viewJ3, pointerId5)) {
                        break;
                    }
                }
            }
            q(motionEvent);
            return;
        }
        int i26 = this.f6797c;
        if (((this.f6805k & (1 << i26)) != 0 ? 1 : 0) == 0) {
            return;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i26);
        float x19 = motionEvent.getX(iFindPointerIndex);
        float y19 = motionEvent.getY(iFindPointerIndex);
        float[] fArr = this.f6800f;
        int i27 = this.f6797c;
        int i28 = (int) (x19 - fArr[i27]);
        int i29 = (int) (y19 - this.f6801g[i27]);
        int left = this.f6813s.getLeft() + i28;
        int top = this.f6813s.getTop() + i29;
        int left2 = this.f6813s.getLeft();
        int top2 = this.f6813s.getTop();
        if (i28 != 0) {
            left = kVar.a(this.f6813s, left, i28);
            WeakHashMap weakHashMap = o1.f235921a;
            this.f6813s.offsetLeftAndRight(left - left2);
        }
        int i36 = left;
        if (i29 != 0) {
            top = kVar.b(this.f6813s, top, i29);
            WeakHashMap weakHashMap2 = o1.f235921a;
            this.f6813s.offsetTopAndBottom(top - top2);
        }
        int i37 = top;
        if (i28 != 0 || i29 != 0) {
            this.f6812r.i(this.f6813s, i36, i37, i36 - left2, i37 - top2);
        }
        q(motionEvent);
    }

    public final void n() {
        VelocityTracker velocityTracker = this.f6806l;
        float f16 = this.f6807m;
        velocityTracker.computeCurrentVelocity(1000, f16);
        float xVelocity = this.f6806l.getXVelocity(this.f6797c);
        float f17 = this.f6808n;
        float fAbs = Math.abs(xVelocity);
        float f18 = 0.0f;
        if (fAbs < f17) {
            xVelocity = 0.0f;
        } else if (fAbs > f16) {
            xVelocity = xVelocity > 0.0f ? f16 : -f16;
        }
        float yVelocity = this.f6806l.getYVelocity(this.f6797c);
        float f19 = this.f6808n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f19) {
            if (fAbs2 > f16) {
                if (yVelocity <= 0.0f) {
                    f16 = -f16;
                }
                f18 = f16;
            } else {
                f18 = yVelocity;
            }
        }
        this.f6814t = true;
        this.f6812r.j(this.f6813s, xVelocity, f18);
        this.f6814t = false;
        if (this.f6795a == 1) {
            r(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.k] */
    public final void o(float f16, float f17, int i16) {
        boolean zD = d(f16, f17, i16, 1);
        boolean z16 = zD;
        if (d(f17, f16, i16, 4)) {
            z16 = (zD ? 1 : 0) | 4;
        }
        boolean z17 = z16;
        if (d(f16, f17, i16, 2)) {
            z17 = (z16 ? 1 : 0) | 2;
        }
        ?? r06 = z17;
        if (d(f17, f16, i16, 8)) {
            r06 = (z17 ? 1 : 0) | 8;
        }
        if (r06 != 0) {
            int[] iArr = this.f6803i;
            iArr[i16] = iArr[i16] | r06;
            this.f6812r.e(r06, i16);
        }
    }

    public final void p(float f16, float f17, int i16) {
        float[] fArr = this.f6798d;
        if (fArr == null || fArr.length <= i16) {
            int i17 = i16 + 1;
            float[] fArr2 = new float[i17];
            float[] fArr3 = new float[i17];
            float[] fArr4 = new float[i17];
            float[] fArr5 = new float[i17];
            int[] iArr = new int[i17];
            int[] iArr2 = new int[i17];
            int[] iArr3 = new int[i17];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f6799e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f6800f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f6801g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f6802h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f6803i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f6804j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f6798d = fArr2;
            this.f6799e = fArr3;
            this.f6800f = fArr4;
            this.f6801g = fArr5;
            this.f6802h = iArr;
            this.f6803i = iArr2;
            this.f6804j = iArr3;
        }
        float[] fArr9 = this.f6798d;
        this.f6800f[i16] = f16;
        fArr9[i16] = f16;
        float[] fArr10 = this.f6799e;
        this.f6801g[i16] = f17;
        fArr10[i16] = f17;
        int[] iArr7 = this.f6802h;
        int i18 = (int) f16;
        int i19 = (int) f17;
        ViewGroup viewGroup = this.f6815u;
        int left = viewGroup.getLeft();
        int i26 = this.f6809o;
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
        this.f6805k |= 1 << i16;
    }

    public final void q(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i16 = 0; i16 < pointerCount; i16++) {
            int pointerId = motionEvent.getPointerId(i16);
            if ((this.f6805k & (1 << pointerId)) != 0) {
                float x16 = motionEvent.getX(i16);
                float y16 = motionEvent.getY(i16);
                this.f6800f[pointerId] = x16;
                this.f6801g[pointerId] = y16;
            }
        }
    }

    public void r(int i16) {
        this.f6815u.removeCallbacks(this.f6816v);
        if (this.f6795a != i16) {
            this.f6795a = i16;
            this.f6812r.h(i16);
            if (this.f6795a == 0) {
                this.f6813s = null;
            }
        }
    }

    public boolean s(int i16, int i17) {
        if (this.f6814t) {
            return k(i16, i17, (int) this.f6806l.getXVelocity(this.f6797c), (int) this.f6806l.getYVelocity(this.f6797c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean t(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.l.t(android.view.MotionEvent):boolean");
    }

    public boolean u(View view, int i16, int i17) {
        this.f6813s = view;
        this.f6797c = -1;
        boolean zK = k(i16, i17, 0, 0);
        if (!zK && this.f6795a == 0 && this.f6813s != null) {
            this.f6813s = null;
        }
        return zK;
    }

    public boolean v(View view, int i16) {
        if (view == this.f6813s && this.f6797c == i16) {
            return true;
        }
        if (view == null || !this.f6812r.k(view, i16)) {
            return false;
        }
        this.f6797c = i16;
        c(view, i16);
        return true;
    }
}
