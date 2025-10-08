package iv3;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class q1 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public static final l Y = new l(null);
    public static final int Z;

    /* renamed from: a0 */
    public static final int f272950a0;

    /* renamed from: b0 */
    public static final double f272951b0;

    /* renamed from: c0 */
    public static final double f272952c0;

    /* renamed from: d0 */
    public static final double f272953d0;

    /* renamed from: e0 */
    public static final double f272954e0;

    /* renamed from: f0 */
    public static final double f272955f0;

    /* renamed from: g0 */
    public static final double f272956g0;
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f272957J;
    public final oh5.g K;
    public ValueAnimator L;
    public ValueAnimator M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final Map R;
    public final kotlinx.coroutines.flow.i2 S;
    public n T;
    public final Map U;
    public long V;
    public kotlinx.coroutines.q2 W;
    public boolean X;

    /* renamed from: o */
    public AdSocialAttitudeView f272958o;

    /* renamed from: p */
    public AdAttitudePlayView f272959p;

    /* renamed from: q */
    public final int f272960q;

    /* renamed from: r */
    public final mt3.a1 f272961r;

    /* renamed from: s */
    public final com.tencent.mm.plugin.sns.ui.listener.i f272962s;

    /* renamed from: t */
    public final kotlinx.coroutines.q0 f272963t;

    /* renamed from: u */
    public final Random f272964u;

    /* renamed from: v */
    public final oh5.g f272965v;

    /* renamed from: w */
    public final oh5.g f272966w;

    /* renamed from: x */
    public final oh5.g f272967x;

    /* renamed from: y */
    public final oh5.g f272968y;

    /* renamed from: z */
    public final oh5.g f272969z;

    static {
        int iA = bv3.d0.a(v2helper.EMethodSetSendToNetworkOn);
        Z = iA;
        SnsMethodCalculate.markStartTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        int iA2 = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, (float) 89.6d);
        SnsMethodCalculate.markEndTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        f272950a0 = iA2;
        f272951b0 = 0.267949d;
        f272952c0 = 0.965926d;
        double d16 = iA2;
        f272953d0 = (d16 / 2.0d) / 0.965926d;
        f272954e0 = d16 * 0.965926d;
        double d17 = d16 * 0.25882d;
        f272955f0 = (iA * 0.965926d) + d17;
        f272956g0 = d17;
    }

    public q1(String str, androidx.lifecycle.y yVar, View view, AdSocialAttitudeView adSocialAttitudeView, AdAttitudePlayView adAttitudePlayView, int i16, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar) {
        super(str, yVar, view);
        this.f272958o = adSocialAttitudeView;
        this.f272959p = adAttitudePlayView;
        this.f272960q = i16;
        this.f272961r = a1Var;
        this.f272962s = iVar;
        int i17 = kotlinx.coroutines.q0.J0;
        this.f272963t = new l0(kotlinx.coroutines.p0.f293213d, this);
        this.f272964u = new Random();
        this.f272965v = oh5.h.a(new p(this));
        this.f272966w = oh5.h.a(new s(this));
        this.f272967x = oh5.h.a(new q(this));
        this.f272968y = oh5.h.a(new r(this));
        this.f272969z = oh5.h.a(new o(this));
        this.A = oh5.h.a(new j0(this));
        this.B = oh5.h.a(new k0(this));
        this.C = oh5.h.a(new e1(view, this, yVar));
        this.D = oh5.h.a(new d1(this));
        this.E = oh5.h.a(new i1(this));
        this.F = oh5.h.a(new g1(this));
        this.G = oh5.h.a(new j1(this));
        this.H = oh5.h.a(new c1(this));
        this.I = oh5.h.a(new b1(this));
        this.f272957J = oh5.h.a(new h1(this));
        this.K = oh5.h.a(new f1(this));
        this.N = 1;
        this.O = -1;
        this.P = -1;
        this.R = new LinkedHashMap();
        this.S = kotlinx.coroutines.flow.h3.a(null);
        this.T = new n(0, null, 0, 0, 0);
        this.U = new LinkedHashMap();
        this.V = -1L;
    }

    public static final /* synthetic */ void A(q1 q1Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setCurrentAnimBarCount$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        q1Var.Q = i16;
        SnsMethodCalculate.markEndTimeMs("access$setCurrentAnimBarCount$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public static final void B(q1 q1Var, View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$setMeasuredBackground", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        q1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setMeasuredBackground", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        if (view != null) {
            view.setClipToOutline(true);
        }
        if (view != null) {
            view.setOutlineProvider(new y45.r1(bv3.d0.a(4)));
        }
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = i16;
        }
        ViewGroup.LayoutParams layoutParams2 = view != null ? view.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.height = i17;
        }
        if (view != null) {
            view.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setMeasuredBackground", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markEndTimeMs("access$setMeasuredBackground", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public static final void C(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("access$startBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        q1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("startBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "startBreezeAnim", null);
        ValueAnimator valueAnimator = q1Var.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        q1Var.L = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(1000L);
        }
        ValueAnimator valueAnimator2 = q1Var.L;
        if (valueAnimator2 != null) {
            valueAnimator2.setInterpolator(uu3.p4.f375976a.h());
        }
        ViewGroup viewGroupI = q1Var.I();
        int measuredHeight = viewGroupI != null ? viewGroupI.getMeasuredHeight() : 0;
        ViewGroup viewGroupI2 = q1Var.I();
        int measuredWidth = viewGroupI2 != null ? viewGroupI2.getMeasuredWidth() : 0;
        int iMax = Math.max(measuredHeight - bv3.d0.a(6), 0);
        float f16 = measuredWidth;
        float fMax = f16 > 0.0f ? Math.max(measuredWidth - bv3.d0.a(6), 0) / f16 : 1.0f;
        float f17 = measuredHeight > 0 ? iMax / measuredHeight : 1.0f;
        int iMax2 = Math.max(bv3.d0.a(6) + measuredHeight, 0);
        float fMax2 = f16 > 0.0f ? Math.max(measuredWidth + bv3.d0.a(6), 0) / f16 : 1.0f;
        float f18 = measuredHeight;
        float f19 = f18 > 0.0f ? iMax2 / f18 : 1.0f;
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "scaleLimit   " + fMax + "  " + f17, null);
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "scaleAlphaLimit   " + fMax2 + "  " + f19, null);
        ValueAnimator valueAnimator3 = q1Var.L;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new u0(fMax, f17, q1Var, fMax2, f19));
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        ValueAnimator valueAnimator4 = q1Var.L;
        if (valueAnimator4 != null) {
            valueAnimator4.addListener(new s0(c0Var));
        }
        ValueAnimator valueAnimator5 = q1Var.L;
        if (valueAnimator5 != null) {
            valueAnimator5.addListener(new t0(q1Var, c0Var));
        }
        ValueAnimator valueAnimator6 = q1Var.L;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
        SnsMethodCalculate.markEndTimeMs("startBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markEndTimeMs("access$startBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public static final void D(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("access$startCheckContinuousEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        q1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("startCheckContinuousEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        kotlinx.coroutines.q2 q2Var = q1Var.W;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        q1Var.V = System.currentTimeMillis() + 3000;
        kotlinx.coroutines.x0 x0VarH = q1Var.h();
        q1Var.W = x0VarH != null ? kotlinx.coroutines.l.d(x0VarH, q1Var.f272963t, null, new w0(q1Var, null), 2, null) : null;
        SnsMethodCalculate.markEndTimeMs("startCheckContinuousEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markEndTimeMs("access$startCheckContinuousEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public static final boolean T(SnsInfo snsInfo) {
        ADXml adXml;
        zx3.c cVar;
        SnsMethodCalculate.markStartTimeMs("isAdContinuousLikeComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markStartTimeMs("isAdContinuousLikeComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        boolean z16 = ((snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (cVar = adXml.adSocialInfo) == null) ? null : cVar.f447925l) != null;
        SnsMethodCalculate.markEndTimeMs("isAdContinuousLikeComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        SnsMethodCalculate.markEndTimeMs("isAdContinuousLikeComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return z16;
    }

    public static /* synthetic */ void X(q1 q1Var, SnsInfo snsInfo, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("setUIForNoAnim$default", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUIForNoAnim");
            SnsMethodCalculate.markEndTimeMs("setUIForNoAnim$default", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            throw unsupportedOperationException;
        }
        if ((i16 & 1) != 0) {
            snsInfo = null;
        }
        q1Var.W(snsInfo);
        SnsMethodCalculate.markEndTimeMs("setUIForNoAnim$default", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public static final /* synthetic */ Map x(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getBannerBitmaps$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        Map map = q1Var.R;
        SnsMethodCalculate.markEndTimeMs("access$getBannerBitmaps$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return map;
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.i2 y(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getContinuousLikeStateFlow$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        kotlinx.coroutines.flow.i2 i2Var = q1Var.S;
        SnsMethodCalculate.markEndTimeMs("access$getContinuousLikeStateFlow$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return i2Var;
    }

    public static final /* synthetic */ int z(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getCurrentAnimBarCount$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        int i16 = q1Var.Q;
        SnsMethodCalculate.markEndTimeMs("access$getCurrentAnimBarCount$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return i16;
    }

    public final FrameLayout E() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeAnimBackground", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f272969z).getValue();
        SnsMethodCalculate.markEndTimeMs("getAttitudeAnimBackground", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return frameLayout;
    }

    public final ViewGroup F() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeContent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f272965v).getValue();
        SnsMethodCalculate.markEndTimeMs("getAttitudeContent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final ViewGroup G() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeContinuousBg", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f272967x).getValue();
        SnsMethodCalculate.markEndTimeMs("getAttitudeContinuousBg", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final ViewGroup H() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeContinuousBgAlpha", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f272968y).getValue();
        SnsMethodCalculate.markEndTimeMs("getAttitudeContinuousBgAlpha", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final ViewGroup I() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeContinuousContent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f272966w).getValue();
        SnsMethodCalculate.markEndTimeMs("getAttitudeContinuousContent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final AdAttitudePlayView J() {
        SnsMethodCalculate.markStartTimeMs("getAttitudePlayView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        AdAttitudePlayView adAttitudePlayView = this.f272959p;
        SnsMethodCalculate.markEndTimeMs("getAttitudePlayView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return adAttitudePlayView;
    }

    public final AdSocialAttitudeView K() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        AdSocialAttitudeView adSocialAttitudeView = this.f272958o;
        SnsMethodCalculate.markEndTimeMs("getAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return adSocialAttitudeView;
    }

    public final zx3.n L(SnsInfo snsInfo) {
        ADXml adXml;
        zx3.c cVar;
        SnsMethodCalculate.markStartTimeMs("getContinuousLikeInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        zx3.n nVar = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (cVar = adXml.adSocialInfo) == null) ? null : cVar.f447925l;
        SnsMethodCalculate.markEndTimeMs("getContinuousLikeInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return nVar;
    }

    public final ViewGroup M() {
        SnsMethodCalculate.markStartTimeMs("getTagAfterLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.I).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagAfterLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final TextView N() {
        SnsMethodCalculate.markStartTimeMs("getTagAnimWordLiking", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        TextView textView = (TextView) ((oh5.n) this.H).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagAnimWordLiking", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return textView;
    }

    public final ViewGroup O() {
        SnsMethodCalculate.markStartTimeMs("getTagBeforeLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.D).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagBeforeLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final ViewGroup P() {
        SnsMethodCalculate.markStartTimeMs("getTagContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.C).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final ViewGroup Q() {
        SnsMethodCalculate.markStartTimeMs("getTagLikingContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.F).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagLikingContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return viewGroup;
    }

    public final AppCompatTextView R() {
        SnsMethodCalculate.markStartTimeMs("getTagWordBeforeLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        AppCompatTextView appCompatTextView = (AppCompatTextView) ((oh5.n) this.E).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagWordBeforeLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return appCompatTextView;
    }

    public final AppCompatTextView S() {
        SnsMethodCalculate.markStartTimeMs("getTagWordLiking", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        AppCompatTextView appCompatTextView = (AppCompatTextView) ((oh5.n) this.G).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagWordLiking", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        return appCompatTextView;
    }

    public final void U() {
        SnsMethodCalculate.markStartTimeMs("resetAttitudeContent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ViewGroup viewGroupF = F();
        if (viewGroupF != null) {
            int childCount = viewGroupF.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroupF.getChildAt(i16);
                if (kotlin.jvm.internal.o.b(childAt, E())) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent", "resetAttitudeContent", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent", "resetAttitudeContent", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent", "resetAttitudeContent", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent", "resetAttitudeContent", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetAttitudeContent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public final void V() {
        SnsMethodCalculate.markStartTimeMs("resetWordings", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markStartTimeMs("getTagWordAfterLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        AppCompatTextView appCompatTextView = (AppCompatTextView) ((oh5.n) this.f272957J).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagWordAfterLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        if (appCompatTextView != null) {
            appCompatTextView.setText("");
            appCompatTextView.setTextSize(1, 14.0f);
            androidx.core.widget.a0.b(appCompatTextView, 1, bv3.d0.a(14), 1, 0);
        }
        AppCompatTextView appCompatTextViewS = S();
        if (appCompatTextViewS != null) {
            appCompatTextViewS.setText("");
            appCompatTextViewS.setTextSize(1, 14.0f);
            androidx.core.widget.a0.b(appCompatTextViewS, 1, bv3.d0.a(14), 1, 0);
        }
        AppCompatTextView appCompatTextViewR = R();
        if (appCompatTextViewR != null) {
            appCompatTextViewR.setText("");
            appCompatTextViewR.setTextSize(1, 14.0f);
            androidx.core.widget.a0.b(appCompatTextViewR, 1, bv3.d0.a(14), 1, 0);
        }
        SnsMethodCalculate.markEndTimeMs("resetWordings", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    public final void W(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("setUIForNoAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        AdSocialAttitudeView adSocialAttitudeView = this.f272958o;
        boolean z16 = !(adSocialAttitudeView != null ? adSocialAttitudeView.m() : false);
        com.tencent.mm.sdk.platformtools.m2.j(j(), "continuousLikeStateFlow  checkLikeStatus = " + z16, null);
        if (snsInfo != null) {
            z16 = snsInfo.getLikeFlag() != 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j(j(), "refresh  checkLikeStatus = " + z16, null);
        if (z16) {
            ViewGroup viewGroupO = O();
            if (viewGroupO != null) {
                viewGroupO.setVisibility(4);
            }
            ViewGroup viewGroupQ = Q();
            if (viewGroupQ != null) {
                viewGroupQ.setVisibility(4);
            }
            ViewGroup viewGroupM = M();
            if (viewGroupM != null) {
                viewGroupM.setVisibility(0);
            }
        } else {
            ViewGroup viewGroupO2 = O();
            if (viewGroupO2 != null) {
                viewGroupO2.setVisibility(0);
            }
            ViewGroup viewGroupQ2 = Q();
            if (viewGroupQ2 != null) {
                viewGroupQ2.setVisibility(4);
            }
            ViewGroup viewGroupM2 = M();
            if (viewGroupM2 != null) {
                viewGroupM2.setVisibility(4);
            }
        }
        ViewGroup viewGroupI = I();
        if (viewGroupI != null) {
            viewGroupI.setVisibility(8);
        }
        ViewGroup viewGroupF = F();
        if (viewGroupF != null) {
            viewGroupF.setVisibility(0);
        }
        ViewGroup viewGroupF2 = F();
        if (viewGroupF2 != null) {
            viewGroupF2.setBackground(new ColorDrawable(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.b)));
        }
        AdSocialAttitudeView adSocialAttitudeView2 = this.f272958o;
        if (adSocialAttitudeView2 != null) {
            adSocialAttitudeView2.setVisibility(0);
        }
        FrameLayout frameLayoutE = E();
        ViewGroup.LayoutParams layoutParams = frameLayoutE != null ? frameLayoutE.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = 0;
        }
        FrameLayout frameLayoutE2 = E();
        ViewGroup.LayoutParams layoutParams2 = frameLayoutE2 != null ? frameLayoutE2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.height = 0;
        }
        FrameLayout frameLayoutE3 = E();
        if (frameLayoutE3 != null) {
            frameLayoutE3.requestLayout();
        }
        ViewGroup viewGroupG = G();
        ViewGroup.LayoutParams layoutParams3 = viewGroupG != null ? viewGroupG.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.width = 0;
        }
        ViewGroup viewGroupG2 = G();
        ViewGroup.LayoutParams layoutParams4 = viewGroupG2 != null ? viewGroupG2.getLayoutParams() : null;
        if (layoutParams4 != null) {
            layoutParams4.height = 0;
        }
        ViewGroup viewGroupG3 = G();
        if (viewGroupG3 != null) {
            viewGroupG3.requestLayout();
        }
        ViewGroup viewGroupH = H();
        ViewGroup.LayoutParams layoutParams5 = viewGroupH != null ? viewGroupH.getLayoutParams() : null;
        if (layoutParams5 != null) {
            layoutParams5.width = 0;
        }
        ViewGroup viewGroupH2 = H();
        ViewGroup.LayoutParams layoutParams6 = viewGroupH2 != null ? viewGroupH2.getLayoutParams() : null;
        if (layoutParams6 != null) {
            layoutParams6.height = 0;
        }
        ViewGroup viewGroupH3 = H();
        if (viewGroupH3 != null) {
            viewGroupH3.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setUIForNoAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:273:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x028e  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.q1.d(java.lang.Object, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0037  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "onEveryFillItem"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.storage.SnsInfo r8 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r8
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            super.q(r8)
            kotlinx.coroutines.flow.i2 r2 = r7.S
            kotlinx.coroutines.flow.g3 r2 = (kotlinx.coroutines.flow.g3) r2
            java.lang.Object r2 = r2.getValue()
            iv3.m r2 = (iv3.m) r2
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L26
            boolean r5 = r2.b()
            if (r5 != r3) goto L26
            r5 = r3
            goto L27
        L26:
            r5 = r4
        L27:
            if (r5 != 0) goto L37
            if (r2 == 0) goto L33
            boolean r2 = r2.a()
            if (r2 != r3) goto L33
            r2 = r3
            goto L34
        L33:
            r2 = r4
        L34:
            if (r2 != 0) goto L37
            goto L38
        L37:
            r3 = r4
        L38:
            java.lang.String r2 = r7.j()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "onEveryFillItem isNotInAnim "
            r5.<init>(r6)
            r5.append(r3)
            r6 = 32
            r5.append(r6)
            boolean r6 = r7.X
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r6)
            if (r3 == 0) goto L64
            boolean r2 = r7.X
            if (r2 == 0) goto L64
            r7.W(r8)
            r7.X = r4
        L64:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.q1.q(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003e  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.String r0 = "onResume"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.storage.SnsInfo r10 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "model"
            kotlin.jvm.internal.o.g(r10, r2)
            super.r(r10)
            kotlinx.coroutines.flow.i2 r10 = r9.S
            kotlinx.coroutines.flow.g3 r10 = (kotlinx.coroutines.flow.g3) r10
            java.lang.Object r10 = r10.getValue()
            iv3.m r10 = (iv3.m) r10
            r2 = 1
            r3 = 0
            if (r10 == 0) goto L2c
            boolean r4 = r10.b()
            if (r4 != r2) goto L2c
            r4 = r2
            goto L2d
        L2c:
            r4 = r3
        L2d:
            if (r4 != 0) goto L3e
            if (r10 == 0) goto L39
            boolean r4 = r10.a()
            if (r4 != r2) goto L39
            r4 = r2
            goto L3a
        L39:
            r4 = r3
        L3a:
            if (r4 != 0) goto L3e
            r4 = r2
            goto L3f
        L3e:
            r4 = r3
        L3f:
            java.lang.String r5 = r9.j()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "onResume isContinuousClickAnim "
            r6.<init>(r7)
            r7 = 0
            if (r10 == 0) goto L57
            boolean r8 = r10.a()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L58
        L57:
            r8 = r7
        L58:
            r6.append(r8)
            java.lang.String r8 = " isNotInAnim "
            r6.append(r8)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r7)
            if (r10 == 0) goto L74
            boolean r10 = r10.a()
            if (r10 != r2) goto L74
            r10 = r2
            goto L75
        L74:
            r10 = r3
        L75:
            if (r10 == 0) goto L80
            com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView r10 = r9.f272959p
            if (r10 != 0) goto L7c
            goto L84
        L7c:
            r10.setVisibility(r3)
            goto L84
        L80:
            if (r4 == 0) goto L84
            r9.X = r2
        L84:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.q1.r(java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        Boolean bool;
        Boolean bool2;
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        super.u((SnsInfo) obj);
        U();
        SnsMethodCalculate.markStartTimeMs("resetClipView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.U;
        Set<ViewGroup> setKeySet = linkedHashMap.keySet();
        if (setKeySet != null) {
            for (ViewGroup viewGroup : setKeySet) {
                oh5.l lVar = (oh5.l) linkedHashMap.get(viewGroup);
                if (viewGroup != null) {
                    viewGroup.setClipChildren((lVar == null || (bool2 = (Boolean) lVar.f319907d) == null) ? true : bool2.booleanValue());
                }
                if (viewGroup != null) {
                    viewGroup.setClipToPadding((lVar == null || (bool = (Boolean) lVar.f319908e) == null) ? true : bool.booleanValue());
                }
            }
        }
        linkedHashMap.clear();
        SnsMethodCalculate.markEndTimeMs("resetClipView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        ((kotlinx.coroutines.flow.g3) this.S).i(null);
        AdSocialAttitudeView adSocialAttitudeView = this.f272958o;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.setBackground(new ColorDrawable(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.b)));
        }
        AdSocialAttitudeView adSocialAttitudeView2 = this.f272958o;
        if (adSocialAttitudeView2 != null) {
            adSocialAttitudeView2.setVisibility(8);
        }
        ViewGroup viewGroupF = F();
        ViewGroup.LayoutParams layoutParams = viewGroupF != null ? viewGroupF.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 8388611;
        }
        ViewGroup viewGroupF2 = F();
        if (viewGroupF2 != null) {
            viewGroupF2.setBackground(null);
        }
        FrameLayout frameLayoutE = E();
        ViewGroup.LayoutParams layoutParams3 = frameLayoutE != null ? frameLayoutE.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.width = 0;
        }
        FrameLayout frameLayoutE2 = E();
        ViewGroup.LayoutParams layoutParams4 = frameLayoutE2 != null ? frameLayoutE2.getLayoutParams() : null;
        if (layoutParams4 != null) {
            layoutParams4.height = 0;
        }
        FrameLayout frameLayoutE3 = E();
        if (frameLayoutE3 != null) {
            frameLayoutE3.setScaleX(1.0f);
        }
        FrameLayout frameLayoutE4 = E();
        if (frameLayoutE4 != null) {
            frameLayoutE4.setScaleY(1.0f);
        }
        FrameLayout frameLayoutE5 = E();
        if (frameLayoutE5 != null) {
            frameLayoutE5.requestLayout();
        }
        ViewGroup viewGroupI = I();
        if (viewGroupI != null) {
            viewGroupI.setAlpha(0.0f);
        }
        ViewGroup viewGroupI2 = I();
        if (viewGroupI2 != null) {
            viewGroupI2.setVisibility(8);
        }
        ViewGroup viewGroupI3 = I();
        if (viewGroupI3 != null) {
            viewGroupI3.setOnTouchListener(null);
        }
        ViewGroup viewGroupI4 = I();
        if (viewGroupI4 != null) {
            viewGroupI4.setOnClickListener(null);
        }
        ViewGroup viewGroupP = P();
        if (viewGroupP != null) {
            viewGroupP.setVisibility(8);
        }
        AdAttitudePlayView adAttitudePlayView = this.f272959p;
        if (adAttitudePlayView != null) {
            adAttitudePlayView.setVisibility(8);
        }
        ViewGroup viewGroupO = O();
        if (viewGroupO != null) {
            viewGroupO.setVisibility(0);
        }
        ViewGroup viewGroupQ = Q();
        if (viewGroupQ != null) {
            viewGroupQ.setVisibility(4);
        }
        ViewGroup viewGroupM = M();
        if (viewGroupM != null) {
            viewGroupM.setVisibility(4);
        }
        AdSocialAttitudeView adSocialAttitudeView3 = this.f272958o;
        if (adSocialAttitudeView3 != null) {
            adSocialAttitudeView3.setClipChildren(true);
        }
        AdSocialAttitudeView adSocialAttitudeView4 = this.f272958o;
        if (adSocialAttitudeView4 != null) {
            adSocialAttitudeView4.setClipToPadding(true);
        }
        AdSocialAttitudeView adSocialAttitudeView5 = this.f272958o;
        if (adSocialAttitudeView5 != null) {
            adSocialAttitudeView5.setClipToOutline(true);
        }
        AdSocialAttitudeView adSocialAttitudeView6 = this.f272958o;
        if (adSocialAttitudeView6 != null) {
            adSocialAttitudeView6.setOutlineProvider(new y45.r1(bv3.d0.a(4)));
        }
        this.N = 1;
        this.Q = 0;
        V();
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
    }
}
