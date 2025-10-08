package com.tencent.mm.plugin.multitask.ui;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import c93.c;
import c93.e;
import com.tencent.mm.R;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import h93.f;
import h93.g;
import is4.a;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import u83.t;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\n\u00a2\u0006\u0004\b&\u0010'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00038\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0014\u0010 \u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/plugin/multitask/ui/MultiTaskFloatBallView;", "Landroid/widget/FrameLayout;", "Lc93/c;", "", "alpha", "Loh5/f0;", "setFloatBallAlphaInternal", "", "needTranslateAnimation", "setNeedTranslateAnimation", "", "visibility", "setVisibility", "setAlpha", "<set-?>", "r", "F", "getPosYPercentOfScreen", "()F", "posYPercentOfScreen", "s", "I", "getPositionY", "()I", "positionY", "getTargetPositionXWhenOrientationChanged", "targetPositionXWhenOrientationChanged", "getCurrentStateWidth", "currentStateWidth", "getCurrentStateHeight", "currentStateHeight", "getExtendWidth", "extendWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MultiTaskFloatBallView extends FrameLayout implements c {
    public static final int E = a.f(a3.f181960a, R.dimen.zw);
    public static final int F = a.f(a3.f181960a, R.dimen.zv);
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;

    /* renamed from: d */
    public int f141697d;

    /* renamed from: e */
    public ValueAnimator f141698e;

    /* renamed from: f */
    public t f141699f;

    /* renamed from: g */
    public final Set f141700g;

    /* renamed from: h */
    public FrameLayout f141701h;

    /* renamed from: i */
    public FrameLayout f141702i;

    /* renamed from: m */
    public Drawable f141703m;

    /* renamed from: n */
    public LayoutTransition f141704n;

    /* renamed from: o */
    public int f141705o;

    /* renamed from: p */
    public boolean f141706p;

    /* renamed from: q */
    public Point f141707q;

    /* renamed from: r, reason: from kotlin metadata */
    public float posYPercentOfScreen;

    /* renamed from: s, reason: from kotlin metadata */
    public int positionY;

    /* renamed from: t */
    public boolean f141710t;

    /* renamed from: u */
    public boolean f141711u;

    /* renamed from: v */
    public int f141712v;

    /* renamed from: w */
    public boolean f141713w;

    /* renamed from: x */
    public boolean f141714x;

    /* renamed from: y */
    public boolean f141715y;

    /* renamed from: z */
    public int f141716z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTaskFloatBallView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final int getCurrentStateHeight() {
        return F + q0.f141673a + q0.f141676d;
    }

    private final int getCurrentStateWidth() {
        return E + q0.f141677e;
    }

    private final int getExtendWidth() {
        int rotation;
        if (!this.f141710t) {
            return 0;
        }
        Context context = getContext();
        if (s93.a.f354097c == null) {
            s93.a.f354097c = Boolean.valueOf(oj.u(context, false));
        }
        Boolean bool = s93.a.f354097c;
        if (!(bool != null ? bool.booleanValue() : false)) {
            return 0;
        }
        if (getContext() instanceof Activity) {
            Context context2 = getContext();
            o.e(context2, "null cannot be cast to non-null type android.app.Activity");
            rotation = ((Activity) context2).getWindow().getWindowManager().getDefaultDisplay().getRotation();
        } else {
            rotation = 0;
        }
        boolean z16 = this.f141706p;
        if (!(z16 && rotation == 1) && (z16 || rotation != 3)) {
            return 0;
        }
        return s93.a.b(getContext());
    }

    private final int getTargetPositionXWhenOrientationChanged() {
        if (this.f141706p) {
            return 0;
        }
        return this.f141707q.x - getCurrentStateWidth();
    }

    public static void q(MultiTaskFloatBallView multiTaskFloatBallView, int i16, boolean z16, int i17, Object obj) {
        FrameLayout frameLayout = multiTaskFloatBallView.f141701h;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = i16;
        FrameLayout frameLayout2 = multiTaskFloatBallView.f141701h;
        if (frameLayout2 != null) {
            frameLayout2.setLayoutParams(layoutParams2);
        }
        FrameLayout frameLayout3 = multiTaskFloatBallView.f141702i;
        if (frameLayout3 != null && frameLayout3.getVisibility() == 0) {
            FrameLayout frameLayout4 = multiTaskFloatBallView.f141702i;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) (frameLayout4 != null ? frameLayout4.getLayoutParams() : null);
            if (layoutParams3 != null) {
                layoutParams3.gravity = 17;
            }
            FrameLayout frameLayout5 = multiTaskFloatBallView.f141702i;
            if (frameLayout5 == null) {
                return;
            }
            frameLayout5.setLayoutParams(layoutParams3);
        }
    }

    public static void s(MultiTaskFloatBallView multiTaskFloatBallView, boolean z16, boolean z17, boolean z18, boolean z19, int i16, Object obj) {
        int i17;
        if ((i16 & 8) != 0) {
            z19 = false;
        }
        if (!z19 && multiTaskFloatBallView.f141714x == z16 && multiTaskFloatBallView.f141715y == z17 && multiTaskFloatBallView.f141713w == z18 && (i17 = multiTaskFloatBallView.f141716z) != 0 && i17 == multiTaskFloatBallView.f141697d) {
            return;
        }
        m2.j("MicroMsg.FloatBallView", ">>> updateFloatBallViewLayout, isSettled:%s, isDockLeft:%s, isManual:%s, lastLayoutState:%s, currentLayoutState:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18), Integer.valueOf(multiTaskFloatBallView.f141716z), Integer.valueOf(multiTaskFloatBallView.f141697d));
        multiTaskFloatBallView.f141713w = z18;
        multiTaskFloatBallView.f141714x = z16;
        multiTaskFloatBallView.f141715y = z17;
        multiTaskFloatBallView.f141716z = multiTaskFloatBallView.f141697d;
        ViewGroup.LayoutParams layoutParams = multiTaskFloatBallView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i18 = E;
        if (i18 == 0 || i18 == 0) {
            marginLayoutParams.width = 0;
            marginLayoutParams.height = 0;
        } else {
            marginLayoutParams.width = i18;
            marginLayoutParams.height = i18;
        }
        try {
            multiTaskFloatBallView.setLayoutParams(marginLayoutParams);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallView", e16, "updateFloatBallViewSize exception", new Object[0]);
        }
        m2.j("MicroMsg.FloatBallView", "updateFloatBallViewSize, width:%s, height:%s", Integer.valueOf(marginLayoutParams.width), Integer.valueOf(marginLayoutParams.height));
        FrameLayout frameLayout = multiTaskFloatBallView.f141701h;
        if (frameLayout != null) {
            frameLayout.getPaddingLeft();
            int paddingRight = frameLayout.getPaddingRight();
            int paddingTop = frameLayout.getPaddingTop();
            int paddingBottom = frameLayout.getPaddingBottom();
            if (!((multiTaskFloatBallView.f141697d & 32) != 0)) {
                if (z16 && z17) {
                    FrameLayout frameLayout2 = multiTaskFloatBallView.f141701h;
                    if (frameLayout2 != null) {
                        frameLayout2.setPadding(multiTaskFloatBallView.getExtendWidth(), paddingTop, paddingRight, paddingBottom);
                    }
                    FrameLayout frameLayout3 = multiTaskFloatBallView.f141701h;
                    if (frameLayout3 != null) {
                        frameLayout3.setLayoutTransition(multiTaskFloatBallView.f141704n);
                    }
                    q(multiTaskFloatBallView, multiTaskFloatBallView.f141712v | 3, false, 2, null);
                    FrameLayout frameLayout4 = multiTaskFloatBallView.f141702i;
                    if (frameLayout4 == null) {
                        return;
                    }
                    frameLayout4.setVisibility(0);
                    return;
                }
                return;
            }
            int i19 = multiTaskFloatBallView.f141712v;
            q(multiTaskFloatBallView, z17 ? i19 | 3 : i19 | 5, false, 2, null);
            if (z16 && z17) {
                FrameLayout frameLayout5 = multiTaskFloatBallView.f141701h;
                if (frameLayout5 != null) {
                    frameLayout5.setPadding(multiTaskFloatBallView.getExtendWidth(), paddingTop, paddingRight, paddingBottom);
                }
                FrameLayout frameLayout6 = multiTaskFloatBallView.f141701h;
                if (frameLayout6 != null) {
                    frameLayout6.setLayoutTransition(multiTaskFloatBallView.f141704n);
                }
                q(multiTaskFloatBallView, multiTaskFloatBallView.f141712v | 3, false, 2, null);
                FrameLayout frameLayout7 = multiTaskFloatBallView.f141702i;
                if (frameLayout7 == null) {
                    return;
                }
                frameLayout7.setVisibility(0);
            }
        }
    }

    private final void setFloatBallAlphaInternal(float f16) {
        setAlpha(f16);
        int i16 = 0;
        if (f16 == 0.0f) {
            m2.j("MicroMsg.FloatBallView", "setFloatBallAlphaInternal, GONE", null);
            i16 = 8;
        } else {
            m2.j("MicroMsg.FloatBallView", "setFloatBallAlphaInternal, VISIBLE, alpha:%s", Float.valueOf(f16));
        }
        setVisibility(i16);
    }

    public final float getPosYPercentOfScreen() {
        return this.posYPercentOfScreen;
    }

    public final int getPositionY() {
        return this.positionY;
    }

    @Override // c93.c
    public void h(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        m2.j("MicroMsg.FloatBallView", ">>> onFloatBallInfoChanged, multiTaskInfo:%s", multiTaskInfo);
        this.f141697d = 0;
        if (x.INSTANCE.f51246n) {
            this.f141697d |= 32;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        boolean zN = n(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
        s(this, true, zN, false, false, 8, null);
        r(true, zN, false, this.f141697d);
        if (!this.f141711u) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        m2.j("MicroMsg.FloatBallView", "showByTranslation", null);
        setNeedTranslateAnimation(false);
        if (getVisibility() == 0) {
            m2.j("MicroMsg.FloatBallView", "showByTranslation float ball already show", null);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (this.f141699f == null) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        boolean zN2 = n(((FrameLayout.LayoutParams) layoutParams2).leftMargin);
        t tVar = this.f141699f;
        if (tVar != null) {
            tVar.i(getCurrentStateWidth(), zN2, aVar);
        }
    }

    public final void k() {
        int i16;
        if (((int) getAlpha()) == 1 && getVisibility() == 0 && (i16 = getResources().getConfiguration().orientation) != this.f141705o) {
            m2.j("MicroMsg.FloatBallView", "checkOrientationIfNeed currentOrientation: %d, lastOrientation: %d", Integer.valueOf(i16), Integer.valueOf(this.f141705o));
            p(i16);
        }
    }

    public final void l(boolean z16, boolean z17, k75.a aVar) {
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatBallView", "float ball already hide", null);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (z16 && this.f141699f != null) {
            m2.j("MicroMsg.FloatBallView", "hide with trans animation", null);
            t tVar = this.f141699f;
            if (tVar != null) {
                tVar.f(getCurrentStateWidth(), z16, z17, aVar);
                return;
            }
            return;
        }
        if (!z17 || this.f141699f == null) {
            m2.j("MicroMsg.FloatBallView", "hide without animation", null);
            setVisibility(8);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        m2.j("MicroMsg.FloatBallView", "hide with alpha animation", null);
        t tVar2 = this.f141699f;
        if (tVar2 != null) {
            tVar2.f(getCurrentStateWidth(), z16, z17, aVar);
        }
    }

    public final void m(k75.a aVar) {
        m2.j("MicroMsg.FloatBallView", "hideByTranslation", null);
        setNeedTranslateAnimation(false);
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatBallView", "hideByTranslation float ball already hide", null);
            return;
        }
        if (this.f141699f != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            boolean zN = n(((WindowManager.LayoutParams) layoutParams).x);
            t tVar = this.f141699f;
            if (tVar != null) {
                tVar.g(getCurrentStateWidth(), zN, aVar);
            }
        }
    }

    public final boolean n(int i16) {
        return i16 + (getCurrentStateWidth() / 2) <= this.f141707q.x / 2;
    }

    public final void o(int i16, int i17, boolean z16, boolean z17) {
        boolean zN = n(i16);
        this.f141706p = zN;
        r(z16, zN, z17, this.f141697d);
        s(this, z16, this.f141706p, z17, false, 8, null);
        if (z16) {
            this.posYPercentOfScreen = i17 / this.f141707q.y;
        }
        this.positionY = i17;
        m2.j("MicroMsg.FloatBallView", "notifyBallPositionChanged, x:%s, y:%s, isSettled:%s, isManual:%s, isDockLeft:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(this.f141706p));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        o(layoutParams2.leftMargin, layoutParams2.topMargin, true, false);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        m2.j("MicroMsg.FloatBallView", "onConfigurationChanged, orientation:%d, lastOrientation: %d", Integer.valueOf(newConfig.orientation), Integer.valueOf(this.f141705o));
        p(newConfig.orientation);
        int i16 = newConfig.orientation;
        Iterator it = ((CopyOnWriteArraySet) this.f141700g).iterator();
        while (it.hasNext()) {
            ((e) it.next()).onOrientationChange(i16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f141698e;
        if (valueAnimator != null) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f141698e = null;
        }
    }

    public final void p(int i16) {
        Point point = this.f141707q;
        this.f141707q = oj.h(getContext());
        if (oj.s0() && oj.P(getContext())) {
            this.f141707q.x = oj.g();
        }
        if (oj.y()) {
            this.f141707q.x = oj.f();
        }
        Object[] objArr = new Object[2];
        objArr[0] = this.f141707q;
        objArr[1] = point == null ? "null" : point;
        m2.j("MicroMsg.FloatBallView", "processOrientationChanged, screenResolution: %s, lastResolution: %s", objArr);
        if (this.f141705o == i16) {
            if (point == null) {
                return;
            }
            int i17 = point.x;
            Point point2 = this.f141707q;
            if (i17 == point2.x && point.y == point2.y) {
                return;
            }
        }
        this.f141705o = i16;
        this.f141710t = true;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i18 = marginLayoutParams.leftMargin;
        Point point3 = this.f141707q;
        int i19 = (int) (point3.y * this.posYPercentOfScreen);
        int iMax = Math.max(Math.min(i18, point3.x), 0);
        int iMax2 = Math.max(Math.min(i19, this.f141707q.y), 0);
        int targetPositionXWhenOrientationChanged = getTargetPositionXWhenOrientationChanged();
        int i26 = q0.f141680h;
        if (iMax2 >= i26 && iMax2 <= (i26 = q0.f141681i)) {
            i26 = iMax2;
        }
        boolean z16 = targetPositionXWhenOrientationChanged == 0;
        m2.j("MicroMsg.FloatBallView", "processOrientationChanged, layoutParams.x: %s, layoutParams.y: %s, stickToLeft:%s, startSticky:[%s, %s]=>[%s, %s]", Integer.valueOf(marginLayoutParams.leftMargin), Integer.valueOf(marginLayoutParams.topMargin), Boolean.valueOf(z16), Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(targetPositionXWhenOrientationChanged), Integer.valueOf(i26));
        m2.j("MicroMsg.FloatBallView", "start StickyAnimation, stickToLeft:%s, startPositionY: %d, targetPositionY: %d", Boolean.valueOf(z16), Integer.valueOf(iMax2), Integer.valueOf(i26));
        ValueAnimator valueAnimator = this.f141698e;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                m2.j("MicroMsg.FloatBallView", "cancel StickyAnimation", null);
                ValueAnimator valueAnimator2 = this.f141698e;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f141698e = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator3 = this.f141698e;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(100L);
        }
        ValueAnimator valueAnimator4 = this.f141698e;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new f(iMax, targetPositionXWhenOrientationChanged, iMax2, i26, this));
        }
        ValueAnimator valueAnimator5 = this.f141698e;
        if (valueAnimator5 != null) {
            valueAnimator5.addListener(new g(this));
        }
        ValueAnimator valueAnimator6 = this.f141698e;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }

    public final void r(boolean z16, boolean z17, boolean z18, int i16) {
        if (this.B == z16 && this.C == z17 && this.A == z18 && this.D == i16) {
            return;
        }
        m2.j("MicroMsg.FloatBallView", "updateFloatBallBackground, isSettled:%s, isDockLeft:%s, isManual:%s, state:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18), Integer.valueOf(i16));
        this.D = i16;
        this.A = z18;
        this.B = z16;
        this.C = z17;
        if (!z16) {
            if (z18) {
                FrameLayout frameLayout = this.f141701h;
                if (frameLayout == null) {
                    return;
                }
                frameLayout.setBackground(null);
                return;
            }
            FrameLayout frameLayout2 = this.f141701h;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setBackground(null);
            return;
        }
        if (z17) {
            FrameLayout frameLayout3 = this.f141701h;
            if (frameLayout3 == null) {
                return;
            }
            frameLayout3.setBackground(this.f141703m);
            return;
        }
        if (z18) {
            FrameLayout frameLayout4 = this.f141701h;
            if (frameLayout4 == null) {
                return;
            }
            frameLayout4.setBackground(null);
            return;
        }
        FrameLayout frameLayout5 = this.f141701h;
        if (frameLayout5 == null) {
            return;
        }
        frameLayout5.setBackground(null);
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        m2.o("MicroMsg.FloatBallView", "setAlpha:%s", Float.valueOf(f16));
        k();
    }

    public final void setNeedTranslateAnimation(boolean z16) {
        this.f141711u = z16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        int alpha = (int) getAlpha();
        if (alpha == 0) {
            m2.o("MicroMsg.FloatBallView", "setVisibility:%s, alphaInt:%s, disableTouch", Integer.valueOf(i16), Integer.valueOf(alpha));
        } else {
            if (alpha != 1) {
                return;
            }
            m2.o("MicroMsg.FloatBallView", "setVisibility:%s, alphaInt:%s, enableTouch", Integer.valueOf(i16), Integer.valueOf(alpha));
            k();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskFloatBallView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f141700g = new CopyOnWriteArraySet();
        this.f141707q = new Point();
        new PointF();
        new Point();
        this.posYPercentOfScreen = -1.0f;
        new Point();
        this.f141712v = 16;
        new Handler(Looper.getMainLooper());
        View.inflate(context, R.layout.boe, this);
        this.f141703m = a.i(context, R.drawable.adj);
        this.f141701h = (FrameLayout) findViewById(R.id.acz);
        this.f141702i = (FrameLayout) findViewById(R.id.kmu);
        ((ImageView) findViewById(R.id.tl9)).setImageDrawable(fv4.a.e(getResources(), ((p1) ((l0) n0.c(l0.class))).da() ? R.raw.icons_multi_task_star_line_regular : R.raw.multitask_indicator_full_icon, 0.0f));
        this.f141699f = new t(this);
        ViewConfiguration.get(context).getScaledTouchSlop();
        this.f141707q = oj.h(context);
        if (oj.s0() && oj.P(context)) {
            this.f141707q.x = oj.g();
        }
        if (oj.y()) {
            this.f141707q.x = oj.f();
        }
        LayoutTransition layoutTransition = new LayoutTransition();
        this.f141704n = layoutTransition;
        FrameLayout frameLayout = this.f141701h;
        if (frameLayout != null) {
            frameLayout.setLayoutTransition(layoutTransition);
        }
        this.f141705o = getResources().getConfiguration().orientation;
    }

    public /* synthetic */ MultiTaskFloatBallView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }
}
