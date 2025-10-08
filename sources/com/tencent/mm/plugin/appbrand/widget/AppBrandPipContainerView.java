package com.tencent.mm.plugin.appbrand.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.fd;
import com.tencent.mm.plugin.appbrand.ui.gd;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class AppBrandPipContainerView extends FrameLayout {
    public View A;
    public View B;
    public ViewGroup C;
    public View D;
    public View E;
    public View F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public gd f85731J;

    /* renamed from: d */
    public Integer f85732d;

    /* renamed from: e */
    public int f85733e;

    /* renamed from: f */
    public int f85734f;

    /* renamed from: g */
    public Point f85735g;

    /* renamed from: h */
    public Point f85736h;

    /* renamed from: i */
    public boolean f85737i;

    /* renamed from: m */
    public final PointF f85738m;

    /* renamed from: n */
    public final PointF f85739n;

    /* renamed from: o */
    public float f85740o;

    /* renamed from: p */
    public boolean f85741p;

    /* renamed from: q */
    public boolean f85742q;

    /* renamed from: r */
    public int f85743r;

    /* renamed from: s */
    public int f85744s;

    /* renamed from: t */
    public Runnable f85745t;

    /* renamed from: u */
    public Set f85746u;

    /* renamed from: v */
    public int f85747v;

    /* renamed from: w */
    public Float f85748w;

    /* renamed from: x */
    public final ViewOutlineProvider f85749x;

    /* renamed from: y */
    public ValueAnimator f85750y;

    /* renamed from: z */
    public ViewGroup f85751z;
    public static final int K = is4.a.b(a3.f181960a, 196);
    public static final int L = is4.a.b(a3.f181960a, 119);
    public static final int M = is4.a.b(a3.f181960a, 176);
    public static final int N = is4.a.b(a3.f181960a, 99);
    public static final int P = is4.a.b(a3.f181960a, 119);
    public static final int Q = is4.a.b(a3.f181960a, 196);
    public static final int R = is4.a.b(a3.f181960a, 99);
    public static final int S = is4.a.b(a3.f181960a, 176);
    public static final int T = is4.a.b(a3.f181960a, 32);
    public static final int U = is4.a.b(a3.f181960a, 56);
    public static final int V = is4.a.b(a3.f181960a, 52);
    public static final int W = is4.a.b(a3.f181960a, 6);

    /* renamed from: p0 */
    public static final int f85722p0 = is4.a.b(a3.f181960a, 80);

    /* renamed from: x0 */
    public static final int f85729x0 = is4.a.b(a3.f181960a, 52);

    /* renamed from: y0 */
    public static final int f85730y0 = is4.a.b(a3.f181960a, 8);

    /* renamed from: l1 */
    public static final int f85721l1 = is4.a.b(a3.f181960a, 10);

    /* renamed from: p1 */
    public static final int f85723p1 = is4.a.b(a3.f181960a, 12);

    /* renamed from: q1 */
    public static final int f85724q1 = is4.a.b(a3.f181960a, 1);

    /* renamed from: r1 */
    public static final int f85725r1 = is4.a.b(a3.f181960a, 10);

    /* renamed from: s1 */
    public static final int f85726s1 = is4.a.b(a3.f181960a, 2);

    /* renamed from: t1 */
    public static final int f85727t1 = is4.a.b(a3.f181960a, 1);

    /* renamed from: u1 */
    public static final Point f85728u1 = new Point();

    public AppBrandPipContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getMarginBottom() {
        return 1 == this.f85734f ? f85729x0 : V;
    }

    private int getMarginHorizontal() {
        return 1 == this.f85734f ? W : T;
    }

    private int getMarginTopDefault() {
        return 1 == this.f85734f ? f85722p0 : U;
    }

    private int getMinX() {
        return getMarginHorizontal();
    }

    private int getMinY() {
        Integer num = this.f85732d;
        return num != null ? num.intValue() : getMarginTopDefault();
    }

    private int getTargetPositionXWhenOrientationChanged() {
        return !this.f85741p ? g(getWidth()) : getMinX();
    }

    public void a(m mVar) {
        if (this.f85746u == null) {
            this.f85746u = new HashSet();
        }
        this.f85746u.add(mVar);
    }

    public final boolean b(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        PointF pointF = this.f85738m;
        return Math.abs(rawX - pointF.x) > ((float) this.f85733e) || Math.abs(motionEvent.getRawY() - pointF.y) > ((float) this.f85733e);
    }

    public void c() {
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "disableTouch", null);
        View view = this.A;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "disableTouch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "disableTouch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.G = false;
    }

    public final void d(int i16, int i17) {
        Set set = this.f85746u;
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a(i16, i17);
        }
    }

    public void e(boolean z16) {
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "enableShadow, isEnabled: " + z16, null);
        this.I = z16;
        if (!z16) {
            View view = this.E;
            int i16 = gd.f84516j;
            view.setLayerType(1, null);
            WeakHashMap weakHashMap = o1.f235921a;
            x0.q(view, null);
            return;
        }
        if (this.f85731J != null) {
            m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "enableShadow, setShadowDrawable", null);
            View view2 = this.E;
            gd gdVar = this.f85731J;
            int i17 = gd.f84516j;
            view2.setLayerType(1, null);
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.q(view2, gdVar);
        }
    }

    public void f(boolean z16) {
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "enableTouch", null);
        View view = this.A;
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "enableTouch", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "enableTouch", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.G = true;
    }

    public final int g(int i16) {
        int i17 = this.f85735g.x;
        int marginHorizontal = getMarginHorizontal();
        int i18 = (i17 - i16) - marginHorizontal;
        return i18 < 0 ? (this.f85736h.x - i16) - marginHorizontal : i18;
    }

    public int getStablePosX() {
        return this.f85743r;
    }

    public int getStablePosY() {
        return this.f85744s;
    }

    public final int h(int i16) {
        int i17 = this.f85735g.y;
        int marginBottom = getMarginBottom();
        int i18 = (i17 - i16) - marginBottom;
        if (i18 >= 0) {
            return i18;
        }
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "getMaxY mParentViewSize.y:%d, mScreenSize.y:%d", Integer.valueOf(this.f85735g.y), Integer.valueOf(this.f85736h.y));
        return (this.f85736h.y - i16) - marginBottom;
    }

    public final int i(MotionEvent motionEvent) {
        int i16 = this.f85735g.x;
        if (i16 <= 0) {
            i16 = this.f85736h.x;
            m2.s("MicroMsg.AppBrand.AppBrandPipContainerView", "getMotionEventNewPositionX, mParentViewSize: " + this.f85735g + ", mScreenSize: " + this.f85736h, null);
        }
        return (int) Math.max(Math.min((this.f85739n.x + motionEvent.getRawX()) - this.f85738m.x, i16 - getWidth()), 0.0f);
    }

    public final int j(MotionEvent motionEvent) {
        int i16 = this.f85735g.y;
        if (i16 <= 0) {
            i16 = this.f85736h.y;
            m2.s("MicroMsg.AppBrand.AppBrandPipContainerView", "getMotionEventNewPositionY, mParentViewSize: " + this.f85735g + ", mScreenSize: " + this.f85736h, null);
        }
        return (int) Math.max(Math.min((this.f85739n.y + motionEvent.getRawY()) - this.f85738m.y, i16 - getHeight()), 0.0f);
    }

    public final int k(int i16, int i17) {
        int minX = getMinX();
        int i18 = this.f85735g.x;
        if (i18 <= 0) {
            i18 = this.f85736h.x;
            m2.s("MicroMsg.AppBrand.AppBrandPipContainerView", "isPositionLeft, mParentViewSize: " + this.f85735g + ", mScreenSize: " + this.f85736h, null);
        }
        boolean z16 = i16 + (i17 / 2) <= i18 / 2;
        this.f85741p = z16;
        return !z16 ? g(i17) : minX;
    }

    public void l() {
        this.C.setVisibility(4);
        View view = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "hidePlayProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "hidePlayProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f85748w = null;
    }

    public void m(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f85747v = i16;
        Float f16 = this.f85748w;
        if (f16 != null) {
            q(f16.floatValue());
        }
        this.E.setPadding(i17, i18, i17, i19);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F.getLayoutParams();
        layoutParams.leftMargin = i17;
        layoutParams.rightMargin = i17;
        layoutParams.topMargin = i18;
        layoutParams.bottomMargin = i19;
        this.F.setLayoutParams(layoutParams);
        fd fdVar = new fd();
        fdVar.f84489a = i26;
        fdVar.f84490b = Color.parseColor("#4C000000");
        fdVar.f84491c = i27;
        fdVar.f84492d = 0;
        fdVar.f84493e = i28;
        gd gdVar = new gd(1, fdVar.f84494f, fdVar.f84489a, fdVar.f84490b, fdVar.f84491c, fdVar.f84492d, fdVar.f84493e, null);
        if (!this.I) {
            this.f85731J = gdVar;
            return;
        }
        View view = this.E;
        view.setLayerType(1, null);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(view, gdVar);
    }

    public void n(int i16, Configuration configuration) {
        View view;
        this.f85732d = Integer.valueOf(i16 - f85730y0);
        if (configuration == null || (view = (View) getParent()) == null) {
            return;
        }
        this.f85735g = new Point(view.getWidth(), view.getHeight());
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "adjustOnConfigurationChanged, mParentViewSize: " + this.f85735g, null);
        Context context = getContext();
        Point point = new Point();
        if (context != null) {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        }
        this.f85736h = point;
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "adjustOnConfigurationChanged, mScreenSize: " + this.f85736h, null);
        if (this.f85734f == configuration.orientation || getVisibility() != 0) {
            return;
        }
        this.f85734f = configuration.orientation;
        int minX = getMinX();
        int iG = g(getWidth());
        int minY = getMinY();
        int iH = h(getHeight());
        float x16 = getX();
        float f16 = minY;
        float f17 = (this.f85740o * (iH - minY)) + f16;
        int iMax = (int) Math.max(Math.min(x16, iG), minX);
        int iMax2 = (int) Math.max(Math.min(f17, iH), f16);
        int targetPositionXWhenOrientationChanged = getTargetPositionXWhenOrientationChanged();
        int height = getHeight();
        int minY2 = getMinY();
        if (iMax2 >= minY2 && iMax2 <= (minY2 = h(height))) {
            minY2 = iMax2;
        }
        r(iMax, iMax2, targetPositionXWhenOrientationChanged, minY2);
    }

    public void o(int i16, int i17) {
        int minY = getMinY();
        if (i16 < minY) {
            i16 = minY;
        } else {
            int iH = h(i17);
            if (i16 > iH) {
                i16 = iH;
            }
        }
        this.f85744s = i16;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        View view = (View) getParent();
        if (view == null) {
            m2.s("MicroMsg.AppBrand.AppBrandPipContainerView", "onLayout, null == parentView", null);
            return;
        }
        if (f85728u1 == this.f85735g) {
            this.f85735g = new Point(view.getWidth(), view.getHeight());
            m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "onLayout, mParentViewSize: " + this.f85735g, null);
            if (this.f85745t == null) {
                s(getY(), true);
                return;
            }
            m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "mPendingInitPos run", null);
            this.f85745t.run();
            this.f85745t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x004c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            boolean r0 = r8.G
            r1 = 1
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r9.getAction()
            java.lang.String r2 = "MicroMsg.AppBrand.AppBrandPipContainerView"
            r3 = 0
            r4 = 0
            if (r0 == 0) goto Lae
            if (r0 == r1) goto L4c
            r5 = 2
            if (r0 == r5) goto L1a
            r5 = 3
            if (r0 == r5) goto L4c
            goto Lea
        L1a:
            boolean r0 = r8.f85737i
            if (r0 != 0) goto L26
            boolean r0 = r8.b(r9)
            if (r0 == 0) goto L26
            r8.f85737i = r1
        L26:
            boolean r0 = r8.f85737i
            if (r0 == 0) goto Lea
            int r0 = r8.i(r9)
            float r0 = (float) r0
            int r1 = r8.j(r9)
            float r1 = (float) r1
            float r2 = r8.getX()
            float r3 = r8.getX()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L44
            int r2 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r2 == 0) goto Lea
        L44:
            r8.setX(r0)
            r8.setY(r1)
            goto Lea
        L4c:
            boolean r0 = r8.f85737i
            if (r0 != 0) goto L58
            boolean r0 = r8.b(r9)
            if (r0 != 0) goto L58
            goto Lea
        L58:
            boolean r0 = r8.f85737i
            if (r0 == 0) goto L5e
            r8.f85737i = r4
        L5e:
            int r0 = r8.i(r9)
            int r4 = r8.getWidth()
            int r9 = r8.j(r9)
            int r5 = r8.getHeight()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "onTouchEvent, startPositionX: "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r7 = ", width: "
            r6.append(r7)
            r6.append(r4)
            java.lang.String r7 = ", startPositionY: "
            r6.append(r7)
            r6.append(r9)
            java.lang.String r7 = ", height: "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r3)
            int r2 = r8.k(r0, r4)
            int r3 = r8.getMinY()
            if (r9 >= r3) goto La2
            goto Laa
        La2:
            int r3 = r8.h(r5)
            if (r9 <= r3) goto La9
            goto Laa
        La9:
            r3 = r9
        Laa:
            r8.r(r0, r9, r2, r3)
            return r1
        Lae:
            r8.f85737i = r4
            android.graphics.PointF r0 = r8.f85738m
            float r1 = r9.getRawX()
            r0.x = r1
            float r1 = r9.getRawY()
            r0.y = r1
            android.graphics.PointF r1 = r8.f85739n
            float r4 = r8.getX()
            int r4 = (int) r4
            float r4 = (float) r4
            r1.x = r4
            float r4 = r8.getY()
            int r4 = (int) r4
            float r4 = (float) r4
            r1.y = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "recordPositionWhenActionDown, fingerPosOnDown: "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", viewPosOnDown: "
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
        Lea:
            boolean r9 = super.onTouchEvent(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p() {
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "showOnLoadEnd", null);
        View view = this.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "showOnLoadEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "showOnLoadEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void q(float f16) {
        if (this.H) {
            this.C.setVisibility(0);
            View view = this.D;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "showPlayProgress", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "showPlayProgress", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams = this.D.getLayoutParams();
            layoutParams.width = (int) ((this.f85747v * f16) / 100.0f);
            this.D.setLayoutParams(layoutParams);
            this.f85748w = Float.valueOf(f16);
        }
    }

    public final void r(int i16, int i17, int i18, int i19) {
        ValueAnimator valueAnimator = this.f85750y;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f85750y.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f85750y = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f85750y.setDuration(100L);
        this.f85750y.addUpdateListener(new k(this, i16, i18, i17, i19));
        this.f85750y.addListener(new l(this, i18, i19));
        this.f85750y.start();
    }

    public final void s(float f16, boolean z16) {
        if (z16) {
            int minY = getMinY();
            float f17 = minY;
            this.f85740o = (Math.min(Math.max(f16, f17), h(getHeight())) - f17) / (r0 - minY);
        }
    }

    public void setInitPositionIfNeed(final l61.b bVar) {
        int iG;
        int iH;
        if (this.f85742q) {
            return;
        }
        if (bVar != null && this.f85735g == f85728u1) {
            m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "setInitPositionIfNeed customInitPos but mParentViewSize empty, pending", null);
            this.f85745t = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = AppBrandPipContainerView.K;
                    this.f85752d.setInitPositionIfNeed(bVar);
                }
            };
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (bVar != null) {
            m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "setInitPositionIfNeed isAlignmentRight:%b y:%s", Boolean.valueOf(bVar.f296130a), Double.valueOf(bVar.f296131b));
            iG = bVar.f296130a ? g(width) : getMinX();
            iH = (int) (((h(height) - getMinY()) * bVar.f296131b) + getMinY());
        } else {
            iG = g(width);
            iH = h(height);
        }
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "setInitPositionIfNeed, x: " + iG + ", y: " + iH, null);
        setX((float) iG);
        setY((float) iH);
        s(getY(), true);
        this.f85743r = k(iG, width);
        int minY = getMinY();
        if (iH < minY || iH > (minY = h(height))) {
            iH = minY;
        }
        this.f85744s = iH;
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "setPosition, mStablePosX: " + this.f85743r + ", mStablePosY: " + this.f85744s, null);
        d(this.f85743r, this.f85744s);
        this.f85742q = true;
    }

    public void setOnCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.A.setOnClickListener(onClickListener);
    }

    public void setStablePos(Point point) {
        Objects.toString(point);
        this.f85743r = point.x;
        this.f85744s = point.y;
        this.f85742q = true;
    }

    public AppBrandPipContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f85732d = null;
        Point point = f85728u1;
        this.f85735g = point;
        this.f85736h = point;
        this.f85737i = false;
        this.f85738m = new PointF();
        this.f85739n = new PointF();
        this.f85740o = -1.0f;
        this.f85741p = false;
        this.f85742q = false;
        this.f85745t = null;
        this.f85746u = null;
        this.f85747v = M;
        this.f85748w = null;
        j jVar = new j(this);
        this.f85749x = jVar;
        this.G = true;
        this.H = true;
        this.I = false;
        this.f85731J = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.fy, this);
        setBackgroundColor(0);
        this.E = viewInflate.findViewById(R.id.z6);
        View viewFindViewById = viewInflate.findViewById(R.id.z5);
        this.F = viewFindViewById;
        viewFindViewById.setOutlineProvider(jVar);
        this.F.setClipToOutline(true);
        this.f85751z = (ViewGroup) viewInflate.findViewById(R.id.z7);
        View viewFindViewById2 = viewInflate.findViewById(R.id.z4);
        this.A = viewFindViewById2;
        qd1.m.a(viewFindViewById2, Button.class, Integer.valueOf(R.string.p6), false, null, null, null, null, null, null, null, null, null);
        View viewFindViewById3 = viewInflate.findViewById(R.id.z_);
        this.B = viewFindViewById3;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.za);
        this.C = viewGroup;
        viewGroup.setVisibility(4);
        View viewFindViewById4 = viewInflate.findViewById(R.id.zb);
        this.D = viewFindViewById4;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m(this.f85747v, f85721l1, f85730y0, f85723p1, f85724q1, f85725r1, f85726s1);
        this.f85733e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f85734f = context.getResources().getConfiguration().orientation;
        Point point2 = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point2);
        this.f85736h = point2;
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "init, mScreenSize: " + this.f85736h, null);
    }
}
