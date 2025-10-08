package com.tencent.mm.plugin.ball.view;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.k2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.j4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.a;
import ii1.a0;
import ii1.d;
import ii1.i;
import ii1.j;
import ii1.m;
import ii1.p;
import ii1.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import je0.c;
import ji1.c0;
import ji1.e0;
import ki1.e;
import ki1.f;
import ki1.h;
import ki1.k;
import ki1.q;
import ki1.r;
import ki1.s;
import ki1.t;
import ki1.u;
import ki1.v;
import ki1.v0;
import ki1.w;
import ki1.y;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import rd5.t0;
import s65.n6;
import vt.p0;
import wt.k0;
import xh1.x;
import zh1.b0;
import zh1.l;
import zs4.b;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001:B\u001b\b\u0016\u0012\u0006\u00103\u001a\u000202\u0012\b\u00105\u001a\u0004\u0018\u000104\u00a2\u0006\u0004\b6\u00107B#\b\u0016\u0012\u0006\u00103\u001a\u000202\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\u0006\u00108\u001a\u00020\u0005\u00a2\u0006\u0004\b6\u00109J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\u0003R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00058\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u00100\u00a8\u0006;"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/ContentFloatBallView;", "Landroid/widget/FrameLayout;", "Lzh1/b0;", "Landroid/graphics/Point;", "getFloatBallViewSize", "", "getCollapseViewPosY", "", "getCollapseScale", "getCurrentOrientation", "getFloatBallWidth", "getFloatBallHeight", "getFloatBallCurrentWidth", "getViewPosXOnDown", "", "enableClick", "Loh5/f0;", "setEnableClick", "getClickExpandWidth", "alpha", "setAlpha", "Lzh1/l;", "delegate", "setFloatBallViewDelegate", "getCurrentBallPositionX", "getCurrentBallPositionY", "getCurrentBallPosForConflict", "getCurrentBallSizeForConflict", "Lcom/tencent/mm/plugin/ball/view/ContentFloatBallCollapseView;", "s", "Loh5/g;", "getCollapseView", "()Lcom/tencent/mm/plugin/ball/view/ContentFloatBallCollapseView;", "collapseView", "<set-?>", "H", "I", "getPositionY", "()I", "positionY", "Lii1/z;", "Q", "getRecyclerViewHelper", "()Lii1/z;", "recyclerViewHelper", "Lki1/v0;", "R", "getIdleHelper", "()Lki1/v0;", "idleHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ki1/h", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ContentFloatBallView extends FrameLayout implements b0 {
    public static final h T = new h(null);
    public static final g U = oh5.h.a(f.f289727d);
    public static final g V = oh5.h.a(e.f289718d);
    public static final int W;

    /* renamed from: p0 */
    public static final g f87998p0;

    /* renamed from: x0 */
    public static float f87999x0;

    /* renamed from: y0 */
    public static int f88000y0;
    public boolean A;
    public Point B;
    public final PointF C;
    public final Point D;
    public boolean E;
    public boolean F;
    public boolean G;

    /* renamed from: H, reason: from kotlin metadata */
    public int positionY;
    public boolean I;

    /* renamed from: J */
    public int f88001J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public boolean P;

    /* renamed from: Q, reason: from kotlin metadata */
    public final g recyclerViewHelper;

    /* renamed from: R, reason: from kotlin metadata */
    public final g idleHelper;
    public boolean S;

    /* renamed from: d */
    public int f88002d;

    /* renamed from: e */
    public int f88003e;

    /* renamed from: f */
    public Point f88004f;

    /* renamed from: g */
    public int f88005g;

    /* renamed from: h */
    public Vibrator f88006h;

    /* renamed from: i */
    public ValueAnimator f88007i;

    /* renamed from: m */
    public WindowManager f88008m;

    /* renamed from: n */
    public x f88009n;

    /* renamed from: o */
    public final Set f88010o;

    /* renamed from: p */
    public l f88011p;

    /* renamed from: q */
    public boolean f88012q;

    /* renamed from: r */
    public LinearLayout f88013r;

    /* renamed from: s, reason: from kotlin metadata */
    public final g collapseView;

    /* renamed from: t */
    public ContentFloatBallRecyclerView f88015t;

    /* renamed from: u */
    public FloatBackgroundView f88016u;

    /* renamed from: v */
    public int f88017v;

    /* renamed from: w */
    public int f88018w;

    /* renamed from: x */
    public boolean f88019x;

    /* renamed from: y */
    public long f88020y;

    /* renamed from: z */
    public int f88021z;

    static {
        k0 k0Var = (k0) n0.c(k0.class);
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.c9);
        ((p0) k0Var).getClass();
        W = e0.a(dimensionPixelSize);
        f87998p0 = oh5.h.a(ki1.g.f289734d);
        f87999x0 = -1.0f;
        j4.f().getClass();
        f87999x0 = j4.f87758n / 100.0f;
        m2.j("MicroMsg.FloatBallViewV2", "posYPercentOfScreen: " + f87999x0, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static void J(ContentFloatBallView contentFloatBallView, boolean z16, boolean z17, boolean z18, boolean z19, Integer num, boolean z26, a aVar, int i16, Object obj) {
        ContentFloatBallView contentFloatBallView2;
        boolean z27 = (i16 & 4) != 0 ? false : z18;
        boolean z28 = (i16 & 8) != 0 ? true : z19;
        Integer num2 = (i16 & 16) != 0 ? null : num;
        boolean z29 = (i16 & 32) != 0 ? false : z26;
        a aVar2 = (i16 & 64) != 0 ? null : aVar;
        if (contentFloatBallView.v()) {
            return;
        }
        z recyclerViewHelper = contentFloatBallView.getRecyclerViewHelper();
        u uVar = new u(z16, contentFloatBallView, aVar2);
        recyclerViewHelper.getClass();
        m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "setExpand isExpand: " + z16 + ", current: " + z.B + ", startX: " + num2 + ", currentDockLeft: " + z17 + ", force: " + z27, null);
        if (z16 && (!z.B || z27)) {
            if (recyclerViewHelper.f270250p || (contentFloatBallView2 = recyclerViewHelper.f270243f) == null) {
                return;
            }
            if (!z17 || recyclerViewHelper.i()) {
                if (z17 || recyclerViewHelper.j()) {
                    float fIntValue = num2 != null ? num2.intValue() : contentFloatBallView2.getCurrentBallPositionX();
                    float fN = z17 ? 0.0f : contentFloatBallView2.n(false);
                    m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "animateToExpand isDockLeft: " + z17 + ", startX: " + fIntValue + ", endX: " + fN + ", ballPosXWhenDockRight: " + recyclerViewHelper.f270259y + ", ballPosXWhenDockLeft: " + recyclerViewHelper.f270260z, null);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fIntValue, fN);
                    valueAnimatorOfFloat.setInterpolator(z.D);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.addUpdateListener(new j(z17, recyclerViewHelper, num2));
                    valueAnimatorOfFloat.addListener(new i(recyclerViewHelper, uVar));
                    recyclerViewHelper.f270250p = true;
                    new m(recyclerViewHelper, z17, valueAnimatorOfFloat).invoke();
                    com.tencent.mm.plugin.ball.service.i.a(4, 1, z17 ? 2 : 1);
                    return;
                }
                return;
            }
            return;
        }
        if (z16) {
            return;
        }
        if ((z.B || z27) && !recyclerViewHelper.f270250p) {
            ii1.h hVar = new ii1.h(recyclerViewHelper, z17, z29, uVar);
            ContentFloatBallView contentFloatBallView3 = recyclerViewHelper.f270243f;
            if (contentFloatBallView3 == null) {
                return;
            }
            if (!z17 || recyclerViewHelper.i()) {
                if (z17 || recyclerViewHelper.j()) {
                    int floatBallWidth = contentFloatBallView3.getFloatBallWidth();
                    int floatBallCurrentWidth = contentFloatBallView3.getFloatBallCurrentWidth();
                    int i17 = floatBallCurrentWidth - floatBallWidth;
                    float fFloatValue = ((Number) ((n) f87998p0).getValue()).floatValue();
                    int iP = contentFloatBallView3.p(z17, true, (int) fFloatValue, z29 ? floatBallCurrentWidth : floatBallWidth);
                    if (!z17 && !z29) {
                        iP -= i17;
                    }
                    m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "animateToCollapse isDockLeft: " + z17 + ", needAnimation: " + z28 + ", targetPositionX: " + iP + ", floatBallWidth: " + floatBallWidth + ", floatBallCurrentWidth: " + floatBallCurrentWidth + ", diff: " + i17 + ", collapseShowWidth: " + fFloatValue + ", totalScrolledOriginX: 0.0, ballPosXWhenDockLeft: " + recyclerViewHelper.f270260z + ", ballPosXWhenDockRight: " + recyclerViewHelper.f270259y + ", startX: " + num2, null);
                    if (!z28) {
                        if (z17) {
                            a0.b(recyclerViewHelper, true, iP, null, num2, false, z29, false, 64, null);
                        } else {
                            a0.a(recyclerViewHelper, false, iP, null, num2, false, z29, false, 64, null);
                        }
                        hVar.invoke();
                        return;
                    }
                    float[] fArr = new float[2];
                    fArr[0] = num2 != null ? num2.intValue() : contentFloatBallView3.getCurrentBallPositionX();
                    fArr[1] = iP;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr);
                    valueAnimatorOfFloat2.setInterpolator(z.C);
                    valueAnimatorOfFloat2.setDuration(300L);
                    valueAnimatorOfFloat2.addUpdateListener(new ii1.e(z17, recyclerViewHelper, num2, z29));
                    valueAnimatorOfFloat2.addListener(new d(hVar));
                    valueAnimatorOfFloat2.start();
                    recyclerViewHelper.f270250p = true;
                }
            }
        }
    }

    public static /* synthetic */ void M(ContentFloatBallView contentFloatBallView, boolean z16, boolean z17, float f16, boolean z18, Float f17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z17 = contentFloatBallView.A;
        }
        boolean z19 = z17;
        if ((i16 & 4) != 0) {
            f16 = contentFloatBallView.getCollapseScale();
        }
        float f18 = f16;
        if ((i16 & 8) != 0) {
            z18 = false;
        }
        boolean z26 = z18;
        if ((i16 & 16) != 0) {
            f17 = null;
        }
        contentFloatBallView.L(z16, z19, f18, z26, f17);
    }

    public static /* synthetic */ void Q(ContentFloatBallView contentFloatBallView, int i16, Integer num, boolean z16, boolean z17, boolean z18, boolean z19, int i17, Object obj) {
        contentFloatBallView.P(i16, num, z16, z17, (i17 & 16) != 0 ? true : z18, (i17 & 32) != 0 ? true : z19);
    }

    public static /* synthetic */ void T(ContentFloatBallView contentFloatBallView, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            z16 = contentFloatBallView.A;
        }
        contentFloatBallView.S(i16, z16);
    }

    public static void Y(ContentFloatBallView contentFloatBallView, float f16, Integer num, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 1.0f;
        }
        Integer num2 = (i16 & 2) != 0 ? null : num;
        contentFloatBallView.V(0.0f);
        boolean z16 = (contentFloatBallView.f88002d & 32) != 0;
        int i17 = (int) i(contentFloatBallView, false, 1, null);
        int floatBallWidth = contentFloatBallView.getFloatBallWidth();
        int iP = contentFloatBallView.p(contentFloatBallView.A, true, i17, floatBallWidth);
        m2.j("MicroMsg.FloatBallViewV2", "updateViewWhenCollapsed targetX: " + iP + ", fixedY: " + num2 + ", isFloatBallViewDockLeft: " + contentFloatBallView.A + ", isCurrentCollapsedState: " + contentFloatBallView.w() + ", floatBallWidth: " + floatBallWidth + ", collapseWidth: " + i17 + ", isForeground: " + z16, null);
        Q(contentFloatBallView, iP, num2, true, false, true, false, 32, null);
        M(contentFloatBallView, contentFloatBallView.s() && z16, false, contentFloatBallView.getCollapseScale(), false, Float.valueOf(f16), 10, null);
    }

    public final ContentFloatBallCollapseView getCollapseView() {
        return (ContentFloatBallCollapseView) ((n) this.collapseView).getValue();
    }

    private final int getCollapseViewPosY() {
        return getCollapseView().getPositionY();
    }

    public static final float getCollapsedScale() {
        return T.a();
    }

    private final Point getFloatBallViewSize() {
        return new Point(getFloatBallWidth(), getFloatBallHeight());
    }

    public final v0 getIdleHelper() {
        return (v0) ((n) this.idleHelper).getValue();
    }

    private static final int getNavigationBarHeight() {
        int i16 = f88000y0;
        if (i16 != 0) {
            return i16;
        }
        f88000y0 = oj.j(a3.f181960a);
        m2.j("MicroMsg.FloatBallViewV2", "getNavigationBarHeight " + f88000y0, null);
        return f88000y0;
    }

    public final z getRecyclerViewHelper() {
        return (z) ((n) this.recyclerViewHelper).getValue();
    }

    public static float i(ContentFloatBallView contentFloatBallView, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            boolean z17 = contentFloatBallView.A;
        }
        contentFloatBallView.getClass();
        return ((Number) ((n) f87998p0).getValue()).floatValue();
    }

    public final void A(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        if (z16) {
            o.d(this.B);
            f87999x0 = i17 / r2.y;
            j4 j4VarF = j4.f();
            int i18 = (int) (f87999x0 * 100);
            j4VarF.getClass();
            if (j4.f87758n != i18) {
                j4.f87758n = i18;
                r4.H(j4VarF.d()).x("content_percent_y", j4.f87758n);
            }
        }
        this.positionY = i17;
        int floatBallWidth = getFloatBallWidth();
        int floatBallHeight = getFloatBallHeight();
        m2.j("MicroMsg.FloatBallViewV2", "notifyBallPositionChanged-content, x:%s, y:%s, collapseViewPosY: " + getCollapseViewPosY() + ", width: " + floatBallWidth + ", height: " + floatBallHeight + ", isSettled: " + z16 + ", isManual: " + z17 + ", isDockLeft: " + this.A, null);
        Iterator it = ((CopyOnWriteArraySet) this.f88010o).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).a(i16, i17, floatBallWidth, floatBallHeight, z16, this.A, this.L, 1, z17, z18);
        }
    }

    public final void B(boolean z16, boolean z17) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        A(layoutParams2.x, layoutParams2.y, z16, z17, true);
    }

    public final void C() {
        m2.j("MicroMsg.FloatBallViewV2", "onDragStart dockLeft: " + this.A + ", collapseState: " + this.L, null);
        if (this.A) {
            getRecyclerViewHelper().i();
        } else {
            getRecyclerViewHelper().j();
        }
        this.M = w() ? this.A ? 1 : 2 : 0;
        if (w()) {
            b.g(new t(this));
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f88015t;
            if (contentFloatBallRecyclerView != null) {
                int iE = this.A ? getRecyclerViewHelper().e() - 1 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(iE));
                Collections.reverse(arrayList);
                ie0.a.d(contentFloatBallRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "onDragStart", "()V", "Undefined", "scrollToPosition", "(I)V");
                contentFloatBallRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(contentFloatBallRecyclerView, "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "onDragStart", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
    }

    @Override // zh1.b0
    public void D(List ballInfoList, BallInfo ballInfo) {
        int i16;
        o.g(ballInfoList, "ballInfoList");
        getRecyclerViewHelper().D(ballInfoList, ballInfo);
        m2.j("MicroMsg.FloatBallViewV2", "onFloatBallInfoChanged-content ballInfoList: " + ballInfoList.size() + ", showCount: " + getRecyclerViewHelper().e() + "collapse: " + w() + ", lastShowCount: " + this.f88018w + ", pendingUpdateBallSize: " + this.f88019x + ", currentLayoutState: " + this.f88002d + ", lastLayoutState: " + this.f88003e, null);
        this.f88003e = this.f88002d;
        if (com.tencent.mm.app.x.INSTANCE.f51246n) {
            this.f88002d |= 32;
        }
        if (!w() && (i16 = this.f88018w) != -1 && i16 >= getRecyclerViewHelper().e()) {
            this.f88019x = true;
        }
        if (!this.f88019x) {
            X(this.A);
        }
        if (s()) {
            K(false, false, null);
            if (w()) {
                if (getRecyclerViewHelper().e() <= this.f88018w || ballInfoList.size() <= this.f88017v) {
                    Y(this, getIdleHelper().f289873c ? 0.4f : 1.0f, null, 2, null);
                } else {
                    b.g(new t(this));
                    Y(this, 1.0f, null, 2, null);
                    getIdleHelper().c();
                }
            }
        } else {
            t(false, null);
            FloatBackgroundView floatBackgroundView = this.f88016u;
            if (floatBackgroundView != null) {
                floatBackgroundView.a(false);
            }
            Y(this, 0.0f, null, 2, null);
            b.g(new t(this));
        }
        this.f88017v = ballInfoList.size();
        this.f88018w = getRecyclerViewHelper().e();
    }

    public final void E(BallInfo ballInfo) {
        o.g(ballInfo, "ballInfo");
        m2.j("MicroMsg.FloatBallViewV2", "onFloatBallClicked ballInfo: " + ballInfo.f87634d + ", " + ballInfo.f87637g + ", " + ballInfo.f87651x, null);
        T(this, this.A ? 1 : 2, false, 2, null);
        getRecyclerViewHelper().m(false);
        Y(this, getRecyclerViewHelper().e() == 1 ? 0.0f : 1.0f, null, 2, null);
        Iterator it = ((CopyOnWriteArraySet) this.f88010o).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).h();
        }
    }

    public final void F(Configuration configuration) {
        if (configuration == null) {
            return;
        }
        l lVar = this.f88011p;
        Integer numF = lVar != null ? lVar.f() : null;
        m2.j("MicroMsg.FloatBallViewV2", "onConfigurationChanged, orientation:%d, lastOrientation: %d, otherOrientation: %s", Integer.valueOf(configuration.orientation), Integer.valueOf(this.f88021z), numF);
        int i16 = configuration.orientation;
        G(i16, numF != null && i16 == numF.intValue());
        int i17 = configuration.orientation;
        Iterator it = ((CopyOnWriteArraySet) this.f88010o).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).onOrientationChange(i17);
        }
    }

    public final void G(int i16, boolean z16) {
        Point pointL;
        Display defaultDisplay;
        Point point;
        Point point2 = this.B;
        this.B = oj.h(getContext());
        if (oj.s0() && oj.P(getContext())) {
            Point point3 = this.B;
            if (point3 != null) {
                point3.x = oj.g();
            }
            m2.j("MicroMsg.FloatBallViewV2", "processOrientationChanged processMagicWindow " + this.B, null);
        }
        if (oj.y() && (point = this.B) != null) {
            point.x = oj.f();
        }
        WindowManager windowManager = this.f88008m;
        this.K = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? 0 : defaultDisplay.getRotation();
        m2.j("MicroMsg.FloatBallViewV2", "processOrientationChanged, screenResolution: " + this.B + ", lastResolution: " + point2 + ", currentDisplayRotation: " + this.K + ", lastOrientation: " + this.f88021z + ", checkConflict: " + z16, null);
        if (this.f88021z == i16) {
            Integer numValueOf = point2 != null ? Integer.valueOf(point2.x) : null;
            Point point4 = this.B;
            if (o.b(numValueOf, point4 != null ? Integer.valueOf(point4.x) : null)) {
                Integer numValueOf2 = point2 != null ? Integer.valueOf(point2.y) : null;
                Point point5 = this.B;
                if (o.b(numValueOf2, point5 != null ? Integer.valueOf(point5.y) : null)) {
                    return;
                }
            }
        }
        this.f88021z = i16;
        W();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int iP = p(this.A, true, (int) i(this, false, 1, null), getFloatBallWidth());
        getFloatBallHeight();
        getCollapseView().getCurrentMaskHeight();
        int i17 = layoutParams2.x;
        h hVar = T;
        Point point6 = this.B;
        o.d(point6);
        int iB = hVar.b(point6.y, layoutParams2.y);
        Point pointJ = j(i17, iB);
        if (z16 && (pointL = l(pointJ)) != null) {
            iB = pointL.y;
        }
        int i18 = iB;
        m2.j("MicroMsg.FloatBallViewV2", "processOrientationChanged, targetPositionX: " + iP + ", targetPositionY: " + i18 + ", screenResolution: " + this.B, null);
        if (!w()) {
            J(this, false, this.A, true, false, null, false, null, 112, null);
        }
        P(iP, Integer.valueOf(i18), true, false, true, false);
        M(this, s(), this.A, getCollapseScale(), false, null, 24, null);
    }

    public final void H(MotionEvent motionEvent, boolean z16) {
        if (!this.E || z16) {
            this.E = true;
            PointF pointF = this.C;
            pointF.x = motionEvent.getRawX();
            pointF.y = motionEvent.getRawY();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            Point point = this.D;
            point.x = layoutParams2.x;
            point.y = layoutParams2.y;
            m2.j("MicroMsg.FloatBallViewV2", "recordPositionWhenActionDown " + point, null);
        }
    }

    public final void I() {
        ((CopyOnWriteArraySet) this.f88010o).clear();
        ContentFloatBallCollapseView collapseView = getCollapseView();
        collapseView.getClass();
        try {
            WindowManager windowManager = collapseView.f87971d;
            if (windowManager != null) {
                windowManager.removeView(collapseView);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ContentFloatBallCollapseView", th6, "releaseCollapseView exception", new Object[0]);
        }
        this.f88011p = null;
    }

    public final void K(boolean z16, boolean z17, AnimatorListenerAdapter animatorListenerAdapter) {
        if ((this.f88002d & 32) != 0) {
            if (w()) {
                M(this, s(), this.A, 0.0f, false, null, 28, null);
            }
            if (getVisibility() == 0 && z17) {
                m2.j("MicroMsg.FloatBallViewV2", "showContentBall already show", null);
                return;
            }
            if (!z16 || this.f88009n == null) {
                m2.j("MicroMsg.FloatBallViewV2", "showContentBall without animation", null);
                setVisibility(0);
            } else {
                m2.j("MicroMsg.FloatBallViewV2", "showContentBall with animation", null);
                x xVar = this.f88009n;
                o.d(xVar);
                xVar.f(animatorListenerAdapter);
            }
        }
    }

    public final void L(boolean z16, boolean z17, float f16, boolean z18, Float f17) {
        if (z16) {
            U(z17, f16, z18);
        }
        ContentFloatBallCollapseView collapseView = getCollapseView();
        if (!o.b(collapseView.f87976i, Boolean.valueOf(z17))) {
            collapseView.f87976i = Boolean.valueOf(z17);
            RelativeLayout relativeLayout = collapseView.f87972e;
            ViewGroup.LayoutParams layoutParams = null;
            if (relativeLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = null;
                } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                    if (z17) {
                        ((FrameLayout.LayoutParams) layoutParams2).gravity = 8388629;
                    } else {
                        ((FrameLayout.LayoutParams) layoutParams2).gravity = 8388627;
                    }
                }
                relativeLayout.setLayoutParams(layoutParams2);
            }
            RoundCornerRelativeLayout roundCornerRelativeLayout = collapseView.f87973f;
            if (roundCornerRelativeLayout != null) {
                ViewGroup.LayoutParams layoutParams3 = roundCornerRelativeLayout.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = null;
                } else if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                    if (z17) {
                        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                        layoutParams4.removeRule(20);
                        layoutParams4.addRule(21);
                        ContentFloatBallView contentFloatBallView = collapseView.f87977m;
                        layoutParams4.setMarginEnd(contentFloatBallView != null ? (int) contentFloatBallView.getClickExpandWidth() : 0);
                    } else {
                        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams3;
                        layoutParams5.removeRule(21);
                        layoutParams5.addRule(20);
                        ContentFloatBallView contentFloatBallView2 = collapseView.f87977m;
                        layoutParams5.setMarginStart(contentFloatBallView2 != null ? (int) contentFloatBallView2.getClickExpandWidth() : 0);
                    }
                }
                roundCornerRelativeLayout.setLayoutParams(layoutParams3);
            }
            FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout = collapseView.f87974g;
            if (floatBallRoundCornerFrameLayout != null) {
                ViewGroup.LayoutParams layoutParams6 = floatBallRoundCornerFrameLayout.getLayoutParams();
                if (layoutParams6 == null) {
                    layoutParams6 = null;
                } else if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                    if (z17) {
                        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                        layoutParams7.removeRule(20);
                        layoutParams7.addRule(21);
                        ContentFloatBallView contentFloatBallView3 = collapseView.f87977m;
                        layoutParams7.setMarginEnd(contentFloatBallView3 != null ? (int) contentFloatBallView3.getClickExpandWidth() : 0);
                    } else {
                        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams6;
                        layoutParams8.removeRule(21);
                        layoutParams8.addRule(20);
                        ContentFloatBallView contentFloatBallView4 = collapseView.f87977m;
                        layoutParams8.setMarginStart(contentFloatBallView4 != null ? (int) contentFloatBallView4.getClickExpandWidth() : 0);
                    }
                }
                floatBallRoundCornerFrameLayout.setLayoutParams(layoutParams6);
            }
            WeImageView weImageView = collapseView.f87975h;
            if (weImageView != null) {
                ViewGroup.LayoutParams layoutParams9 = weImageView.getLayoutParams();
                if (layoutParams9 != null) {
                    if (layoutParams9 instanceof RelativeLayout.LayoutParams) {
                        if (z17) {
                            RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
                            layoutParams10.removeRule(18);
                            layoutParams10.addRule(19, R.id.sez);
                        } else {
                            RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) layoutParams9;
                            layoutParams11.removeRule(19);
                            layoutParams11.addRule(18, R.id.sez);
                        }
                    }
                    layoutParams = layoutParams9;
                }
                weImageView.setLayoutParams(layoutParams);
            }
        }
        N(z16, f17);
    }

    public final void N(boolean z16, Float f16) {
        if (z16) {
            R(f16 != null ? f16.floatValue() : getIdleHelper().f289873c ? 0.4f : 1.0f);
            getCollapseView().setVisibility(0);
        } else {
            R(f16 != null ? f16.floatValue() : 0.0f);
            ((t0) t0.f344539d).B(new v(this));
        }
    }

    public final void O(boolean z16, int i16, int i17, int i18, int i19, boolean z17, a aVar) {
        if (v()) {
            return;
        }
        m2.j("MicroMsg.FloatBallViewV2", "startStickyAnimation stickToLeft: " + z16 + ", startPositionX: " + i16 + ", startPositionY: " + i17 + ", targetPositionX: " + i18 + ", targetPositionY: " + i19 + ", manual: " + z17, null);
        ValueAnimator valueAnimator = this.f88007i;
        if (valueAnimator != null) {
            o.d(valueAnimator);
            if (valueAnimator.isRunning()) {
                m2.j("MicroMsg.FloatBallViewV2", "cancelStickyAnimation", null);
                ValueAnimator valueAnimator2 = this.f88007i;
                o.d(valueAnimator2);
                valueAnimator2.cancel();
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f88007i = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new w(i16, i18, i17, i19, this));
            valueAnimatorOfFloat.addListener(new ki1.x(aVar, this));
        }
        this.f88012q = true;
        ValueAnimator valueAnimator3 = this.f88007i;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void P(int i16, Integer num, boolean z16, boolean z17, boolean z18, boolean z19) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i17 = layoutParams2.x;
        int iIntValue = layoutParams2.y;
        if (i17 == i16 && num != null && iIntValue == num.intValue()) {
            return;
        }
        layoutParams2.x = i16;
        layoutParams2.y = num != null ? num.intValue() : iIntValue;
        try {
            WindowManager windowManager = this.f88008m;
            if (windowManager != null) {
                windowManager.updateViewLayout(this, layoutParams2);
            }
            if (z18) {
                if (num != null) {
                    iIntValue = num.intValue();
                }
                A(i16, iIntValue, z16, z17, z19);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.FloatBallViewV2", th6, "updateBallPosition fail", new Object[0]);
        }
    }

    public final void R(float f16) {
        getCollapseView().setAlpha(f16);
    }

    public final void S(int i16, boolean z16) {
        m2.j("MicroMsg.FloatBallViewV2", "updateCollapseState state: " + i16 + ", currentState: " + this.L + ", targetDockLeft: " + z16, null);
        int i17 = this.L;
        if (i17 != i16) {
            Iterator it = ((CopyOnWriteArraySet) this.f88010o).iterator();
            while (it.hasNext()) {
                ((zh1.e0) it.next()).b(null, i17, i16);
            }
        }
        this.L = i16;
        if (!zh1.j.a(i16)) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f88015t;
            if (contentFloatBallRecyclerView != null) {
                contentFloatBallRecyclerView.requestFocus();
                return;
            }
            return;
        }
        getIdleHelper().c();
        if (this.f88019x) {
            this.f88019x = false;
            X(z16);
        }
    }

    public final void U(boolean z16, float f16, boolean z17) {
        float collapseScale;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i16 = layoutParams2.x;
        int i17 = layoutParams2.y;
        if (z16) {
            float floatBallWidth = (getFloatBallWidth() + i16) - c0.f280157i;
            float collapseScale2 = 1 + getCollapseScale();
            float f17 = ii1.b.f270190d;
            float f18 = ii1.b.f270191e;
            collapseScale = (floatBallWidth + (collapseScale2 * f18)) - ((f16 - getCollapseScale()) * f18);
        } else {
            float f19 = ii1.b.f270190d;
            collapseScale = i16 + (ii1.b.f270191e * f16);
        }
        float f26 = ii1.b.f270190d;
        float f27 = i17 + ii1.b.f270191e;
        int floatBallWidth2 = getFloatBallWidth();
        if (layoutParams2.width > floatBallWidth2 && ((!z16 && !z17) || (z16 && z17))) {
            collapseScale += r0 - floatBallWidth2;
        }
        int i18 = (int) collapseScale;
        if (i18 == i16 && ((int) f27) == i17) {
            return;
        }
        getCollapseView().b(f16, i18, (int) f27, z16);
    }

    public final void V(float f16) {
        if (f16 == 0.0f) {
            setAlpha(0.0f);
            setVisibility(8);
            return;
        }
        setAlpha(f16);
        if (getAlpha() <= 0.0f || getVisibility() == 0) {
            return;
        }
        ((t0) t0.f344539d).B(new y(this));
    }

    public final void W() {
        Point floatBallViewSize = getFloatBallViewSize();
        int i16 = floatBallViewSize.x;
        int i17 = floatBallViewSize.y;
        if (this.f88004f == null) {
            this.f88004f = new Point();
        }
        Point point = this.f88004f;
        if (point != null) {
            point.x = i16;
            point.y = i17;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        if (i16 == 0 || i17 == 0) {
            layoutParams2.width = 0;
            layoutParams2.height = 0;
        } else {
            layoutParams2.width = i16;
            layoutParams2.height = i17;
        }
        try {
            WindowManager windowManager = this.f88008m;
            if (windowManager != null) {
                windowManager.updateViewLayout(this, layoutParams2);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallViewV2", e16, "updateFloatBallViewSize exception", new Object[0]);
        }
        m2.j("MicroMsg.FloatBallViewV2", "updateFloatBallViewSize, width:%s, height:%s", Integer.valueOf(layoutParams2.width), Integer.valueOf(layoutParams2.height));
    }

    public final void X(boolean z16) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i16 = layoutParams2.x;
        int i17 = layoutParams2.y;
        Point floatBallViewSize = getFloatBallViewSize();
        int iP = p(z16, w(), (int) i(this, false, 1, null), getFloatBallWidth());
        h hVar = T;
        Point point = this.B;
        o.d(point);
        int iB = hVar.b(point.y, layoutParams2.y);
        m2.j("MicroMsg.FloatBallViewV2", "updateFloatBallViewSizeAndPosition isDockLeft: " + z16 + ", currentSize: (" + layoutParams2.width + ", " + layoutParams2.height + "), targetSize: " + floatBallViewSize + ", curPos: (" + i16 + ", " + i17 + "), targetPos: (" + iP + ", " + iB + ')', null);
        try {
            if (floatBallViewSize.x == layoutParams2.width && floatBallViewSize.y == layoutParams2.height && i16 == iP && i17 == iB) {
                return;
            }
            layoutParams2.x = iP;
            layoutParams2.y = iB;
            WindowManager windowManager = this.f88008m;
            if (windowManager != null) {
                windowManager.updateViewLayout(this, layoutParams2);
            }
            ((t0) t0.f344539d).B(new ki1.z(layoutParams2, floatBallViewSize, this));
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallViewV2", e16, "updateFloatBallViewSizeAndPosition exception", new Object[0]);
        }
    }

    public final void d(FloatBackgroundView floatBackgroundView) {
        this.f88016u = floatBackgroundView;
        getRecyclerViewHelper().f270242e = floatBackgroundView;
    }

    public final boolean e(MotionEvent motionEvent) {
        boolean z16 = this.A;
        PointF pointF = this.C;
        float rawX = z16 ? motionEvent.getRawX() - pointF.x : -(motionEvent.getRawX() - pointF.x);
        float fI = i(this, false, 1, null);
        float f16 = c0.f280157i - fI;
        float f17 = ii1.b.f270190d;
        boolean z17 = rawX >= f16 - ii1.b.f270191e;
        m2.j("MicroMsg.FloatBallViewV2", "canExpandWhenDrag offsetX " + rawX + ", collapseShowWidth " + fI + ", diff: " + (rawX - fI) + ", canExpand: " + z17, null);
        return z17;
    }

    public final void f() {
        this.N = false;
        if (this.M == 0) {
            if (this.A) {
                float currentBallPositionX = getCurrentBallPositionX();
                float f16 = ii1.b.f270190d;
                float f17 = currentBallPositionX + ii1.b.f270191e;
                m2.j("MicroMsg.FloatBallViewV2", "checkCanSwitchEdge-canChangeRight firstItemLeft: " + f17 + ", screenResolution: " + this.B, null);
                Point point = this.B;
                if (point != null) {
                    this.N = f17 > ((float) point.x) * 0.3f;
                }
            } else {
                float currentBallPositionX2 = getCurrentBallPositionX() + getFloatBallCurrentWidth();
                float f18 = ii1.b.f270190d;
                float f19 = currentBallPositionX2 - ii1.b.f270191e;
                m2.j("MicroMsg.FloatBallViewV2", "checkCanSwitchEdge-canChangeLeft lastItemRight: " + f19 + ", screenResolution: " + this.B, null);
                Point point2 = this.B;
                if (point2 != null) {
                    int i16 = point2.x;
                    this.N = ((float) i16) - f19 > ((float) i16) * 0.3f;
                }
            }
        }
        if (!this.N || this.P) {
            return;
        }
        this.P = true;
        Vibrator vibrator = this.f88006h;
        if (vibrator != null) {
            vibrator.vibrate(20L);
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        PointF pointF = this.C;
        return Math.abs((double) (rawX - pointF.x)) > ((double) this.f88005g) || Math.abs((double) (motionEvent.getRawY() - pointF.y)) > ((double) this.f88005g);
    }

    public final float getClickExpandWidth() {
        return ((Number) ((n) V).getValue()).floatValue();
    }

    public final float getCollapseScale() {
        return T.a();
    }

    public final Point getCurrentBallPosForConflict() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        return j(layoutParams2.x, layoutParams2.y);
    }

    public final int getCurrentBallPositionX() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        return ((WindowManager.LayoutParams) layoutParams).x;
    }

    public final int getCurrentBallPositionY() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        return ((WindowManager.LayoutParams) layoutParams).y;
    }

    public final Point getCurrentBallSizeForConflict() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        return k(layoutParams2.width, layoutParams2.height);
    }

    /* renamed from: getCurrentOrientation, reason: from getter */
    public final int getF88021z() {
        return this.f88021z;
    }

    public final int getFloatBallCurrentWidth() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return getFloatBallWidth();
        }
        int i16 = layoutParams2.width;
        int floatBallWidth = getFloatBallWidth();
        return i16 >= floatBallWidth ? i16 : floatBallWidth;
    }

    public final int getFloatBallHeight() {
        return c0.f280158j;
    }

    public final int getFloatBallWidth() {
        Point point = this.B;
        if (point != null) {
            o.d(point);
            if (point.x > 0) {
                int iE = c0.f280157i * getRecyclerViewHelper().e();
                Point point2 = this.B;
                o.d(point2);
                return Math.min(iE, point2.x);
            }
        }
        return c0.f280157i * getRecyclerViewHelper().e();
    }

    public final int getPositionY() {
        return this.positionY;
    }

    public final int getViewPosXOnDown() {
        return this.D.x;
    }

    public final void h() {
        if (this.F) {
            m2.j("MicroMsg.FloatBallViewV2", "collapseFloatBall isDragging and ignore", null);
            return;
        }
        if (x()) {
            if (this.A) {
                ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f88015t;
                if (contentFloatBallRecyclerView != null) {
                    int iE = getRecyclerViewHelper().e() - 1;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(iE));
                    Collections.reverse(arrayList);
                    ie0.a.d(contentFloatBallRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "collapseFloatBall", "()V", "Undefined", "scrollToPosition", "(I)V");
                    contentFloatBallRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(contentFloatBallRecyclerView, "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "collapseFloatBall", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
            } else {
                ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = this.f88015t;
                if (contentFloatBallRecyclerView2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(contentFloatBallRecyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "collapseFloatBall", "()V", "Undefined", "scrollToPosition", "(I)V");
                    contentFloatBallRecyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(contentFloatBallRecyclerView2, "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "collapseFloatBall", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
            }
            com.tencent.mm.plugin.ball.service.i.a(1, 2, this.A ? 1 : 2);
            ((t0) t0.f344539d).B(new ki1.i(this));
        }
    }

    public final Point j(int i16, int i17) {
        int floatBallHeight = (int) ((getFloatBallHeight() - getCollapseView().getCurrentMaskHeight()) / 2.0f);
        float f16 = ii1.b.f270190d;
        return new Point(i16 + ((int) ii1.b.f270191e), (i17 + floatBallHeight) - W);
    }

    public final Point k(int i16, int i17) {
        return new Point(i16, getCollapseView().getCurrentMaskHeight() + (W * 2));
    }

    public final Point l(Point point) {
        int i16;
        int i17;
        Boolean boolE;
        l lVar = this.f88011p;
        Point pointB = lVar != null ? lVar.b() : null;
        l lVar2 = this.f88011p;
        Point pointC = lVar2 != null ? lVar2.c() : null;
        l lVar3 = this.f88011p;
        boolean zBooleanValue = (lVar3 == null || (boolE = lVar3.e()) == null) ? false : boolE.booleanValue();
        m2.j("MicroMsg.FloatBallViewV2", "getFixedPositionAfterConflictFix otherBallViewSize: " + pointB + ", otherBallViewPos: " + pointC + ", otherBallViewDockLeft: " + zBooleanValue, null);
        if (pointB == null || (i16 = pointB.x) == 0 || (i17 = pointB.y) == 0 || pointC == null) {
            return null;
        }
        Point pointO = o(point, pointC.x, pointC.y, i16, i17, zBooleanValue);
        m2.j("MicroMsg.FloatBallViewV2", "getFixedPositionAfterConflictFix fixedPos: " + pointO, null);
        return pointO;
    }

    public final int m(boolean z16) {
        int iFloatValue = (int) ((Number) ((n) f87998p0).getValue()).floatValue();
        int floatBallWidth = getFloatBallWidth();
        int i16 = this.K;
        Point point = this.B;
        o.d(point);
        return q(true, z16, iFloatValue, floatBallWidth, i16, point.x);
    }

    public final int n(boolean z16) {
        int iFloatValue = (int) ((Number) ((n) f87998p0).getValue()).floatValue();
        int floatBallCurrentWidth = getFloatBallCurrentWidth();
        int i16 = this.K;
        Point point = this.B;
        o.d(point);
        return q(false, z16, iFloatValue, floatBallCurrentWidth, i16, point.x);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0038, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Point o(android.graphics.Point r9, int r10, int r11, int r12, int r13, boolean r14) {
        /*
            r8 = this;
            boolean r0 = r8.v()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r8.getCurrentBallPositionX()
            boolean r2 = r8.A
            r3 = 0
            if (r2 == 0) goto L13
            r2 = r3
            goto L14
        L13:
            r2 = r0
        L14:
            if (r9 == 0) goto L19
            int r9 = r9.y
            goto L1d
        L19:
            int r9 = r8.getCollapseViewPosY()
        L1d:
            r4 = 1
            float r5 = i(r8, r3, r4, r1)
            int r5 = (int) r5
            int r6 = ii1.b.f270193g
            int r7 = com.tencent.mm.plugin.ball.view.ContentFloatBallView.W
            int r7 = r7 * 2
            int r6 = r6 + r7
            boolean r7 = r8.A
            if (r14 != r7) goto L94
            if (r2 <= r10) goto L35
            int r5 = r10 + r12
            if (r5 <= r2) goto L39
            goto L38
        L35:
            int r2 = r2 + r5
            if (r2 <= r10) goto L39
        L38:
            r3 = r4
        L39:
            if (r3 != 0) goto L3c
            goto L94
        L3c:
            ki1.l r2 = new ki1.l
            r2.<init>(r8, r6)
            int r2 = ji1.g0.c(r11, r13, r9, r6, r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getTargetPositionAfterConflictFix x: "
            r3.<init>(r4)
            r3.append(r10)
            java.lang.String r10 = ", y: "
            r3.append(r10)
            r3.append(r11)
            java.lang.String r10 = ", width: "
            r3.append(r10)
            r3.append(r12)
            java.lang.String r10 = ", height: "
            r3.append(r10)
            r3.append(r13)
            java.lang.String r10 = ", isDockLeft: "
            r3.append(r10)
            r3.append(r14)
            java.lang.String r10 = ", targetCollapsePosY: "
            r3.append(r10)
            r3.append(r2)
            java.lang.String r10 = r3.toString()
            java.lang.String r11 = "MicroMsg.FloatBallViewV2"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r10, r1)
            if (r2 == r9) goto L94
            android.graphics.Point r9 = new android.graphics.Point
            float r10 = (float) r2
            int r11 = r8.getFloatBallHeight()
            int r11 = r11 - r6
            float r11 = (float) r11
            r12 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 / r12
            float r10 = r10 - r11
            int r10 = (int) r10
            r9.<init>(r0, r10)
            return r9
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.ContentFloatBallView.o(android.graphics.Point, int, int, int, int, boolean):android.graphics.Point");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int i16;
        super.onAttachedToWindow();
        m2.j("MicroMsg.FloatBallViewV2", "onAttachedToWindow isCurrentCollapsedState: " + w(), null);
        if (!x()) {
            W();
            Point pointL = l(null);
            Y(this, 0.0f, pointL != null ? Integer.valueOf(pointL.y) : null, 1, null);
            getIdleHelper().c();
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int floatBallWidth = getFloatBallWidth();
        int iP = p(this.A, false, (int) i(this, false, 1, null), floatBallWidth);
        h hVar = T;
        Point point = this.B;
        o.d(point);
        int iB = hVar.b(point.y, layoutParams2.y);
        m2.j("MicroMsg.FloatBallViewV2", "onAttachedToWindow targetX: " + iP + ", targetY: " + iB + ", isFloatBallViewDockLeft: " + this.A + ", isCurrentCollapsedState: " + w() + ", floatBallWidth: " + floatBallWidth, null);
        int i17 = layoutParams2.x;
        if (i17 == iP && (i16 = layoutParams2.y) == iB) {
            A(i17, i16, true, false, true);
        } else {
            Q(this, iP, Integer.valueOf(iB), true, false, true, false, 32, null);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        F(newConfig);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f88007i;
        if (valueAnimator != null) {
            o.d(valueAnimator);
            valueAnimator.cancel();
            this.f88007i = null;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        boolean z16;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        c2 adapter;
        o.g(ev5, "ev");
        if (v()) {
            m2.j("MicroMsg.FloatBallViewV2", "onInterceptTouchEvent isAnimating and intercept", null);
            return true;
        }
        ev5.getAction();
        ev5.getRawX();
        ev5.getRawY();
        if (ev5.getAction() == 0 || !this.E) {
            H(ev5, ev5.getAction() == 0);
        }
        if (!(this.L == 0)) {
            m2.j("MicroMsg.FloatBallViewV2", "onInterceptTouchEvent intercept when collapsed", null);
            return true;
        }
        if (this.f88019x && ev5.getAction() == 0 && ji1.a0.a(this.f88015t, (int) ev5.getRawX(), (int) ev5.getRawY())) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f88015t;
            int itemCount = (contentFloatBallRecyclerView == null || (adapter = contentFloatBallRecyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount();
            int rawX = (int) ev5.getRawX();
            int rawY = (int) ev5.getRawY();
            int i16 = 0;
            while (true) {
                if (i16 < itemCount) {
                    ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = this.f88015t;
                    if (contentFloatBallRecyclerView2 != null && (layoutManager = contentFloatBallRecyclerView2.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i16)) != null && n6.a(viewFindViewByPosition, rawX, rawY)) {
                        m2.j("MicroMsg.FloatBallViewV2", "checkInRecyclerViewItem in pos: " + i16, null);
                        z16 = true;
                        break;
                    }
                    i16++;
                } else {
                    m2.s("MicroMsg.FloatBallViewV2", "checkClickInRecyclerView not in any item", null);
                    z16 = false;
                    break;
                }
            }
            if (!z16) {
                m2.j("MicroMsg.FloatBallViewV2", "onInterceptTouchEvent intercept down when expanded", null);
                return true;
            }
        }
        if (ev5.getAction() != 2) {
            return false;
        }
        if (g(ev5)) {
            m2.j("MicroMsg.FloatBallViewV2", "onInterceptTouchEvent not intercept moved when expanded", null);
            return false;
        }
        m2.j("MicroMsg.FloatBallViewV2", "onInterceptTouchEvent not intercept when expanded", null);
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        event.getAction();
        int action = event.getAction();
        if (action != 0) {
            Set set = this.f88010o;
            Point point = this.D;
            PointF pointF = this.C;
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        m2.j("MicroMsg.FloatBallViewV2", "ACTION_CANCEL", null);
                    }
                } else {
                    if (this.G) {
                        return true;
                    }
                    if (!this.F && g(event)) {
                        this.F = true;
                        C();
                        int i16 = point.x;
                        int i17 = point.y;
                        Iterator it = ((CopyOnWriteArraySet) set).iterator();
                        while (it.hasNext()) {
                            ((zh1.e0) it.next()).d(i16, i17);
                        }
                    }
                    if (this.F) {
                        int rawX = (int) (point.x + (event.getRawX() - pointF.x));
                        int rawY = (int) (point.y + (event.getRawY() - pointF.y));
                        Point point2 = this.B;
                        o.d(point2);
                        int i18 = point2.y - c0.f280158j;
                        int i19 = c0.f280159k;
                        int iMax = Math.max(Math.min(rawY, i18 - i19), i19);
                        boolean z16 = this.L == 0;
                        event.getRawX();
                        if (this.A) {
                            if (!z16 || event.getRawX() - pointF.x <= 0.0f) {
                                a0.b(getRecyclerViewHelper(), true, rawX, z16 ? null : Integer.valueOf(iMax), null, true, false, w(), 32, null);
                            } else {
                                Q(this, rawX, null, false, true, false, false, 32, null);
                            }
                        } else if (!z16 || event.getRawX() - pointF.x >= 0.0f) {
                            a0.a(getRecyclerViewHelper(), false, rawX, z16 ? null : Integer.valueOf(iMax), null, true, false, w(), 32, null);
                        } else {
                            Q(this, rawX, null, false, true, false, false, 32, null);
                        }
                        f();
                        return false;
                    }
                }
            } else {
                if (this.G) {
                    this.G = false;
                    return true;
                }
                this.E = false;
                if (!this.F && !g(event)) {
                    Q(this, point.x, Integer.valueOf(point.y), true, false, true, false, 32, null);
                    if (this.I) {
                        z(pointF.x, pointF.y);
                        if (this.f88019x) {
                            if ((this.L == 0) && ji1.a0.a(this.f88015t, (int) event.getRawX(), (int) event.getRawY())) {
                                m2.j("MicroMsg.FloatBallViewV2", "onTouchEvent is in recyclerView and try collapse", null);
                                h();
                            }
                        }
                    }
                    return true;
                }
                if (this.F) {
                    this.F = false;
                    r(event);
                    this.M = -1;
                    this.N = false;
                    this.P = false;
                    Iterator it5 = ((CopyOnWriteArraySet) set).iterator();
                    while (it5.hasNext()) {
                        ((zh1.e0) it5.next()).f();
                    }
                }
            }
        } else {
            this.F = false;
            H(event, true);
            if (v()) {
                this.G = true;
            }
        }
        return true;
    }

    public final int p(boolean z16, boolean z17, int i16, int i17) {
        int i18 = this.K;
        Point point = this.B;
        o.d(point);
        return q(z16, z17, i16, i17, i18, point.x);
    }

    public final int q(boolean z16, boolean z17, int i16, int i17, int i18, int i19) {
        int i26 = z16 ? z17 ? i16 - i17 : 0 : z17 ? i19 - i16 : i19 - i17;
        return !z17 ? z16 ? i26 + 0 : i26 - 0 : i26;
    }

    public final void r(MotionEvent event) {
        boolean z16;
        o.g(event, "event");
        int i16 = this.M;
        boolean z17 = i16 == 0;
        boolean zA = zh1.j.a(i16);
        m2.j("MicroMsg.FloatBallViewV2", "handleTouchUp dockLeft: " + this.A + ", collapseStateWhenDragStart: " + this.M + ", canSwitchEdgeWhenDrag: " + this.N + ", isExpandWhenDrag: " + z17 + ", isCollapseWhenDrag: " + zA + ", canCollapse: " + getRecyclerViewHelper().f270245h, null);
        int i17 = this.M;
        if (i17 == 1 || ((z16 = this.A) && z17 && !this.N)) {
            if (e(event) || (z17 && !getRecyclerViewHelper().f270245h)) {
                T(this, 0, false, 2, null);
                M(this, false, false, 0.0f, false, null, 30, null);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                m2.j("MicroMsg.FloatBallViewV2", "handleTouchUp-left expand currentPos: (%s, %s)", Integer.valueOf(layoutParams2.x), Integer.valueOf(layoutParams2.y));
                if (layoutParams2.x <= 0) {
                    J(this, true, this.A, z17, false, null, false, null, 120, null);
                    com.tencent.mm.plugin.ball.service.i.a(2, 1, this.A ? 2 : 1);
                } else {
                    getRecyclerViewHelper().m(true);
                    O(true, layoutParams2.x, layoutParams2.y, m(false), layoutParams2.y, false, new ki1.n(this));
                }
            } else {
                m2.j("MicroMsg.FloatBallViewV2", "handleTouchUp-left collapse", null);
                J(this, false, this.A, zA, false, null, false, null, 120, null);
                com.tencent.mm.plugin.ball.service.i.a(2, 2, this.A ? 1 : 2);
            }
        } else if (i17 == 2 || !(z16 || !z17 || this.N)) {
            if (e(event) || (z17 && !getRecyclerViewHelper().f270245h)) {
                T(this, 0, false, 2, null);
                M(this, false, false, 0.0f, false, null, 30, null);
                ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
                o.e(layoutParams3, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                WindowManager.LayoutParams layoutParams4 = (WindowManager.LayoutParams) layoutParams3;
                m2.j("MicroMsg.FloatBallViewV2", "handleTouchUp-right expand currentPos: (%s, %s)", Integer.valueOf(layoutParams4.x), Integer.valueOf(layoutParams4.y));
                if (layoutParams4.x > n(false)) {
                    J(this, true, this.A, z17, false, null, false, null, 120, null);
                    com.tencent.mm.plugin.ball.service.i.a(2, 1, this.A ? 2 : 1);
                } else {
                    getRecyclerViewHelper().m(true);
                    O(false, layoutParams4.x, layoutParams4.y, n(false), layoutParams4.y, false, new ki1.o(this));
                }
            } else {
                m2.j("MicroMsg.FloatBallViewV2", "handleTouchUp-right collapse", null);
                J(this, false, this.A, zA, false, null, false, null, 120, null);
                com.tencent.mm.plugin.ball.service.i.a(2, 2, this.A ? 1 : 2);
            }
        } else if (z17 && this.N) {
            getRecyclerViewHelper().p(!this.A);
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f88015t;
            if (contentFloatBallRecyclerView != null) {
                contentFloatBallRecyclerView.invalidate();
            }
            boolean z18 = !this.A;
            M(this, false, z18, 0.0f, false, null, 28, null);
            int currentBallPositionX = getCurrentBallPositionX();
            m2.j("MicroMsg.FloatBallViewV2", "handleSwitchEdge dockLeft: " + this.A + ", startX: " + currentBallPositionX, null);
            if (z18) {
                getRecyclerViewHelper().i();
            } else {
                getRecyclerViewHelper().j();
            }
            com.tencent.mm.plugin.ball.service.i.a(2, 3, z18 ? 1 : 2);
            J(this, false, z18, true, false, Integer.valueOf(currentBallPositionX), true, new ki1.m(this, z18), 8, null);
        }
        this.P = false;
        this.E = false;
    }

    public final boolean s() {
        return !getRecyclerViewHelper().f270246i.isEmpty();
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        int i16;
        super.setAlpha(f16);
        if (((int) getAlpha()) == 1 && getVisibility() == 0 && (i16 = getResources().getConfiguration().orientation) != this.f88021z) {
            m2.j("MicroMsg.FloatBallViewV2", "checkOrientationIfNeed currentOrientation: %d, lastOrientation: %d", Integer.valueOf(i16), Integer.valueOf(this.f88021z));
            G(i16, false);
        }
    }

    public final void setEnableClick(boolean z16) {
        this.I = z16;
    }

    public final void setFloatBallViewDelegate(l delegate) {
        o.g(delegate, "delegate");
        this.f88011p = delegate;
    }

    public final void t(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        N(false, null);
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatBallViewV2", "hideContentBall already hide", null);
            return;
        }
        if (!z16 || this.f88009n == null) {
            m2.j("MicroMsg.FloatBallViewV2", "hideContentBall without animation", null);
            setVisibility(8);
        } else {
            m2.j("MicroMsg.FloatBallViewV2", "hideContentBall with animation", null);
            x xVar = this.f88009n;
            o.d(xVar);
            xVar.e(animatorListenerAdapter);
        }
    }

    public final void u(Context context) {
        Display defaultDisplay;
        Point point;
        Point point2;
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f88008m = (WindowManager) systemService;
        View.inflate(context, R.layout.e99, this);
        this.f88013r = (LinearLayout) findViewById(R.id.soh);
        String string = context.getString(R.string.jp9);
        LinearLayout linearLayout = this.f88013r;
        o.d(linearLayout);
        linearLayout.setContentDescription(string);
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = (ContentFloatBallRecyclerView) findViewById(R.id.sqb);
        this.f88015t = contentFloatBallRecyclerView;
        if (contentFloatBallRecyclerView != null) {
            contentFloatBallRecyclerView.setContentFloatBallView(this);
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = this.f88015t;
        k2 itemAnimator = contentFloatBallRecyclerView2 != null ? contentFloatBallRecyclerView2.getItemAnimator() : null;
        if (itemAnimator != null) {
            itemAnimator.f7811e = 200L;
        }
        ContentFloatBallCollapseView collapseView = getCollapseView();
        collapseView.getClass();
        collapseView.f87977m = this;
        getCollapseView().setOnClickListener(new q(this));
        int rotation = 0;
        N(false, null);
        v0 idleHelper = getIdleHelper();
        r rVar = new r(this);
        idleHelper.getClass();
        idleHelper.f289874d = rVar;
        j4.f().getClass();
        boolean z16 = j4.f87759o;
        m2.j("MicroMsg.FloatBallViewV2", "updateFloatBallViewDockLeft targetDockLeft: " + z16, null);
        this.A = z16;
        z recyclerViewHelper = getRecyclerViewHelper();
        ContentFloatBallRecyclerView contentFloatBallRecyclerView3 = this.f88015t;
        boolean z17 = this.A;
        recyclerViewHelper.getClass();
        recyclerViewHelper.p(z17);
        ah0.v.V(new p(recyclerViewHelper, contentFloatBallRecyclerView3, this));
        getRecyclerViewHelper().p(this.A);
        boolean z18 = this.A;
        this.L = z18 ? 1 : 2;
        float f16 = ii1.b.f270190d;
        ContentFloatBallRecyclerView contentFloatBallRecyclerView4 = this.f88015t;
        if (contentFloatBallRecyclerView4 != null) {
            contentFloatBallRecyclerView4.setDockLeft(z18);
        }
        this.f88009n = new x(this);
        Object systemService2 = context.getSystemService("vibrator");
        o.e(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
        this.f88006h = (Vibrator) systemService2;
        this.f88005g = ViewConfiguration.get(context).getScaledTouchSlop() / 2;
        this.B = oj.h(context);
        j4.f().getClass();
        f87999x0 = j4.f87758n / 100.0f;
        if (oj.s0() && oj.P(context) && (point2 = this.B) != null) {
            point2.x = oj.g();
        }
        if (oj.y() && (point = this.B) != null) {
            point.x = oj.f();
        }
        this.f88021z = getResources().getConfiguration().orientation;
        this.f88001J = oj.p(getContext());
        WindowManager windowManager = this.f88008m;
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            rotation = defaultDisplay.getRotation();
        }
        this.K = rotation;
        m2.j("MicroMsg.FloatBallViewV2", "initFloatBallView statusBar: " + this.f88001J + ", screenResolution: " + this.B + ", scaleTouchSlop: " + this.f88005g + ", orientation: " + this.f88021z + ", currentDisplayRotation: " + this.K, null);
    }

    public final boolean v() {
        return this.f88012q || getRecyclerViewHelper().f270250p;
    }

    public final boolean w() {
        return zh1.j.a(this.L);
    }

    public final boolean x() {
        return !w();
    }

    public final boolean y() {
        if (x()) {
            if (getVisibility() == 0) {
                return true;
            }
        } else if (getCollapseView().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void z(float f16, float f17) {
        if (v()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= this.f88020y + 800) {
            m2.j("MicroMsg.FloatBallViewV2", "notifyBallClickedIfNeed, you clicked too fast!", null);
            return;
        }
        this.f88020y = jCurrentTimeMillis;
        if (x()) {
            return;
        }
        m2.j("MicroMsg.FloatBallViewV2", "notifyBallClickedIfNeed, click collapseLayout", null);
        Iterator it = ((CopyOnWriteArraySet) this.f88010o).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).c();
        }
        m2.j("MicroMsg.FloatBallViewV2", "expandRecyclerView collapseState: " + this.L + ", expandReason: 1", null);
        if (x()) {
            return;
        }
        b.g(new t(this));
        if (this.A) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f88015t;
            if (contentFloatBallRecyclerView != null) {
                int iE = getRecyclerViewHelper().e() - 1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(iE));
                Collections.reverse(arrayList);
                ie0.a.d(contentFloatBallRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "expandRecyclerView", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                contentFloatBallRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(contentFloatBallRecyclerView, "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "expandRecyclerView", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
        } else {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = this.f88015t;
            if (contentFloatBallRecyclerView2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(contentFloatBallRecyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "expandRecyclerView", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                contentFloatBallRecyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(contentFloatBallRecyclerView2, "com/tencent/mm/plugin/ball/view/ContentFloatBallView", "expandRecyclerView", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        ((t0) t0.f344539d).B(new k(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f88010o = new CopyOnWriteArraySet();
        this.collapseView = oh5.h.a(new ki1.j(this));
        this.f88017v = -1;
        this.f88018w = -1;
        this.C = new PointF();
        this.D = new Point();
        this.I = true;
        this.M = -1;
        this.recyclerViewHelper = oh5.h.a(new s(this));
        this.idleHelper = oh5.h.a(ki1.p.f289845d);
        try {
            m2.j("MicroMsg.FloatBallViewV2", "ContentFloatBallView constructor", null);
            u(context);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallViewV2", e16, "init exception", new Object[0]);
        }
    }
}
