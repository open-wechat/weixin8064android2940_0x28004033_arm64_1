package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class LogoWebViewWrapper extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public WebView f173554d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f173555e;

    /* renamed from: f, reason: collision with root package name */
    public int f173556f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f173557g;

    /* renamed from: h, reason: collision with root package name */
    public int f173558h;

    /* renamed from: i, reason: collision with root package name */
    public int f173559i;

    /* renamed from: m, reason: collision with root package name */
    public int f173560m;

    /* renamed from: n, reason: collision with root package name */
    public q f173561n;

    /* renamed from: o, reason: collision with root package name */
    public int f173562o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f173563p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f173564q;

    /* renamed from: r, reason: collision with root package name */
    public int f173565r;

    /* renamed from: s, reason: collision with root package name */
    public p f173566s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f173567t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f173568u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f173569v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f173570w;

    /* renamed from: x, reason: collision with root package name */
    public int f173571x;

    public LogoWebViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f173557g = false;
        this.f173562o = 0;
        this.f173563p = false;
        this.f173564q = false;
        this.f173565r = 0;
        this.f173567t = false;
        this.f173568u = false;
        this.f173569v = false;
        this.f173570w = false;
        this.f173571x = -1;
        setOrientation(1);
        this.f173556f = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private int getLogoHeight() {
        if (this.f173571x < 0) {
            if (this.f173570w) {
                this.f173571x = getHeight();
            } else {
                this.f173571x = (int) TypedValue.applyDimension(1, 60, getContext().getResources().getDisplayMetrics());
            }
        }
        return this.f173571x;
    }

    private int getOverScrollDistance() {
        return getHeight();
    }

    private long getScrollBackDuration() {
        long jAbs = Math.abs(getScrollY());
        long jAbs2 = Math.abs(jAbs - Math.abs(this.f173565r));
        if (jAbs2 >= jAbs) {
            return 300L;
        }
        return (long) ((jAbs2 / jAbs) * 300.0f);
    }

    public final void a(int i16) {
        int overScrollDistance = getOverScrollDistance();
        scrollTo(0, Math.min(overScrollDistance, Math.max(-overScrollDistance, i16)));
    }

    public void b(int i16, long j16) {
        q qVar = this.f173561n;
        if (qVar != null) {
            qVar.f176600h = false;
            qVar.f176603n.removeCallbacks(qVar);
        }
        int scrollY = getScrollY();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LogoWebViewWrapper", "smoothScrollTo oldScrollValue = %s, newScrollValue = %s", Integer.valueOf(scrollY), Integer.valueOf(i16));
        if (scrollY != i16) {
            q qVar2 = new q(this, scrollY, i16, j16);
            this.f173561n = qVar2;
            post(qVar2);
        }
    }

    public WebView getWebView() {
        return this.f173554d;
    }

    public FrameLayout getWebViewContainer() {
        if (this.f173555e == null) {
            int childCount = getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i16);
                if ((childAt instanceof FrameLayout) && childAt.getId() == R.id.ipm) {
                    this.f173555e = (FrameLayout) childAt;
                    break;
                }
                i16++;
            }
        }
        return this.f173555e;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f173563p && !this.f173567t) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f173557g = false;
            this.f173562o = 0;
            this.f173568u = false;
            return false;
        }
        if (action == 2 && this.f173557g) {
            return true;
        }
        if (action != 0) {
            if (action == 2 && this.f173554d.y()) {
                if (!this.f173568u) {
                    this.f173558h = (int) motionEvent.getY();
                    this.f173559i = (int) motionEvent.getY();
                    this.f173560m = (int) motionEvent.getX();
                    this.f173557g = false;
                    this.f173562o = 0;
                    this.f173567t = true;
                    this.f173568u = true;
                    return false;
                }
                int y16 = (int) motionEvent.getY();
                int x16 = (int) motionEvent.getX();
                int i16 = y16 - this.f173558h;
                int i17 = x16 - this.f173560m;
                if (Math.abs(i16) > this.f173556f && Math.abs(i16) > Math.abs(i17) && i16 > 0) {
                    this.f173558h = y16;
                    this.f173560m = x16;
                    int i18 = this.f173562o;
                    if (i18 == 1) {
                        this.f173557g = true;
                        this.f173568u = false;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LogoWebViewWrapper", "Competitor wins in onTouchEvent", null);
                    } else {
                        this.f173562o = i18 + 1;
                    }
                }
            }
        } else if (this.f173554d.y()) {
            this.f173558h = (int) motionEvent.getY();
            this.f173559i = (int) motionEvent.getY();
            this.f173560m = (int) motionEvent.getX();
            this.f173557g = false;
            this.f173562o = 0;
            this.f173567t = true;
            this.f173568u = true;
        }
        return this.f173557g;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.f173563p
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r5.f173567t
            if (r0 != 0) goto La
            return r1
        La:
            int r0 = r6.getAction()
            if (r0 != 0) goto L17
            int r0 = r6.getEdgeFlags()
            if (r0 == 0) goto L17
            return r1
        L17:
            int r0 = r6.getAction()
            r2 = 1
            if (r0 == 0) goto Lb0
            if (r0 == r2) goto L91
            r3 = 2
            if (r0 == r3) goto L28
            r6 = 3
            if (r0 == r6) goto L91
            goto Ld2
        L28:
            boolean r0 = r5.f173557g
            if (r0 == 0) goto Ld2
            boolean r0 = r5.f173569v
            if (r0 != 0) goto L48
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.f173558h = r0
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.f173559i = r0
            float r6 = r6.getX()
            int r6 = (int) r6
            r5.f173560m = r6
            r5.f173569v = r2
            return r2
        L48:
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.f173558h = r0
            float r6 = r6.getX()
            int r6 = (int) r6
            r5.f173560m = r6
            int r6 = r5.f173559i
            int r0 = r5.f173558h
            int r6 = r6 - r0
            int r6 = java.lang.Math.min(r6, r1)
            int r6 = r6 >> r2
            int r0 = r5.getOverScrollDistance()
            int r1 = r5.getLogoHeight()
            int r1 = r1 >> r2
            int r3 = java.lang.Math.abs(r6)
            int r3 = r3 * r1
            double r3 = (double) r3
            double r3 = java.lang.Math.sqrt(r3)
            int r1 = (int) r3
            int r1 = r1 << r2
            int r3 = java.lang.Math.abs(r6)
            if (r1 <= r3) goto L83
            int r1 = java.lang.Math.abs(r6)
            if (r1 <= r0) goto L84
            int r6 = -r0
            goto L84
        L83:
            int r6 = -r1
        L84:
            r5.a(r6)
            com.tencent.mm.plugin.webview.ui.tools.p r0 = r5.f173566s
            if (r0 == 0) goto L90
            com.tencent.mm.plugin.webview.ui.tools.l7 r0 = (com.tencent.mm.plugin.webview.ui.tools.l7) r0
            r0.c(r6, r2)
        L90:
            return r2
        L91:
            r5.f173569v = r1
            boolean r6 = r5.f173557g
            if (r6 != 0) goto L9b
            boolean r6 = r5.f173567t
            if (r6 == 0) goto Ld2
        L9b:
            r5.f173557g = r1
            com.tencent.mm.plugin.webview.ui.tools.n r6 = new com.tencent.mm.plugin.webview.ui.tools.n
            r6.<init>(r5)
            r5.post(r6)
            int r6 = r5.f173565r
            int r6 = -r6
            long r0 = r5.getScrollBackDuration()
            r5.b(r6, r0)
            return r2
        Lb0:
            r5.f173567t = r2
            com.tencent.xweb.WebView r0 = r5.f173554d
            boolean r0 = r0.y()
            if (r0 == 0) goto Ld2
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.f173558h = r0
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.f173559i = r0
            float r6 = r6.getX()
            int r6 = (int) r6
            r5.f173560m = r6
            r5.f173569v = r2
            return r2
        Ld2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.LogoWebViewWrapper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setEasyMod(boolean z16) {
        this.f173570w = z16;
    }

    public void setFastScrollBack(boolean z16) {
        this.f173564q = z16;
    }

    public void setMMOverScrollListener(o oVar) {
    }

    public void setMMOverScrollOffsetListener(p pVar) {
        this.f173566s = pVar;
    }

    public void setReleaseTargetHeight(int i16) {
        this.f173565r = i16;
    }

    public LogoWebViewWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f173557g = false;
        this.f173562o = 0;
        this.f173563p = false;
        this.f173564q = false;
        this.f173565r = 0;
        this.f173567t = false;
        this.f173568u = false;
        this.f173569v = false;
        this.f173570w = false;
        this.f173571x = -1;
        setOrientation(1);
        this.f173556f = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
