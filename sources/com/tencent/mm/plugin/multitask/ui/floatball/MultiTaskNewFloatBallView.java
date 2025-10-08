package com.tencent.mm.plugin.multitask.ui.floatball;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import c93.c;
import c93.e;
import com.tencent.mm.R;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import is4.a;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import ji1.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l93.f;
import u83.t;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0011\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/multitask/ui/floatball/MultiTaskNewFloatBallView;", "Landroid/widget/FrameLayout;", "Lc93/c;", "", "needTranslateAnimation", "Loh5/f0;", "setNeedTranslateAnimation", "Landroid/graphics/Point;", "getBallPosition", "", "visibility", "setVisibility", "", "alpha", "setAlpha", "getTargetPositionXWhenOrientationChanged", "()I", "targetPositionXWhenOrientationChanged", "getCurrentStateWidth", "currentStateWidth", "getCurrentStateHeight", "currentStateHeight", "getExtendWidth", "extendWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MultiTaskNewFloatBallView extends FrameLayout implements c {
    public static final int M = a.f(a3.f181960a, R.dimen.ao6);
    public static final int N = a.f(a3.f181960a, R.dimen.ao6);
    public final boolean A;
    public final int B;
    public boolean C;
    public WindowManager D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;

    /* renamed from: J */
    public boolean f141724J;
    public boolean K;
    public int L;

    /* renamed from: d */
    public int f141725d;

    /* renamed from: e */
    public int f141726e;

    /* renamed from: f */
    public ValueAnimator f141727f;

    /* renamed from: g */
    public t f141728g;

    /* renamed from: h */
    public final Set f141729h;

    /* renamed from: i */
    public final Set f141730i;

    /* renamed from: m */
    public FrameLayout f141731m;

    /* renamed from: n */
    public FrameLayout f141732n;

    /* renamed from: o */
    public Drawable f141733o;

    /* renamed from: p */
    public Drawable f141734p;

    /* renamed from: q */
    public LayoutTransition f141735q;

    /* renamed from: r */
    public int f141736r;

    /* renamed from: s */
    public boolean f141737s;

    /* renamed from: t */
    public boolean f141738t;

    /* renamed from: u */
    public Point f141739u;

    /* renamed from: v */
    public final PointF f141740v;

    /* renamed from: w */
    public final Point f141741w;

    /* renamed from: x */
    public float f141742x;

    /* renamed from: y */
    public boolean f141743y;

    /* renamed from: z */
    public boolean f141744z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTaskNewFloatBallView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final int getCurrentStateHeight() {
        return N + q0.f141673a + q0.f141676d;
    }

    private final int getCurrentStateWidth() {
        return M;
    }

    private final int getExtendWidth() {
        int rotation;
        if (!this.f141743y) {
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
        boolean z16 = this.f141738t;
        if (!(z16 && rotation == 1) && (z16 || rotation != 3)) {
            return 0;
        }
        return s93.a.b(getContext());
    }

    private final int getTargetPositionXWhenOrientationChanged() {
        if (this.f141738t) {
            return 0;
        }
        return this.f141739u.x - getCurrentStateWidth();
    }

    public static void w(MultiTaskNewFloatBallView multiTaskNewFloatBallView, int i16, int i17, boolean z16, boolean z17, boolean z18, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            z18 = true;
        }
        ViewGroup.LayoutParams layoutParams = multiTaskNewFloatBallView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i19 = layoutParams2.x;
        int i26 = layoutParams2.y;
        if (multiTaskNewFloatBallView.D != null) {
            if (i19 == i16 && i26 == i17) {
                return;
            }
            layoutParams2.x = i16;
            layoutParams2.y = i17;
            m2.o("MicroMsg.MultiTaskNewFloatBallView", "updateBallPosition, x:%s, y:%s, dockLeft:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(multiTaskNewFloatBallView.f141738t));
            try {
                WindowManager windowManager = multiTaskNewFloatBallView.D;
                if (windowManager != null) {
                    windowManager.updateViewLayout(multiTaskNewFloatBallView, layoutParams2);
                }
                if (z18) {
                    multiTaskNewFloatBallView.s(i16, i17, z16, z17);
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.MultiTaskNewFloatBallView", th6, "updateBallPosition fail", new Object[0]);
            }
        }
    }

    public static void x(MultiTaskNewFloatBallView multiTaskNewFloatBallView, int i16, boolean z16, int i17, Object obj) {
        FrameLayout frameLayout = multiTaskNewFloatBallView.f141731m;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = i16;
        FrameLayout frameLayout2 = multiTaskNewFloatBallView.f141731m;
        if (frameLayout2 != null) {
            frameLayout2.setLayoutParams(layoutParams2);
        }
        FrameLayout frameLayout3 = multiTaskNewFloatBallView.f141732n;
        if (frameLayout3 != null && frameLayout3.getVisibility() == 0) {
            FrameLayout frameLayout4 = multiTaskNewFloatBallView.f141732n;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) (frameLayout4 != null ? frameLayout4.getLayoutParams() : null);
            if (layoutParams3 != null) {
                layoutParams3.gravity = 17;
            }
            FrameLayout frameLayout5 = multiTaskNewFloatBallView.f141732n;
            if (frameLayout5 == null) {
                return;
            }
            frameLayout5.setLayoutParams(layoutParams3);
        }
    }

    public static void z(MultiTaskNewFloatBallView multiTaskNewFloatBallView, boolean z16, boolean z17, boolean z18, boolean z19, int i16, Object obj) {
        int i17;
        if ((i16 & 8) != 0) {
            z19 = false;
        }
        if (!z19 && multiTaskNewFloatBallView.F == z16 && multiTaskNewFloatBallView.G == z17 && multiTaskNewFloatBallView.E == z18 && (i17 = multiTaskNewFloatBallView.H) != 0 && i17 == multiTaskNewFloatBallView.f141725d) {
            return;
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", ">>> updateFloatBallViewLayout, isSettled:%s, isDockLeft:%s, isManual:%s, lastLayoutState:%s, currentLayoutState:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18), Integer.valueOf(multiTaskNewFloatBallView.H), Integer.valueOf(multiTaskNewFloatBallView.f141725d));
        multiTaskNewFloatBallView.E = z18;
        multiTaskNewFloatBallView.F = z16;
        multiTaskNewFloatBallView.G = z17;
        multiTaskNewFloatBallView.H = multiTaskNewFloatBallView.f141725d;
        ViewGroup.LayoutParams layoutParams = multiTaskNewFloatBallView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i18 = M;
        if (i18 == 0 || i18 == 0) {
            layoutParams2.width = 0;
            layoutParams2.height = 0;
        } else {
            layoutParams2.width = i18;
            layoutParams2.height = i18;
        }
        try {
            multiTaskNewFloatBallView.setLayoutParams(layoutParams2);
        } catch (Exception e16) {
            m2.n("MicroMsg.MultiTaskNewFloatBallView", e16, "updateFloatBallViewSize exception", new Object[0]);
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "updateFloatBallViewSize, width:%s, height:%s", Integer.valueOf(layoutParams2.width), Integer.valueOf(layoutParams2.height));
        FrameLayout frameLayout = multiTaskNewFloatBallView.f141731m;
        if (frameLayout != null) {
            frameLayout.getPaddingLeft();
            int paddingRight = frameLayout.getPaddingRight();
            int paddingTop = frameLayout.getPaddingTop();
            int paddingBottom = frameLayout.getPaddingBottom();
            boolean z26 = (multiTaskNewFloatBallView.f141725d & 32) != 0;
            int i19 = multiTaskNewFloatBallView.B;
            if (!z26) {
                if (z16 && z17) {
                    FrameLayout frameLayout2 = multiTaskNewFloatBallView.f141731m;
                    if (frameLayout2 != null) {
                        frameLayout2.setPadding(multiTaskNewFloatBallView.getExtendWidth(), paddingTop, paddingRight, paddingBottom);
                    }
                    FrameLayout frameLayout3 = multiTaskNewFloatBallView.f141731m;
                    if (frameLayout3 != null) {
                        frameLayout3.setLayoutTransition(multiTaskNewFloatBallView.f141735q);
                    }
                    x(multiTaskNewFloatBallView, i19 | 3, false, 2, null);
                    FrameLayout frameLayout4 = multiTaskNewFloatBallView.f141732n;
                    if (frameLayout4 == null) {
                        return;
                    }
                    frameLayout4.setVisibility(0);
                    return;
                }
                return;
            }
            x(multiTaskNewFloatBallView, z17 ? i19 | 3 : i19 | 5, false, 2, null);
            if (z16) {
                if (z17) {
                    FrameLayout frameLayout5 = multiTaskNewFloatBallView.f141731m;
                    if (frameLayout5 != null) {
                        frameLayout5.setPadding(multiTaskNewFloatBallView.getExtendWidth(), paddingTop, paddingRight, paddingBottom);
                    }
                    FrameLayout frameLayout6 = multiTaskNewFloatBallView.f141731m;
                    if (frameLayout6 != null) {
                        frameLayout6.setLayoutTransition(multiTaskNewFloatBallView.f141735q);
                    }
                    x(multiTaskNewFloatBallView, i19 | 3, false, 2, null);
                    FrameLayout frameLayout7 = multiTaskNewFloatBallView.f141732n;
                    if (frameLayout7 == null) {
                        return;
                    }
                    frameLayout7.setVisibility(0);
                    return;
                }
                multiTaskNewFloatBallView.setPadding(0, 0, 0, 0);
                FrameLayout frameLayout8 = multiTaskNewFloatBallView.f141731m;
                o.d(frameLayout8);
                frameLayout8.setLayoutTransition(multiTaskNewFloatBallView.getLayoutTransition());
                ViewGroup.LayoutParams layoutParams3 = multiTaskNewFloatBallView.getLayoutParams();
                o.e(layoutParams3, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                WindowManager.LayoutParams layoutParams4 = (WindowManager.LayoutParams) layoutParams3;
                int i26 = layoutParams4.x;
                int i27 = layoutParams4.y;
                int iMax = (int) Math.max(Math.min(i26, multiTaskNewFloatBallView.f141739u.x), -multiTaskNewFloatBallView.getLayoutParams().width);
                int iMax2 = (int) Math.max(Math.min(i27, multiTaskNewFloatBallView.f141739u.y), 0.0d);
                int iO = multiTaskNewFloatBallView.o(iMax);
                int i28 = q0.f141680h;
                int i29 = (iMax2 >= i28 && iMax2 <= (i28 = q0.f141681i)) ? iMax2 : i28;
                m2.j("MicroMsg.MultiTaskNewFloatBallView", "stickToScreenEdgeIfNeed, start:[%s, %s], target:[%s, %s]", Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(iO), Integer.valueOf(i29));
                if (iMax == iO && iMax2 == i29) {
                    return;
                }
                w(multiTaskNewFloatBallView, iO, i29, true, false, false, 16, null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
    }

    public final Point getBallPosition() {
        int i16;
        int i17;
        int i18;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        if (this.f141738t) {
            i16 = layoutParams2.x + c0.f280165q;
            i17 = layoutParams2.y;
            i18 = c0.f280162n;
        } else {
            i16 = layoutParams2.x + c0.f280165q;
            i17 = layoutParams2.y;
            i18 = c0.f280162n;
        }
        int i19 = i17 + i18;
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "getBallPosition position x: %s, y: %s, FLOAT_BALL_SHADOW_HORIZONTAL: %s, FLOAT_BALL_SHADOW_TOP: %s", Integer.valueOf(layoutParams2.x), Integer.valueOf(layoutParams2.y), Integer.valueOf(c0.f280164p), Integer.valueOf(c0.f280161m));
        return new Point(i16, i19);
    }

    @Override // c93.c
    public void h(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        m2.j("MicroMsg.MultiTaskNewFloatBallView", ">>> onFloatBallInfoChanged, multiTaskInfo:%s", multiTaskInfo);
        this.f141725d = 0;
        if (x.INSTANCE.f51246n) {
            this.f141725d |= 32;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        boolean zR = r(((WindowManager.LayoutParams) layoutParams).x);
        z(this, true, zR, false, false, 8, null);
        y(true, zR, false, this.f141725d);
        if (!this.f141744z) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "showByTranslation", null);
        setNeedTranslateAnimation(false);
        if (getVisibility() == 0) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "showByTranslation float ball already show", null);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (this.f141728g == null) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        boolean zR2 = r(((FrameLayout.LayoutParams) layoutParams2).leftMargin);
        t tVar = this.f141728g;
        if (tVar != null) {
            tVar.i(getCurrentStateWidth(), zR2, aVar);
        }
    }

    public final boolean k(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        PointF pointF = this.f141740v;
        return Math.abs((double) (rawX - pointF.x)) > ((double) this.f141726e) || Math.abs((double) (motionEvent.getRawY() - pointF.y)) > ((double) this.f141726e);
    }

    public final void l() {
        int i16;
        if (((int) getAlpha()) == 1 && getVisibility() == 0 && (i16 = getResources().getConfiguration().orientation) != this.f141736r) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "checkOrientationIfNeed currentOrientation: %d, lastOrientation: %d", Integer.valueOf(i16), Integer.valueOf(this.f141736r));
            t(i16);
        }
    }

    public final int m(MotionEvent motionEvent) {
        return (int) Math.max(Math.min((this.f141741w.x + motionEvent.getRawX()) - this.f141740v.x, this.f141739u.x), -getLayoutParams().width);
    }

    public final int n(MotionEvent motionEvent) {
        return (int) Math.max(Math.min((this.f141741w.y + motionEvent.getRawY()) - this.f141740v.y, this.f141739u.y), -getLayoutParams().height);
    }

    public final int o(int i16) {
        int currentStateWidth = !r(i16) ? this.f141739u.x - getCurrentStateWidth() : 0;
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "getTargetPositionX: %s", Integer.valueOf(currentStateWidth));
        return currentStateWidth;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "onAttachedToWindow", null);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int iO = o(layoutParams2.x);
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "onAttachedToWindow targetX: %s", Integer.valueOf(iO));
        int i16 = layoutParams2.x;
        if (i16 != iO) {
            w(this, iO, layoutParams2.y, true, false, false, 16, null);
        } else {
            s(i16, layoutParams2.y, true, false);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "onConfigurationChanged, orientation:%d, lastOrientation: %d", Integer.valueOf(newConfig.orientation), Integer.valueOf(this.f141736r));
        t(newConfig.orientation);
        int i16 = newConfig.orientation;
        Iterator it = ((CopyOnWriteArraySet) this.f141729h).iterator();
        while (it.hasNext()) {
            ((e) it.next()).onOrientationChange(i16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "onDetachedFromWindow", null);
        ValueAnimator valueAnimator = this.f141727f;
        if (valueAnimator != null) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f141727f = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0149  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(boolean z16, boolean z17, k75.a aVar) {
        if (getVisibility() == 8) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "float ball already hide", null);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (z16 && this.f141728g != null) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "hide with trans animation", null);
            t tVar = this.f141728g;
            if (tVar != null) {
                tVar.f(getCurrentStateWidth(), z16, z17, aVar);
                return;
            }
            return;
        }
        if (!z17 || this.f141728g == null) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "hide without animation", null);
            setVisibility(8);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "hide with alpha animation", null);
        t tVar2 = this.f141728g;
        if (tVar2 != null) {
            tVar2.f(getCurrentStateWidth(), z16, z17, aVar);
        }
    }

    public final void q(k75.a aVar) {
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "hideByTranslation", null);
        setNeedTranslateAnimation(false);
        if (getVisibility() == 8) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "hideByTranslation float ball already hide", null);
            return;
        }
        if (this.f141728g != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            boolean zR = r(((WindowManager.LayoutParams) layoutParams).x);
            t tVar = this.f141728g;
            if (tVar != null) {
                tVar.g(getCurrentStateWidth(), zR, aVar);
            }
        }
    }

    public final boolean r(int i16) {
        return i16 + (getCurrentStateWidth() / 2) <= this.f141739u.x / 2;
    }

    public final void s(int i16, int i17, boolean z16, boolean z17) {
        boolean zR = r(i16);
        this.f141738t = zR;
        y(z16, zR, z17, this.f141725d);
        z(this, z16, this.f141738t, z17, false, 8, null);
        if (z16) {
            this.f141742x = i17 / this.f141739u.y;
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "notifyBallPositionChanged, x:%s, y:%s, isSettled:%s, isManual:%s, isDockLeft:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(this.f141738t));
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        m2.o("MicroMsg.MultiTaskNewFloatBallView", "setAlpha:%s", Float.valueOf(f16));
        l();
    }

    public final void setNeedTranslateAnimation(boolean z16) {
        this.f141744z = z16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            this.f141737s = true;
            m2.o("MicroMsg.MultiTaskNewFloatBallView", "setVisibility:%s, alpha:%s, enableTouch", Integer.valueOf(i16), Float.valueOf(getAlpha()));
            l();
        } else {
            if (i16 != 8) {
                return;
            }
            this.f141737s = false;
            m2.o("MicroMsg.MultiTaskNewFloatBallView", "setVisibility:%s, alpha:%s, disableTouch", Integer.valueOf(i16), Float.valueOf(getAlpha()));
        }
    }

    public final void t(int i16) {
        Point point = this.f141739u;
        this.f141739u = oj.h(getContext());
        if (oj.s0() && oj.P(getContext())) {
            this.f141739u.x = oj.g();
        }
        if (oj.y()) {
            this.f141739u.x = oj.f();
        }
        Object[] objArr = new Object[2];
        objArr[0] = this.f141739u;
        objArr[1] = point == null ? "null" : point;
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "processOrientationChanged, screenResolution: %s, lastResolution: %s", objArr);
        if (this.f141736r == i16) {
            if (point == null) {
                return;
            }
            int i17 = point.x;
            Point point2 = this.f141739u;
            if (i17 == point2.x && point.y == point2.y) {
                return;
            }
        }
        this.f141736r = i16;
        this.f141743y = true;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i18 = layoutParams2.x;
        Point point3 = this.f141739u;
        int i19 = (int) (point3.y * this.f141742x);
        int iMax = Math.max(Math.min(i18, point3.x), 0);
        int iMax2 = Math.max(Math.min(i19, this.f141739u.y), 0);
        int targetPositionXWhenOrientationChanged = getTargetPositionXWhenOrientationChanged();
        int i26 = q0.f141680h;
        int i27 = (iMax2 >= i26 && iMax2 <= (i26 = q0.f141681i)) ? iMax2 : i26;
        boolean z16 = targetPositionXWhenOrientationChanged == 0;
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "processOrientationChanged, layoutParams.x: %s, layoutParams.y: %s, stickToLeft:%s, startSticky:[%s, %s]=>[%s, %s]", Integer.valueOf(layoutParams2.x), Integer.valueOf(layoutParams2.y), Boolean.valueOf(z16), Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(targetPositionXWhenOrientationChanged), Integer.valueOf(i27));
        v(z16, iMax, iMax2, targetPositionXWhenOrientationChanged, i27);
    }

    public final void u(boolean z16, boolean z17, k75.a aVar) {
        if (getVisibility() == 0 && z17) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "float ball already show", null);
            return;
        }
        if (!z16 || this.f141728g == null) {
            m2.j("MicroMsg.MultiTaskNewFloatBallView", "show without animation", null);
            setVisibility(0);
            return;
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "show with animation", null);
        t tVar = this.f141728g;
        if (tVar != null) {
            tVar.h(false, aVar, 0.0f, 1.0f);
        }
    }

    public final void v(boolean z16, int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "start StickyAnimation, stickToLeft:%s, startPositionY: %d, targetPositionY: %d", Boolean.valueOf(z16), Integer.valueOf(i17), Integer.valueOf(i19));
        ValueAnimator valueAnimator = this.f141727f;
        if (valueAnimator != null) {
            boolean z17 = false;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                z17 = true;
            }
            if (z17) {
                m2.j("MicroMsg.MultiTaskNewFloatBallView", "cancel StickyAnimation", null);
                ValueAnimator valueAnimator2 = this.f141727f;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f141727f = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator3 = this.f141727f;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(100L);
        }
        ValueAnimator valueAnimator4 = this.f141727f;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new l93.e(i16, i18, i17, i19, this));
        }
        ValueAnimator valueAnimator5 = this.f141727f;
        if (valueAnimator5 != null) {
            valueAnimator5.addListener(new f(this));
        }
        ValueAnimator valueAnimator6 = this.f141727f;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }

    public final void y(boolean z16, boolean z17, boolean z18, int i16) {
        if (this.f141724J == z16 && this.K == z17 && this.I == z18 && this.L == i16) {
            return;
        }
        m2.j("MicroMsg.MultiTaskNewFloatBallView", "updateFloatBallBackground, isSettled:%s, isDockLeft:%s, isManual:%s, state:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18), Integer.valueOf(i16));
        this.L = i16;
        this.I = z18;
        this.f141724J = z16;
        this.K = z17;
    }

    public /* synthetic */ MultiTaskNewFloatBallView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskNewFloatBallView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f141729h = new CopyOnWriteArraySet();
        this.f141730i = new CopyOnWriteArraySet();
        this.f141739u = new Point();
        this.f141740v = new PointF();
        this.f141741w = new Point();
        this.f141742x = -1.0f;
        this.A = true;
        this.B = 16;
        View.inflate(context, R.layout.e9b, this);
        this.f141733o = a.i(context, R.drawable.d16);
        this.f141734p = a.i(context, R.drawable.d16);
        this.f141731m = (FrameLayout) findViewById(R.id.acz);
        this.f141732n = (FrameLayout) findViewById(R.id.kmu);
        this.f141728g = new t(this);
        this.f141726e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f141739u = oj.h(context);
        if (oj.s0() && oj.P(context)) {
            this.f141739u.x = oj.g();
        }
        if (oj.y()) {
            this.f141739u.x = oj.f();
        }
        LayoutTransition layoutTransition = new LayoutTransition();
        this.f141735q = layoutTransition;
        FrameLayout frameLayout = this.f141731m;
        if (frameLayout != null) {
            frameLayout.setLayoutTransition(layoutTransition);
        }
        this.f141736r = getResources().getConfiguration().orientation;
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.D = (WindowManager) systemService;
    }
}
