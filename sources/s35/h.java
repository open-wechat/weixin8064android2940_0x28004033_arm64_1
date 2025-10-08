package s35;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.n9;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class h extends FrameLayout implements k {

    /* renamed from: v */
    public static final boolean f351698v = m.f351716g;

    /* renamed from: d */
    public final Runnable f351699d;

    /* renamed from: e */
    public m f351700e;

    /* renamed from: f */
    public Activity f351701f;

    /* renamed from: g */
    public Paint f351702g;

    /* renamed from: h */
    public volatile int f351703h;

    /* renamed from: i */
    public int f351704i;

    /* renamed from: m */
    public int f351705m;

    /* renamed from: n */
    public boolean f351706n;

    /* renamed from: o */
    public boolean f351707o;

    /* renamed from: p */
    public boolean f351708p;

    /* renamed from: q */
    public boolean f351709q;

    /* renamed from: r */
    public boolean f351710r;

    /* renamed from: s */
    public final int[] f351711s;

    /* renamed from: t */
    public int f351712t;

    /* renamed from: u */
    public g f351713u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context instanceof MutableContextWrapper ? new f((MutableContextWrapper) context) : context);
        int i16 = f.f351692c;
        this.f351699d = new b(this);
        this.f351704i = 0;
        this.f351705m = 0;
        this.f351706n = false;
        this.f351707o = false;
        this.f351708p = false;
        this.f351709q = false;
        this.f351710r = false;
        this.f351711s = new int[2];
        this.f351712t = 0;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("Should be called on main-thread");
        }
        D();
        if (getContext() instanceof f) {
            ((f) getContext()).f351694b = new c(this);
        }
    }

    public final void B(int i16) {
        getLocationInWindow(this.f351711s);
        this.f351712t = this.f351711s[1];
        if (m2.g() <= 1) {
            int[] iArr = this.f351711s;
            int i17 = iArr[0];
            int i18 = iArr[1];
        }
        int iRound = this.f351711s[1];
        if (iRound == 0) {
            iRound = 0;
        } else {
            View view = this;
            while (view != null) {
                iRound -= Math.round(view.getTranslationY());
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
        }
        this.f351703h = Math.max(0, i16 - Math.max(iRound, 0));
        if (this.f351707o) {
            this.f351709q = true;
            return;
        }
        try {
            setPadding(0, this.f351706n ? 0 : this.f351703h, 0, 0);
        } catch (IllegalStateException e16) {
            m2.s("MicroMsg.DrawStatusBarFrameLayout", "applyStatusBarHeight setPadding e=%s", e16.getMessage());
        }
        if (isLayoutRequested()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                invalidate();
            } else {
                postInvalidate();
            }
        }
    }

    public final void C(boolean z16) {
        this.f351706n = z16;
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this)) {
            B(this.f351703h);
        }
    }

    public void D() {
        this.f351713u = null;
        if (!f351698v) {
            this.f351701f = null;
            this.f351702g = null;
            return;
        }
        setPadding(0, 0, 0, 0);
        this.f351703h = 0;
        m mVar = this.f351700e;
        if (mVar != null) {
            mVar.f(this);
        }
        Activity activityA = mt4.a.a(getContext());
        this.f351701f = activityA;
        if (activityA == null) {
            this.f351702g = null;
            super.setWillNotDraw(true);
            return;
        }
        m mVarB = m.b(activityA);
        this.f351700e = mVarB;
        mVarB.d(this);
        Paint paint = new Paint(0);
        this.f351702g = paint;
        paint.setStyle(Paint.Style.FILL);
        super.setWillNotDraw(false);
    }

    public void E(int i16, boolean z16) {
        F(i16, z16, true);
    }

    public void F(int i16, boolean z16, boolean z17) {
        g gVar;
        Activity activity;
        int i17;
        g gVar2 = this.f351713u;
        if (gVar2 != null && i16 == gVar2.f351695a && z16 == gVar2.f351696b && z17 == gVar2.f351697c) {
            return;
        }
        try {
            int i18 = this.f351704i;
            int i19 = this.f351705m;
            this.f351704i = i16;
            if (!f351698v || (activity = this.f351701f) == null) {
                gVar = new g(i16, z16, z17);
            } else {
                Window window = activity.getWindow();
                n.e(window);
                if (!z17 || n9.c(window, z16)) {
                    this.f351704i = i16;
                    this.f351705m = 0;
                } else {
                    if (z16) {
                        float f16 = 0 * 0.22000003f;
                        i17 = ((((int) ((((i16 >> 24) & 255) * 0.78f) + (255 * 0.22000003f))) & 255) << 24) | ((((int) ((((i16 >> 16) & 255) * 0.78f) + f16)) & 255) << 16) | ((((int) ((((i16 >> 8) & 255) * 0.78f) + f16)) & 255) << 8) | ((255 & ((int) (((i16 & 255) * 0.78f) + f16))) << 0);
                    } else {
                        i17 = i16;
                    }
                    this.f351704i = i17;
                    this.f351705m = z16 ? Color.argb(51, 0, 0, 0) : 0;
                }
                int i26 = this.f351704i;
                if (i26 == 0 && this.f351705m == 0) {
                    super.setWillNotDraw(true);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        invalidate();
                    } else {
                        postInvalidate();
                    }
                } else if (i18 != i26 || i19 != this.f351705m) {
                    super.setWillNotDraw(false);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        invalidate();
                    } else {
                        postInvalidate();
                    }
                }
                gVar = new g(i16, z16, z17);
            }
            this.f351713u = gVar;
        } catch (Throwable th6) {
            this.f351713u = new g(i16, z16, z17);
            throw th6;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f351703h > 0 && f351698v && !this.f351706n && !willNotDraw()) {
            Paint paint = this.f351702g;
            if (paint == null) {
                m2.e("MicroMsg.DrawStatusBarFrameLayout", "drawStatusBarBackground NULL paint", null);
            } else {
                paint.setColor(this.f351704i);
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.f351703h, this.f351702g);
            }
        }
        super.dispatchDraw(canvas);
        if (this.f351703h <= 0 || !f351698v || !this.f351706n || willNotDraw()) {
            return;
        }
        Paint paint2 = this.f351702g;
        if (paint2 == null) {
            m2.e("MicroMsg.DrawStatusBarFrameLayout", "drawStatusBarForeground NULL paint", null);
        } else {
            paint2.setColor(this.f351705m);
            canvas.drawRect(0.0f, 0.0f, getWidth(), this.f351703h, this.f351702g);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSystemUiVisibilityChanged(int i16) {
        super.dispatchSystemUiVisibilityChanged(i16);
        m mVar = this.f351700e;
        if (mVar == null) {
            return;
        }
        h6(mVar.f351724e);
    }

    public int getDrawnStatusBarHeight() {
        return Math.max(0, this.f351703h);
    }

    public void h6(int i16) {
        B(i16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m mVar = this.f351700e;
        if (mVar == null) {
            return;
        }
        h6(mVar.f351724e);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f351700e == null || this.f351707o) {
            return;
        }
        int[] iArr = this.f351711s;
        getLocationInWindow(iArr);
        if (this.f351712t != iArr[1]) {
            this.f351700e.e();
        }
        this.f351712t = iArr[1];
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f351707o) {
            this.f351710r = true;
        } else {
            super.requestLayout();
        }
    }

    public final void setLayoutFrozen(boolean z16) {
        if (!(Looper.getMainLooper() == Looper.myLooper())) {
            post(new d(this, z16));
            return;
        }
        boolean z17 = z16 != this.f351707o;
        this.f351707o = z16;
        if (!z17 || z16) {
            return;
        }
        if (this.f351708p) {
            D();
            this.f351708p = false;
        }
        if (this.f351710r || this.f351709q) {
            B(this.f351703h);
            this.f351710r = false;
            this.f351709q = false;
        }
    }

    public void setStatusBarColor(int i16) {
        if (f351698v) {
            Activity activity = this.f351701f;
            E(i16, activity == null ? false : n.h(activity.getWindow()));
        }
    }

    @Override // android.view.View
    public final void setWillNotDraw(boolean z16) {
    }

    @Override // android.view.View
    public final boolean willNotDraw() {
        return super.willNotDraw();
    }
}
