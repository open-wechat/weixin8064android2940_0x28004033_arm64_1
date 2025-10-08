package j93;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import oh5.f0;
import r93.e0;

/* loaded from: classes9.dex */
public class e extends FrameLayout {
    public static final int P = lk.a(a3.f181960a, 36);
    public static final int Q;
    public static final float[] R;
    public boolean A;
    public float B;
    public boolean C;
    public View D;
    public int E;
    public int F;
    public View G;
    public View H;
    public int I;

    /* renamed from: J */
    public int f278658J;
    public float K;
    public int L;
    public int M;
    public c N;

    /* renamed from: d */
    public w83.d f278659d;

    /* renamed from: e */
    public boolean f278660e;

    /* renamed from: f */
    public boolean f278661f;

    /* renamed from: g */
    public boolean f278662g;

    /* renamed from: h */
    public Vibrator f278663h;

    /* renamed from: i */
    public View.OnClickListener f278664i;

    /* renamed from: m */
    public final CopyOnWriteArrayList f278665m;

    /* renamed from: n */
    public int f278666n;

    /* renamed from: o */
    public int f278667o;

    /* renamed from: p */
    public boolean f278668p;

    /* renamed from: q */
    public boolean f278669q;

    /* renamed from: r */
    public final boolean f278670r;

    /* renamed from: s */
    public int f278671s;

    /* renamed from: t */
    public final Paint f278672t;

    /* renamed from: u */
    public final Path f278673u;

    /* renamed from: v */
    public float f278674v;

    /* renamed from: w */
    public float f278675w;

    /* renamed from: x */
    public float f278676x;

    /* renamed from: y */
    public float f278677y;

    /* renamed from: z */
    public final Rect f278678z;

    static {
        int iA = lk.a(a3.f181960a, 16);
        Q = iA;
        float f16 = iA;
        R = new float[]{f16, f16, 0.0f, 0.0f, 0.0f, 0.0f, f16, f16};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        o.g(context, "context");
        this.f278660e = true;
        this.f278665m = new CopyOnWriteArrayList();
        this.f278666n = 1;
        this.f278667o = 1;
        this.f278669q = false;
        this.f278670r = true;
        this.f278671s = (int) 2566914048L;
        this.f278672t = new Paint();
        this.f278673u = new Path();
        this.f278678z = new Rect();
        this.A = true;
        this.E = -1;
        this.F = -1;
        this.K = 1.0f;
        this.L = -1;
        this.M = -1;
        this.N = c.f278652e;
    }

    public static final void a(e eVar, int i16) {
        eVar.getClass();
        eVar.setPanelStateInternal(c.f278655h);
        float fE = eVar.e(i16);
        eVar.B = fE;
        if (eVar.f278666n == 1) {
            if (fE <= 0.1f) {
                eVar.f278661f = false;
            }
            if (!eVar.f278661f) {
                if ((eVar.getWidth() - eVar.F) * eVar.B > eVar.getWidth() * 0.25f) {
                    Vibrator vibrator = eVar.f278663h;
                    if (vibrator != null) {
                        vibrator.vibrate(10L);
                    }
                    eVar.f278661f = true;
                    synchronized (eVar.f278665m) {
                        Iterator it = eVar.f278665m.iterator();
                        while (it.hasNext()) {
                            ((MultiTaskUIC) ((b) it.next())).getClass();
                        }
                    }
                }
            }
        }
        eVar.c();
        View view = eVar.D;
        synchronized (eVar.f278665m) {
            Iterator it5 = eVar.f278665m.iterator();
            while (it5.hasNext()) {
                ((MultiTaskUIC) ((b) it5.next())).U3(view, eVar.B);
            }
        }
    }

    private final c getPanelState() {
        return this.N;
    }

