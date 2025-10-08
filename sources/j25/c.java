package j25;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.widget.s;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.Arrays;
import y45.b3;
import y45.p2;
import y45.u2;

/* loaded from: classes12.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f276461a;

    /* renamed from: b, reason: collision with root package name */
    public final int f276462b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f276464d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f276465e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f276466f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f276467g;

    /* renamed from: h, reason: collision with root package name */
    public int f276468h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f276469i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f276470j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f276471k;

    /* renamed from: l, reason: collision with root package name */
    public int f276472l;

    /* renamed from: m, reason: collision with root package name */
    public VelocityTracker f276473m;

    /* renamed from: n, reason: collision with root package name */
    public float f276474n;

    /* renamed from: o, reason: collision with root package name */
    public float f276475o;

    /* renamed from: p, reason: collision with root package name */
    public int f276476p;

    /* renamed from: q, reason: collision with root package name */
    public final int f276477q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f276478r;

    /* renamed from: s, reason: collision with root package name */
    public int f276479s;

    /* renamed from: t, reason: collision with root package name */
    public final s f276480t;

    /* renamed from: u, reason: collision with root package name */
    public final b f276481u;

    /* renamed from: v, reason: collision with root package name */
    public View f276482v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f276483w;

    /* renamed from: x, reason: collision with root package name */
    public final ViewGroup f276484x;

    /* renamed from: c, reason: collision with root package name */
    public int f276463c = -1;

    /* renamed from: y, reason: collision with root package name */
    public final Runnable f276485y = new a(this);

    public c(Context context, ViewGroup viewGroup, b bVar, Interpolator interpolator) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (bVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f276484x = viewGroup;
        this.f276481u = bVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i16 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f276477q = i16;
        this.f276476p = i16;
        this.f276462b = viewConfiguration.getScaledTouchSlop();
        this.f276474n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f276475o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f276480t = new s(context, interpolator);
    }

    public void a() {
        this.f276463c = -1;
        float[] fArr = this.f276464d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f276465e, 0.0f);
            Arrays.fill(this.f276466f, 0.0f);
            Arrays.fill(this.f276467g, 0.0f);
            Arrays.fill(this.f276469i, 0);
            Arrays.fill(this.f276470j, 0);
            Arrays.fill(this.f276471k, 0);
            this.f276472l = 0;
        }
        VelocityTracker velocityTracker = this.f276473m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f276473m = null;
        }
    }

    public final boolean b(float f16, float f17, int i16, int i17) {
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        if ((this.f276469i[i16] & i17) != i17 || (this.f276479s & i17) == 0 || (this.f276471k[i16] & i17) == i17 || (this.f276470j[i16] & i17) == i17) {
            return false;
        }
        int i18 = this.f276462b;
        if (fAbs <= i18 && fAbs2 <= i18) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f276481u.getClass();
        }
        return (this.f276470j[i16] & i17) == 0 && fAbs > ((float) i18);
    }

    public final boolean c(View view, float f16, float f17) {
        if (view == null) {
            return false;
        }
        b bVar = this.f276481u;
        bVar.getClass();
        bVar.getClass();
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        boolean z16 = this.f276478r;
        int i16 = this.f276462b;
        return z16 ? fAbs > ((float) i16) && fAbs2 * 2.19f < fAbs : fAbs > ((float) i16);
    }

    public final void d(int i16) {
        float[] fArr = this.f276464d;
        if (fArr == null) {
            return;
        }
        fArr[i16] = 0.0f;
        this.f276465e[i16] = 0.0f;
        this.f276466f[i16] = 0.0f;
        this.f276467g[i16] = 0.0f;
        this.f276469i[i16] = 0;
        this.f276470j[i16] = 0;
        this.f276471k[i16] = 0;
        this.f276472l = (~(1 << i16)) & this.f276472l;
    }

    public final int e(int i16, int i17, int i18) {
        if (i16 == 0) {
            return 0;
        }
        float width = this.f276484x.getWidth() / 2;
        float fSin = width + (((float) Math.sin((float) ((Math.min(1.0f, Math.abs(i16) / r0) - 0.5f) * 0.4712389167638204d))) * width);
        int iAbs = Math.abs(i17);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i16) / i18) + 1.0f) * 256.0f), 600);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(float r16, float r17) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j25.c.f(float, float):void");
    }

    public final void g(int i16) {
        float[] fArr = this.f276464d;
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
                float[] fArr6 = this.f276465e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f276466f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f276467g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f276469i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f276470j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f276471k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f276464d = fArr2;
            this.f276465e = fArr3;
            this.f276466f = fArr4;
            this.f276467g = fArr5;
            this.f276469i = iArr;
            this.f276470j = iArr2;
            this.f276471k = iArr3;
            this.f276468h = i16;
        }
    }

    public View h(int i16, int i17) {
        ViewGroup viewGroup = this.f276484x;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f276481u.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && i17 >= childAt.getTop() && i17 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i16, int i17, int i18, int i19, long j16) {
        float f16;
        float f17;
        float f18;
        float f19;
        int left = this.f276482v.getLeft();
        int top = this.f276482v.getTop();
        int i26 = i16 - left;
        int i27 = i17 - top;
        if (i26 == 0 && i27 == 0) {
            this.f276480t.a();
            p(0);
            return false;
        }
        if (j16 == 0) {
            int i28 = (int) this.f276475o;
            int i29 = (int) this.f276474n;
            int iAbs = Math.abs(i18);
            if (iAbs < i28) {
                i18 = 0;
            } else if (iAbs > i29) {
                i18 = i18 > 0 ? i29 : -i29;
            }
            int i36 = (int) this.f276475o;
            int i37 = (int) this.f276474n;
            int iAbs2 = Math.abs(i19);
            if (iAbs2 < i36) {
                i19 = 0;
            } else if (iAbs2 > i37) {
                i19 = i19 > 0 ? i37 : -i37;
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
            this.f276481u.getClass();
            j16 = (int) ((e(i26, i18, 1) * f26) + (e(i27, i19, 0) * (f18 / f19)));
        }
        this.f276480t.d(left, top, i26, i27, (int) j16);
        p(2);
        return true;
    }

    public final int j(int i16, int i17) {
        ViewGroup viewGroup = this.f276484x;
        int i18 = i16 < viewGroup.getLeft() + this.f276476p ? 1 : 0;
        if (i17 < viewGroup.getTop() + this.f276476p) {
            i18 |= 4;
        }
        if (i16 > viewGroup.getRight() - this.f276476p) {
            i18 |= 2;
        }
        return i17 > viewGroup.getBottom() - this.f276476p ? i18 | 8 : i18;
    }

    public void k(MotionEvent motionEvent) {
        int i16;
        int i17;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f276473m == null) {
            this.f276473m = VelocityTracker.obtain();
        }
        this.f276473m.addMovement(motionEvent);
        b bVar = this.f276481u;
        int i18 = 0;
        if (actionMasked == 0) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x16, (int) y16);
            n(x16, y16, pointerId);
            r(viewH, pointerId);
            if ((this.f276469i[pointerId] & this.f276479s) != 0) {
                bVar.getClass();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f276461a == 1) {
                l();
            }
            a();
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f276461a == 1) {
                    f(0.0f, 0.0f);
                }
                a();
                return;
            }
            if (actionMasked != 5) {
                if (actionMasked != 6) {
                    return;
                }
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                if (this.f276461a == 1 && pointerId2 == this.f276463c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i18 >= pointerCount) {
                            i17 = -1;
                            break;
                        }
                        int pointerId3 = motionEvent.getPointerId(i18);
                        if (pointerId3 != this.f276463c) {
                            View viewH2 = h((int) motionEvent.getX(i18), (int) motionEvent.getY(i18));
                            View view = this.f276482v;
                            if (viewH2 == view && r(view, pointerId3)) {
                                i17 = this.f276463c;
                                break;
                            }
                        }
                        i18++;
                    }
                    if (i17 == -1) {
                        l();
                    }
                }
                d(pointerId2);
                return;
            }
            int pointerId4 = motionEvent.getPointerId(actionIndex);
            float x17 = motionEvent.getX(actionIndex);
            float y17 = motionEvent.getY(actionIndex);
            n(x17, y17, pointerId4);
            if (this.f276461a == 0) {
                r(h((int) x17, (int) y17), pointerId4);
                if ((this.f276469i[pointerId4] & this.f276479s) != 0) {
                    bVar.getClass();
                    return;
                }
                return;
            }
            int i19 = (int) x17;
            int i26 = (int) y17;
            View view2 = this.f276482v;
            if (view2 != null && i19 >= view2.getLeft() && i19 < view2.getRight() && i26 >= view2.getTop() && i26 < view2.getBottom()) {
                i18 = 1;
            }
            if (i18 != 0) {
                r(this.f276482v, pointerId4);
                return;
            }
            return;
        }
        if (this.f276461a != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i18 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i18);
                float x18 = motionEvent.getX(i18);
                float y18 = motionEvent.getY(i18);
                float f16 = x18 - this.f276464d[pointerId5];
                float f17 = y18 - this.f276465e[pointerId5];
                m(f16, f17, pointerId5);
                if (this.f276461a != 1) {
                    View viewH3 = h((int) x18, (int) y18);
                    if (c(viewH3, f16, f17) && r(viewH3, pointerId5)) {
                        break;
                    } else {
                        i18++;
                    }
                } else {
                    break;
                }
            }
            o(motionEvent);
            return;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f276463c);
        if (iFindPointerIndex == -1) {
            m2.j("WxViewDragHelper", "findPointerIndex invalid.", null);
            f(0.0f, 0.0f);
            a();
            return;
        }
        float x19 = motionEvent.getX(iFindPointerIndex);
        float y19 = motionEvent.getY(iFindPointerIndex);
        float[] fArr = this.f276466f;
        int i27 = this.f276463c;
        int i28 = (int) (x19 - fArr[i27]);
        int i29 = (int) (y19 - this.f276467g[i27]);
        int left = this.f276482v.getLeft() + i28;
        int top = this.f276482v.getTop() + i29;
        int left2 = this.f276482v.getLeft();
        int top2 = this.f276482v.getTop();
        if (i28 != 0) {
            View view3 = this.f276482v;
            b3 b3Var = (b3) bVar;
            if (b3Var.f429779d.f198042t) {
                int iMax = Math.max(b3Var.f429776a, left);
                b3Var.f429776a = 0;
                left = Math.min(view3.getWidth(), Math.max(iMax, 0));
            } else {
                b3Var.f429776a = Math.max(b3Var.f429776a, left);
                left = 0;
            }
            this.f276482v.offsetLeftAndRight(left - left2);
        }
        int i36 = left;
        if (i29 != 0) {
            bVar.getClass();
            this.f276482v.offsetTopAndBottom(0 - top2);
            i16 = 0;
        } else {
            i16 = top;
        }
        if (i28 != 0 || i29 != 0) {
            this.f276481u.a(this.f276482v, i36, i16, i36 - left2, i16 - top2);
        }
        o(motionEvent);
    }

    public final void l() {
        this.f276473m.computeCurrentVelocity(1000, this.f276474n);
        float xVelocity = this.f276473m.getXVelocity(this.f276463c);
        float f16 = this.f276475o;
        float f17 = this.f276474n;
        float fAbs = Math.abs(xVelocity);
        float f18 = 0.0f;
        if (fAbs < f16) {
            xVelocity = 0.0f;
        } else if (fAbs > f17) {
            xVelocity = xVelocity > 0.0f ? f17 : -f17;
        }
        float yVelocity = this.f276473m.getYVelocity(this.f276463c);
        float f19 = this.f276475o;
        float f26 = this.f276474n;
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
        f(xVelocity, f18);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v6, types: [y45.t2] */
    /* JADX WARN: Type inference failed for: r4v3, types: [y45.v2] */
    public final void m(float f16, float f17, int i16) {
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
            int[] iArr = this.f276470j;
            iArr[i16] = iArr[i16] | r06;
            SwipeBackLayout swipeBackLayout = ((b3) this.f276481u).f429779d;
            ?? r46 = swipeBackLayout.f198047y;
            if (r46 != 0) {
                r46.c(r06, i16);
            }
            ?? r36 = swipeBackLayout.A;
            if (r36 != 0) {
                r36.a(r06);
            }
        }
    }

    public final void n(float f16, float f17, int i16) {
        g(i16);
        float[] fArr = this.f276464d;
        this.f276466f[i16] = f16;
        fArr[i16] = f16;
        float[] fArr2 = this.f276465e;
        this.f276467g[i16] = f17;
        fArr2[i16] = f17;
        this.f276469i[i16] = j((int) f16, (int) f17);
        this.f276472l |= 1 << i16;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i16 = 0; i16 < pointerCount; i16++) {
            int pointerId = motionEvent.getPointerId(i16);
            float x16 = motionEvent.getX(i16);
            float y16 = motionEvent.getY(i16);
            this.f276466f[pointerId] = x16;
            this.f276467g[pointerId] = y16;
        }
    }

    public void p(int i16) {
        if (this.f276461a != i16) {
            this.f276461a = i16;
            b3 b3Var = (b3) this.f276481u;
            Integer numValueOf = Integer.valueOf(i16);
            SwipeBackLayout swipeBackLayout = b3Var.f429779d;
            m2.j("MicroMsg.SwipeBackLayout", "ashutest::onViewDragStateChanged state %d, requestedTranslucent %B fastRelease %B", numValueOf, Boolean.valueOf(swipeBackLayout.f198041s), Boolean.valueOf(swipeBackLayout.f198045w));
            b3Var.f429778c = i16;
            if (1 == i16) {
                m2.j("MicroMsg.SwipeBackLayout", "ashutest:: on drag", null);
                if ((swipeBackLayout.getContext() instanceof Activity) && swipeBackLayout.f198048z == null) {
                    swipeBackLayout.f198048z = ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().getBackground();
                    if (swipeBackLayout.G) {
                        ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().setBackgroundResource(R.color.a9e);
                    }
                }
                u2 u2Var = swipeBackLayout.H;
                if (u2Var != null) {
                    u2Var.onDrag();
                }
                swipeBackLayout.f198043u = false;
                if (swipeBackLayout.f198042t) {
                    p2.b(0.0f);
                }
            }
            if (i16 == 0 && !swipeBackLayout.f198045w) {
                m2.j("MicroMsg.SwipeBackLayout", "ashutest:: on cancel", null);
                if (swipeBackLayout.H != null) {
                    if ((swipeBackLayout.getContext() instanceof Activity) && swipeBackLayout.f198048z != null) {
                        if (swipeBackLayout.G) {
                            ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().setBackground(swipeBackLayout.f198048z);
                        }
                        swipeBackLayout.f198048z = null;
                    }
                    swipeBackLayout.H.onCancel();
                }
                p2.b(1.0f);
            }
            if (1 == i16 && swipeBackLayout.f198040r && (swipeBackLayout.getContext() instanceof Activity) && !swipeBackLayout.f198042t && !swipeBackLayout.f198041s) {
                m2.j("MicroMsg.SwipeBackLayout", "ashutest:: match dragging", null);
                swipeBackLayout.f198041s = true;
                tw4.f.c((Activity) swipeBackLayout.getContext(), b3Var);
            }
            if (2 == i16) {
                m2.j("MicroMsg.SwipeBackLayout", "ashutest:: notify settle, mReleasedLeft %d", Integer.valueOf(b3Var.f429777b));
                int i17 = b3Var.f429777b;
                p2.a(i17 > 0, i17, !swipeBackLayout.B);
            }
            if (i16 == 0) {
                this.f276482v = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j25.c.q(android.view.MotionEvent):boolean");
    }

    public boolean r(View view, int i16) {
        if (view == this.f276482v && this.f276463c == i16) {
            return true;
        }
        if (view != null) {
            b bVar = this.f276481u;
            c cVar = ((b3) bVar).f429779d.f198035m;
            if (((cVar.f276472l & (1 << i16)) != 0) && (cVar.f276469i[i16] & 1) != 0) {
                this.f276463c = i16;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = this.f276484x;
                if (parent != viewGroup) {
                    throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
                }
                this.f276482v = view;
                this.f276463c = i16;
                bVar.getClass();
                p(1);
                return true;
            }
        }
        return false;
    }
}
