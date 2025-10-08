package el5;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.widget.s;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes14.dex */
public class l {

    /* renamed from: w, reason: collision with root package name */
    public static final Interpolator f222022w = new i();

    /* renamed from: a, reason: collision with root package name */
    public int f222023a;

    /* renamed from: b, reason: collision with root package name */
    public final int f222024b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f222026d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f222027e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f222028f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f222029g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f222030h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f222031i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f222032j;

    /* renamed from: k, reason: collision with root package name */
    public int f222033k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f222034l;

    /* renamed from: m, reason: collision with root package name */
    public float f222035m;

    /* renamed from: n, reason: collision with root package name */
    public float f222036n;

    /* renamed from: o, reason: collision with root package name */
    public int f222037o;

    /* renamed from: p, reason: collision with root package name */
    public int f222038p;

    /* renamed from: q, reason: collision with root package name */
    public final s f222039q;

    /* renamed from: r, reason: collision with root package name */
    public final k f222040r;

    /* renamed from: s, reason: collision with root package name */
    public View f222041s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f222042t;

    /* renamed from: u, reason: collision with root package name */
    public final ViewGroup f222043u;

    /* renamed from: c, reason: collision with root package name */
    public int f222025c = -1;

    /* renamed from: v, reason: collision with root package name */
    public final Runnable f222044v = new j(this);

    public l(Context context, ViewGroup viewGroup, k kVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f222043u = viewGroup;
        this.f222040r = kVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f222037o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f222024b = viewConfiguration.getScaledTouchSlop();
        this.f222035m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f222036n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f222039q = new s(context, f222022w);
    }