    public final void setPanelStateInternal(c newState) {
        c previousState = this.N;
        if (previousState == newState) {
            return;
        }
        this.N = newState;
        if (newState == c.f278651d) {
            this.f278666n = 0;
            m2.j("MicroMsg.MultiTaskViewGroup", "setPanelStateInternal, EXPANDED!", null);
        } else if (newState == c.f278652e) {
            this.f278666n = 1;
            m2.j("MicroMsg.MultiTaskViewGroup", "setPanelStateInternal, COLLAPSED!", null);
        }
        int i16 = this.f278666n;
        if (i16 != this.f278667o) {
            this.f278667o = i16;
            synchronized (this.f278665m) {
                Iterator it = this.f278665m.iterator();
                while (it.hasNext()) {
                    ((MultiTaskUIC) ((b) it.next())).T3(this, i16);
                }
            }
        }
        o.g(previousState, "previousState");
        o.g(newState, "newState");
        synchronized (this.f278665m) {
            Iterator it5 = this.f278665m.iterator();
            while (it5.hasNext()) {
                ((MultiTaskUIC) ((b) it5.next())).V3(this, previousState, newState);
            }
        }
        sendAccessibilityEvent(32);
    }

    public final void c() {
        if (this.M > 0) {
            int currentParallaxOffset = getCurrentParallaxOffset();
            WeakHashMap weakHashMap = o1.f235921a;
            this.H.setTranslationX(currentParallaxOffset);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        View view;
        View view2;
        w83.d dVar = this.f278659d;
        if (dVar != null) {
            if (dVar != null) {
                Boolean bool = Boolean.TRUE;
                if (dVar.f389814a == 2) {
                    OverScroller overScroller = dVar.f389830q;
                    boolean zComputeScrollOffset = overScroller.computeScrollOffset();
                    int currX = overScroller.getCurrX();
                    int currY = overScroller.getCurrY();
                    View view3 = dVar.f389832s;
                    int left = currX - (view3 != null ? view3.getLeft() : 0);
                    View view4 = dVar.f389832s;
                    int top = currY - (view4 != null ? view4.getTop() : 0);
                    if (left != 0 && (view2 = dVar.f389832s) != null) {
                        view2.offsetLeftAndRight(left);
                    }
                    if (top != 0 && (view = dVar.f389832s) != null) {
                        view.offsetTopAndBottom(top);
                    }
                    if (left != 0 || top != 0) {
                        dVar.f389831r.e(dVar.f389832s, currX, currY, left, top);
                    }
                    if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                        overScroller.abortAnimation();
                        zComputeScrollOffset = overScroller.isFinished();
                    }
                    if (!zComputeScrollOffset) {
                        dVar.f389834u.post(dVar.f389836w);
                    }
                }
                zB = o.b(bool, Boolean.valueOf(dVar.f389814a == 2));
            }
            if (zB) {
                if (isEnabled()) {
                    WeakHashMap weakHashMap = o1.f235921a;
                    x0.k(this);
                } else {
                    w83.d dVar2 = this.f278659d;
                    if (dVar2 != null) {
                        dVar2.a();
                    }
                }
            }
        }
    }

    public final int d(float f16) {
        View view = this.D;
        int i16 = (int) (f16 * this.I);
        return this.f278668p ? ((getMeasuredWidth() - getPaddingRight()) - (this.F + this.f278658J)) - i16 : (getPaddingLeft() - (view != null ? view.getMeasuredWidth() : 0)) + this.F + this.f278658J + i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x001e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.o.g(r5, r0)
            int r0 = r5.getActionMasked()
            boolean r1 = r4.f278660e
            if (r1 != 0) goto L1e
            w83.d r1 = r4.f278659d
            if (r1 == 0) goto L1b
            android.widget.OverScroller r1 = r1.f389830q
            boolean r1 = r1.isFinished()
            r2 = 1
            if (r1 != r2) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 != 0) goto L24
        L1e:
            boolean r1 = r4.C
            if (r1 == 0) goto L30
            if (r0 == 0) goto L30
        L24:
            w83.d r0 = r4.f278659d
            if (r0 == 0) goto L2b
            r0.a()
        L2b:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        L30:
            float r1 = r5.getX()
            float r2 = r5.getY()
            if (r0 == 0) goto L60
            r3 = 2
            if (r0 == r3) goto L3e
            goto L64
        L3e:
            float r0 = r4.f278674v
            float r0 = r1 - r0
            float r3 = r4.f278675w
            float r3 = r2 - r3
            r4.f278674v = r1
            r4.f278675w = r2
            float r1 = java.lang.Math.abs(r3)
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5b
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        L5b:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        L60:
            r4.f278674v = r1
            r4.f278675w = r2
        L64:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j93.e.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x015a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean drawChild(android.graphics.Canvas r11, android.view.View r12, long r13) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j93.e.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final float e(int i16) {
        int iD = d(0.0f);
        return (this.f278668p ? iD - i16 : i16 - iD) / this.I;
    }

    public boolean f() {
        return getPanelState() == c.f278653f;
    }

    public boolean g(View view, int i16, int i17) {
        int i18;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i19 = iArr2[0] + i16;
        int i26 = iArr2[1] + i17;
        int i27 = iArr[0];
        return i19 >= i27 && i19 < i27 + view.getWidth() && i26 >= (i18 = iArr[1]) && i26 < i18 + view.getHeight();
    }

    public boolean getCanSlide() {
        return this.f278660e;
    }

    public int getCurItem() {
        return this.f278666n;
    }

    public int getCurrentParallaxOffset() {
        int iMax = (int) (this.M * Math.max(this.B, 0.0f));
        return this.f278668p ? -iMax : iMax;
    }

    public final w83.d getMDragHelper() {
        return this.f278659d;
    }

    public int getPanelWidth() {
        return this.E;
    }

    public int getShadowWidth() {
        return this.L;
    }

    public void h() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 4) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout", "setAllChildrenVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout", "setAllChildrenVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public void i(int i16, boolean z16) {
        this.K = 1.0f;
        this.f278662g = false;
        if (i16 == 0) {
            if (z16) {
                j(c.f278651d, false);
            } else {
                j(c.f278651d, true);
            }
        } else if (z16) {
            j(c.f278652e, false);
        } else {
            j(c.f278652e, true);
        }
        if (z16) {
            return;
        }
        this.f278666n = i16;
    }

    public void j(c cVar, boolean z16) {
        c cVar2;
        if (!((cVar == null || cVar == c.f278655h) ? false : true)) {
            throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.".toString());
        }
        if (isEnabled()) {
            if ((!this.A && this.D == null) || cVar == (cVar2 = this.N) || cVar2 == c.f278655h) {
                return;
            }
            w83.d dVar = this.f278659d;
            if ((dVar != null && dVar.f389814a == 2) && dVar != null) {
                dVar.a();
            }
            if (this.A) {
                setPanelStateInternal(cVar);
                return;
            }
            if (this.N == c.f278654g) {
                View view = this.D;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout", "setPanelState", "(Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout$PanelState;JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout", "setPanelState", "(Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout$PanelState;JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                requestLayout();
            }
            int iOrdinal = cVar.ordinal();
            if (iOrdinal == 0) {
                k(1.0f, 0, 0L, z16);
                return;
            }
            if (iOrdinal == 1) {
                k(0.0f, 0, 250L, z16);
            } else if (iOrdinal == 2) {
                k(this.K, 0, 0L, z16);
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                k(e(d(0.0f) + (this.f278668p ? this.F + this.f278658J : -(this.F + this.f278658J))), 0, 0L, z16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(float r10, int r11, long r12, boolean r14) {
        /*
            r9 = this;
            boolean r11 = r9.isEnabled()
            r0 = 0
            if (r11 == 0) goto L3c
            android.view.View r11 = r9.D
            if (r11 != 0) goto Lc
            goto L3c
        Lc:
            int r2 = r9.d(r10)
            w83.d r1 = r9.f278659d
            r10 = 1
            if (r1 == 0) goto L30
            android.view.View r11 = r9.D
            if (r11 == 0) goto L1e
            int r3 = r11.getTop()
            goto L1f
        L1e:
            r3 = r0
        L1f:
            r1.f389832s = r11
            r11 = -1
            r1.f389816c = r11
            r4 = 0
            r5 = 0
            r6 = r12
            r8 = r14
            boolean r11 = r1.i(r2, r3, r4, r5, r6, r8)
            if (r11 != r10) goto L30
            r11 = r10
            goto L31
        L30:
            r11 = r0
        L31:
            if (r11 == 0) goto L3c
            r9.h()
            java.util.WeakHashMap r11 = g4.o1.f235921a
            g4.x0.k(r9)
            return r10
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j93.e.k(float, int, long, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [oh5.f0] */
    public void l() {
        int bottom;
        int i16;
        int i17;
        int i18;
        int left;
        int right;
        int top;
        if (getChildCount() == 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        View view = this.D;
        if (view != null) {
            background = view != null ? view.getBackground() : null;
            if (background != null && background.getOpacity() == -1) {
                left = view.getLeft();
                right = view.getRight();
                top = view.getTop();
                bottom = view.getBottom();
            } else {
                bottom = 0;
                left = 0;
                right = 0;
                top = 0;
            }
            int i19 = right;
            i16 = left;
            background = f0.f319900a;
            i18 = top;
            i17 = i19;
        } else {
            bottom = 0;
            i16 = 0;
            i17 = 0;
            i18 = 0;
        }
        if (background == null) {
            bottom = 0;
            i16 = 0;
            i17 = 0;
            i18 = 0;
        }
        View childAt = getChildAt(0);
        int i26 = (Math.max(paddingLeft, childAt.getLeft()) < i16 || Math.max(paddingTop, childAt.getTop()) < i18 || Math.min(width, childAt.getRight()) > i17 || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i26));
        Collections.reverse(arrayList);
        ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout", "updateObscuredViewVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(childAt, "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout", "updateObscuredViewVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00b1  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j93.e.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        float fE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.A) {
            int iOrdinal = this.N.ordinal();
            if (iOrdinal == 0) {
                fE = 1.0f;
            } else if (iOrdinal != 2) {
                fE = 0.0f;
                if (iOrdinal == 3) {
                    fE = e(d(0.0f) + (this.f278668p ? this.F + this.f278658J : -(this.F + this.f278658J)));
                }
            } else {
                fE = this.K;
            }
            this.B = fE;
        }
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (childAt.getVisibility() != 8 || (i26 != 0 && !this.A)) {
                int measuredWidth = childAt.getMeasuredWidth();
                int iD = o.b(childAt, this.D) ? d(this.B) : paddingLeft;
                int i27 = layoutParams2.topMargin + paddingTop;
                childAt.layout(iD, i27, measuredWidth + iD, childAt.getMeasuredHeight() + i27);
            }
        }
        if (this.A) {
            l();
        }
        c();
        this.A = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int iMakeMeasureSpec;
        View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        this.H = getChildAt(0);
        View childAt = getChildAt(1);
        this.D = childAt;
        if (this.G == null) {
            setDragView(childAt);
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (childAt2.getVisibility() != 8 || i18 != 0) {
                int i19 = (paddingTop - layoutParams2.topMargin) - layoutParams2.bottomMargin;
                int i26 = o.b(childAt2, this.H) ? ((this.f278669q || this.N == c.f278654g) ? paddingLeft : paddingLeft - this.E) - (layoutParams2.leftMargin + layoutParams2.rightMargin) : o.b(childAt2, this.D) ? (paddingLeft - layoutParams2.leftMargin) + this.f278658J : paddingLeft;
                int i27 = layoutParams2.height;
                int iMakeMeasureSpec2 = i27 != -2 ? i27 != -1 ? View.MeasureSpec.makeMeasureSpec(i27, 1073741824) : View.MeasureSpec.makeMeasureSpec(i19, 1073741824) : View.MeasureSpec.makeMeasureSpec(i19, Integer.MIN_VALUE);
                int i28 = layoutParams2.width;
                if (i28 == -2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i26, Integer.MIN_VALUE);
                } else {
                    if (i28 != -1) {
                        i26 = i28;
                    }
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i26, 1073741824);
                }
                childAt2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                if (o.b(childAt2, this.D)) {
                    int measuredWidth = childAt2.getMeasuredWidth() - (this.F + this.f278658J);
                    this.I = measuredWidth;
                    this.M = measuredWidth;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        h93.h hVarA;
        super.onSizeChanged(i16, i17, i18, i19);
        if (i17 == i19 && i16 == i18) {
            return;
        }
        this.A = true;
        synchronized (this.f278665m) {
            Iterator it = this.f278665m.iterator();
            while (it.hasNext()) {
                MultiTaskUIC multiTaskUIC = (MultiTaskUIC) ((b) it.next());
                multiTaskUIC.getClass();
                MultiTaskUIC.C.a(i16, i17);
                q93.i iVar = multiTaskUIC.f141775f;
                if (iVar != null && (hVarA = iVar.a(0, "MultiTaskForMinusScreen")) != null) {
                    ((e0) hVarA).Q3();
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        if (!this.f278660e) {
            w83.d dVar = this.f278659d;
            if (dVar != null && dVar.f389830q.isFinished()) {
                w83.d dVar2 = this.f278659d;
                if (dVar2 != null) {
                    dVar2.a();
                }
                return super.onTouchEvent(ev5);
            }
        }
        try {
            int actionMasked = ev5.getActionMasked();
            if (actionMasked == 1 || actionMasked == 3) {
                float x16 = ev5.getX();
                float y16 = ev5.getY();
                float fAbs = Math.abs(x16 - this.f278676x);
                float fAbs2 = Math.abs(y16 - this.f278677y);
                w83.d dVar3 = this.f278659d;
                float scaledTouchSlop = dVar3 != null ? dVar3.f389815b : ViewConfiguration.get(getContext()).getScaledTouchSlop();
                if (fAbs2 <= scaledTouchSlop && fAbs <= scaledTouchSlop && this.f278666n == 0 && this.B > 0.0f && g(this.H, (int) this.f278676x, (int) this.f278677y) && this.f278664i != null && getPanelState() != c.f278655h) {
                    View.OnClickListener onClickListener = this.f278664i;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    return true;
                }
                if (fAbs2 <= scaledTouchSlop && fAbs <= scaledTouchSlop && this.B > 0.0f && this.N == c.f278653f) {
                    View.OnClickListener onClickListener2 = this.f278664i;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(this);
                    }
                    return true;
                }
            }
            w83.d dVar4 = this.f278659d;
            if (dVar4 != null) {
                dVar4.j(ev5);
            }
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.MultiTaskViewGroup", e16, "get a Exception", new Object[0]);
            return false;
        }
    }

    public void setAnchorPoint(float f16) {
        this.K = f16;
        this.f278662g = true;
    }

    public void setCanSlide(boolean z16) {
        this.f278660e = z16;
    }

    public void setCoveredFadeColor(int i16) {
        this.f278671s = i16;
        requestLayout();
    }

    public void setDragView(View view) {
        this.G = view;
    }

    public void setExtraSlideRange(int i16) {
        this.f278658J = i16;
    }

    public void setFadeOnClickListener(View.OnClickListener listener) {
        o.g(listener, "listener");
        this.f278664i = listener;
    }

    public final void setMDragHelper(w83.d dVar) {
        this.f278659d = dVar;
    }

    public void setNeedAnchor(boolean z16) {
        this.f278662g = z16;
    }

    public void setOverlayed(boolean z16) {
        this.f278669q = z16;
    }

    public void setPanelExpose(int i16) {
        this.F = i16;
    }

    public void setPanelWidth(int i16) {
        if (getPanelWidth() == i16) {
            return;
        }
        this.E = i16;
        if (!this.A) {
            requestLayout();
        }
        if (getPanelState() == c.f278652e) {
            k(0.0f, 0, 0L, false);
            invalidate();
        }
    }

    public void setParallaxOffset(int i16) {
        this.M = i16;
        if (this.A) {
            return;
        }
        requestLayout();
    }

    public void setShadowWidth(int i16) {
        this.L = i16;
        if (this.A) {
            return;
        }
        invalidate();
    }

    public void setSlideLeft(boolean z16) {
        this.f278668p = z16;
    }
}