    public void a() {
        this.f222025c = -1;
        float[] fArr = this.f222026d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f222027e, 0.0f);
            Arrays.fill(this.f222028f, 0.0f);
            Arrays.fill(this.f222029g, 0.0f);
            Arrays.fill(this.f222030h, 0);
            Arrays.fill(this.f222031i, 0);
            Arrays.fill(this.f222032j, 0);
            this.f222033k = 0;
        }
        VelocityTracker velocityTracker = this.f222034l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f222034l = null;
        }
    }

    public final boolean b(float f16, float f17, int i16, int i17) {
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        if ((this.f222030h[i16] & i17) != i17 || (this.f222038p & i17) == 0 || (this.f222032j[i16] & i17) == i17 || (this.f222031i[i16] & i17) == i17) {
            return false;
        }
        int i18 = this.f222024b;
        if (fAbs <= i18 && fAbs2 <= i18) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f222040r.getClass();
        }
        return (this.f222031i[i16] & i17) == 0 && fAbs > ((float) i18);
    }

    public boolean c(int i16, int i17) {
        if (!((this.f222033k & (1 << i17)) != 0)) {
            return false;
        }
        boolean z16 = (i16 & 1) == 1;
        boolean z17 = (i16 & 2) == 2;
        float f16 = this.f222028f[i17] - this.f222026d[i17];
        float f17 = this.f222029g[i17] - this.f222027e[i17];
        int i18 = this.f222024b;
        return (z16 && z17) ? (f16 * f16) + (f17 * f17) > ((float) (i18 * i18)) : z16 ? Math.abs(f16) > ((float) i18) : z17 && Math.abs(f17) > ((float) i18);
    }

    public final boolean d(View view, float f16, float f17) {
        if (view == null) {
            return false;
        }
        k kVar = this.f222040r;
        boolean z16 = (((g) kVar).f222020b.f304385d & 3) > 0;
        boolean z17 = (((g) kVar).f222020b.f304385d & 8) > 0;
        int i16 = this.f222024b;
        if (z16 && z17) {
            return (f16 * f16) + (f17 * f17) > ((float) (i16 * i16));
        }
        if (!z16) {
            return z17 && Math.abs(f17) > ((float) i16);
        }
        float fAbs = Math.abs(f16);
        return this.f222037o > 20 ? fAbs > ((float) i16) && Math.abs(f17) * 2.19f < fAbs : fAbs > ((float) i16);
    }

    public final void e(int i16) {
        float[] fArr = this.f222026d;
        if (fArr == null) {
            return;
        }
        fArr[i16] = 0.0f;
        this.f222027e[i16] = 0.0f;
        this.f222028f[i16] = 0.0f;
        this.f222029g[i16] = 0.0f;
        this.f222030h[i16] = 0;
        this.f222031i[i16] = 0;
        this.f222032j[i16] = 0;
        this.f222033k = (~(1 << i16)) & this.f222033k;
    }

    public final int f(int i16, int i17, int i18) {
        if (i16 == 0) {
            return 0;
        }
        float width = this.f222043u.getWidth() / 2;
        float fSin = width + (((float) Math.sin((float) ((Math.min(1.0f, Math.abs(i16) / r0) - 0.5f) * 0.4712389167638204d))) * width);
        int iAbs = Math.abs(i17);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i16) / i18) + 1.0f) * 256.0f), 600);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0110  */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(float r19, float r20) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el5.l.g(float, float):void");
    }

    public View h(int i16, int i17) {
        ViewGroup viewGroup = this.f222043u;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f222040r.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && i17 >= childAt.getTop() && i17 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public boolean i(int i16, int i17) {
        return ((this.f222033k & (1 << i17)) != 0) && (i16 & this.f222030h[i17]) != 0;
    }

    public void j(MotionEvent motionEvent) {
        int i16;
        int i17;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f222034l == null) {
            this.f222034l = VelocityTracker.obtain();
        }
        this.f222034l.addMovement(motionEvent);
        k kVar = this.f222040r;
        if (actionMasked == 0) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x16, (int) y16);
            m(x16, y16, pointerId);
            q(viewH, pointerId);
            if ((this.f222030h[pointerId] & this.f222038p) != 0) {
                kVar.getClass();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f222023a == 1) {
                k();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f222023a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (iMin < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(iMin);
                    float x17 = motionEvent.getX(iMin);
                    float y17 = motionEvent.getY(iMin);
                    float f16 = x17 - this.f222026d[pointerId2];
                    float f17 = y17 - this.f222027e[pointerId2];
                    l(f16, f17, pointerId2);
                    if (this.f222023a != 1) {
                        View viewH2 = h((int) x17, (int) y17);
                        if (d(viewH2, f16, f17) && q(viewH2, pointerId2)) {
                            break;
                        } else {
                            iMin++;
                        }
                    } else {
                        break;
                    }
                }
                n(motionEvent);
                return;
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f222025c);
            float x18 = motionEvent.getX(iFindPointerIndex);
            float y18 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.f222028f;
            int i18 = this.f222025c;
            int i19 = (int) (x18 - fArr[i18]);
            int i26 = (int) (y18 - this.f222029g[i18]);
            int left = this.f222041s.getLeft() + i19;
            int top = this.f222041s.getTop() + i26;
            int left2 = this.f222041s.getLeft();
            int top2 = this.f222041s.getTop();
            if (i19 != 0) {
                View view = this.f222041s;
                int i27 = ((g) kVar).f222020b.f304402x;
                left = (i27 & 1) != 0 ? Math.min(view.getWidth(), Math.max(left, 0)) : (2 & i27) != 0 ? Math.min(0, Math.max(left, -view.getWidth())) : 0;
                this.f222041s.offsetLeftAndRight(left - left2);
            }
            int i28 = left;
            if (i26 != 0) {
                iMin = (((g) kVar).f222020b.f304402x & 8) != 0 ? Math.min(0, Math.max(top, -this.f222041s.getHeight())) : 0;
                this.f222041s.offsetTopAndBottom(iMin - top2);
                i16 = iMin;
            } else {
                i16 = top;
            }
            if (i19 != 0 || i26 != 0) {
                this.f222040r.a(this.f222041s, i28, i16, i28 - left2, i16 - top2);
            }
            n(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f222023a == 1) {
                g(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f222023a == 1 && pointerId3 == this.f222025c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (iMin >= pointerCount2) {
                        i17 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(iMin);
                    if (pointerId4 != this.f222025c) {
                        View viewH3 = h((int) motionEvent.getX(iMin), (int) motionEvent.getY(iMin));
                        View view2 = this.f222041s;
                        if (viewH3 == view2 && q(view2, pointerId4)) {
                            i17 = this.f222025c;
                            break;
                        }
                    }
                    iMin++;
                }
                if (i17 == -1) {
                    k();
                }
            }
            e(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x19 = motionEvent.getX(actionIndex);
        float y19 = motionEvent.getY(actionIndex);
        m(x19, y19, pointerId5);
        if (this.f222023a == 0) {
            q(h((int) x19, (int) y19), pointerId5);
            if ((this.f222030h[pointerId5] & this.f222038p) != 0) {
                kVar.getClass();
                return;
            }
            return;
        }
        int i29 = (int) x19;
        int i36 = (int) y19;
        View view3 = this.f222041s;
        if (view3 != null && i29 >= view3.getLeft() && i29 < view3.getRight() && i36 >= view3.getTop() && i36 < view3.getBottom()) {
            iMin = 1;
        }
        if (iMin != 0) {
            q(this.f222041s, pointerId5);
        }
    }

    public final void k() {
        this.f222034l.computeCurrentVelocity(1000, this.f222035m);
        float xVelocity = this.f222034l.getXVelocity(this.f222025c);
        float f16 = this.f222036n;
        float f17 = this.f222035m;
        float fAbs = Math.abs(xVelocity);
        float f18 = 0.0f;
        if (fAbs < f16) {
            xVelocity = 0.0f;
        } else if (fAbs > f17) {
            xVelocity = xVelocity > 0.0f ? f17 : -f17;
        }
        float yVelocity = this.f222034l.getYVelocity(this.f222025c);
        float f19 = this.f222036n;
        float f26 = this.f222035m;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f19) {
            if (fAbs2 <= f26) {
                f18 = yVelocity;
            } else if (yVelocity > 0.0f) {
                f18 = f26;
            } else {
                yVelocity = -f26;
                f18 = yVelocity;
            }
        }
        g(xVelocity, f18);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void l(float f16, float f17, int i16) {
        boolean zB = b(f16, f17, i16, 1);
        boolean z16 = zB;
        if (b(f17, f16, i16, 4)) {
            z16 = (zB ? 1 : 0) | 4;
        }
        boolean z17 = z16;
        if (b(f16, f17, i16, 2)) {
            z17 = (z16 ? 1 : 0) | 2;
        }
        ?? r06 = z17;
        if (b(f17, f16, i16, 8)) {
            r06 = (z17 ? 1 : 0) | 8;
        }
        if (r06 != 0) {
            int[] iArr = this.f222031i;
            iArr[i16] = iArr[i16] | r06;
            this.f222040r.getClass();
        }
    }

    public final void m(float f16, float f17, int i16) {
        float[] fArr = this.f222026d;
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
                float[] fArr6 = this.f222027e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f222028f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f222029g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f222030h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f222031i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f222032j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f222026d = fArr2;
            this.f222027e = fArr3;
            this.f222028f = fArr4;
            this.f222029g = fArr5;
            this.f222030h = iArr;
            this.f222031i = iArr2;
            this.f222032j = iArr3;
        }
        float[] fArr9 = this.f222026d;
        this.f222028f[i16] = f16;
        fArr9[i16] = f16;
        float[] fArr10 = this.f222027e;
        this.f222029g[i16] = f17;
        fArr10[i16] = f17;
        int[] iArr7 = this.f222030h;
        int i18 = (int) f16;
        int i19 = (int) f17;
        ViewGroup viewGroup = this.f222043u;
        int i26 = i18 < viewGroup.getLeft() + this.f222037o ? 1 : 0;
        if (i19 < viewGroup.getTop() + this.f222037o) {
            i26 = 4;
        }
        if (i18 > viewGroup.getRight() - this.f222037o) {
            i26 = 2;
        }
        if (i19 > viewGroup.getBottom() - this.f222037o) {
            i26 = 8;
        }
        iArr7[i16] = i26;
        this.f222033k |= 1 << i16;
    }

    public final void n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i16 = 0; i16 < pointerCount; i16++) {
            int pointerId = motionEvent.getPointerId(i16);
            float x16 = motionEvent.getX(i16);
            float y16 = motionEvent.getY(i16);
            this.f222028f[pointerId] = x16;
            this.f222029g[pointerId] = y16;
        }
    }

    public void o(int i16) {
        if (this.f222023a != i16) {
            this.f222023a = i16;
            SwipeBackLayout swipeBackLayout = ((g) this.f222040r).f222020b;
            CopyOnWriteArrayList copyOnWriteArrayList = swipeBackLayout.f304393o;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                Iterator it = swipeBackLayout.f304393o.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).d(i16, swipeBackLayout.f304390i);
                }
            }
            if (i16 == 0) {
                this.f222041s = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean p(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el5.l.p(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q(android.view.View r13, int r14) {
        /*
            r12 = this;
            android.view.View r0 = r12.f222041s
            r1 = 1
            if (r13 != r0) goto La
            int r0 = r12.f222025c
            if (r0 != r14) goto La
            return r1
        La:
            r0 = 0
            if (r13 == 0) goto Lb0
            el5.k r2 = r12.f222040r
            r3 = r2
            el5.g r3 = (el5.g) r3
            me.imid.swipebacklayout.lib.SwipeBackLayout r4 = r3.f222020b
            el5.l r5 = r4.f304389h
            int r6 = r4.f304385d
            boolean r5 = r5.i(r6, r14)
            el5.l r6 = r4.f304389h
            r7 = 8
            r8 = 2
            if (r5 == 0) goto L61
            boolean r9 = r6.i(r1, r14)
            if (r9 == 0) goto L2c
            r4.f304402x = r1
            goto L3d
        L2c:
            boolean r9 = r6.i(r8, r14)
            if (r9 == 0) goto L35
            r4.f304402x = r8
            goto L3d
        L35:
            boolean r9 = r6.i(r7, r14)
            if (r9 == 0) goto L3d
            r4.f304402x = r7
        L3d:
            java.util.concurrent.CopyOnWriteArrayList r9 = r4.f304393o
            if (r9 == 0) goto L5f
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L5f
            java.util.concurrent.CopyOnWriteArrayList r9 = r4.f304393o
            java.util.Iterator r9 = r9.iterator()
        L4d:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L5f
            java.lang.Object r10 = r9.next()
            el5.e r10 = (el5.e) r10
            int r11 = r4.f304402x
            r10.e(r11)
            goto L4d
        L5f:
            r3.f222019a = r1
        L61:
            int r3 = r4.f304385d
            if (r3 == r1) goto L77
            if (r3 != r8) goto L68
            goto L77
        L68:
            if (r3 != r7) goto L6f
            boolean r3 = r6.c(r1, r14)
            goto L7b
        L6f:
            r6 = 11
            if (r3 != r6) goto L75
            r3 = r1
            goto L7c
        L75:
            r3 = r0
            goto L7c
        L77:
            boolean r3 = r6.c(r8, r14)
        L7b:
            r3 = r3 ^ r1
        L7c:
            r3 = r3 & r5
            boolean r4 = r4.f304387f
            r3 = r3 & r4
            if (r3 == 0) goto Lb0
            r12.f222025c = r14
            android.view.ViewParent r0 = r13.getParent()
            android.view.ViewGroup r3 = r12.f222043u
            if (r0 != r3) goto L97
            r12.f222041s = r13
            r12.f222025c = r14
            r2.getClass()
            r12.o(r1)
            return r1
        L97:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view ("
            r14.<init>(r0)
            r14.append(r3)
            java.lang.String r0 = ")"
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        Lb0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: el5.l.q(android.view.View, int):boolean");
    }
}
