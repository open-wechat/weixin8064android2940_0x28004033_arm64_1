package com.tencent.mm.plugin.luckymoney.story;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.d3;
import com.tencent.mm.plugin.luckymoney.model.r2;
import com.tencent.mm.plugin.luckymoney.model.t3;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.ui.HorizontalLayoutManager;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.d7;
import com.tencent.mm.plugin.luckymoney.ui.l3;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.MMPAGView;
import com.tencent.mm.view.MediaBannerIndicator;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.wallet_core.model.z1;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import rg0.j1;
import s65.v1;
import wq4.em3;
import wq4.fm3;
import wq4.ha5;
import wq4.la5;
import wq4.r16;

/* loaded from: classes10.dex */
public class EnvelopeAppBarLayout extends AppBarLayout implements androidx.lifecycle.x, r75.a0 {
    public static final /* synthetic */ int Y1 = 0;
    public MediaBannerIndicator A;
    public String A1;
    public TextView B;
    public String B1;
    public RoundCornerImageView C;
    public String C1;
    public TextView D;
    public int D1;
    public TextView E;
    public boolean E1;
    public TextView F;
    public boolean F1;
    public TextView G;
    public boolean G1;
    public TextView H;
    public boolean H1;
    public TextView I;
    public ValueAnimator I1;

    /* renamed from: J */
    public ViewGroup f137083J;
    public ObjectAnimator J1;
    public View K;
    public ValueAnimator K1;
    public ImageView L;
    public AnimatorSet L1;
    public ImageView M;
    public com.google.android.material.appbar.g M1;
    public ImageView N;
    public boolean N1;
    public boolean O1;
    public ViewGroup P;
    public int P1;
    public ViewGroup Q;
    public int Q1;
    public ViewGroup R;
    public boolean R1;
    public ProgressBar S;
    public boolean S1;
    public boolean T;
    public boolean T1;
    public LuckyMoneyNewDetailUI U;
    public boolean U1;
    public LuckyMoneyDetailUI V;
    public boolean V1;
    public ObjectAnimator W;
    public final View.OnClickListener W1;
    public final int X1;

    /* renamed from: l1 */
    public int f137084l1;

    /* renamed from: p0 */
    public ObjectAnimator f137085p0;

    /* renamed from: p1 */
    public int f137086p1;

    /* renamed from: q1 */
    public final int f137087q1;

    /* renamed from: r */
    public View f137088r;

    /* renamed from: r1 */
    public final int f137089r1;

    /* renamed from: s */
    public ImageView f137090s;

    /* renamed from: s1 */
    public final int f137091s1;

    /* renamed from: t */
    public MMPAGView f137092t;

    /* renamed from: t1 */
    public int f137093t1;

    /* renamed from: u */
    public v1 f137094u;

    /* renamed from: u1 */
    public EnvelopeStoryBehavior f137095u1;

    /* renamed from: v */
    public kotlinx.coroutines.x0 f137096v;

    /* renamed from: v1 */
    public final ArrayList f137097v1;

    /* renamed from: w */
    public EnvelopeStoryViewPager f137098w;

    /* renamed from: w1 */
    public EnvelopeStoryVideoManager f137099w1;

    /* renamed from: x */
    public TouchCoordinatorLayout f137100x;

    /* renamed from: x0 */
    public boolean f137101x0;

    /* renamed from: x1 */
    public la5 f137102x1;

    /* renamed from: y */
    public ViewGroup f137103y;

    /* renamed from: y0 */
    public int f137104y0;

    /* renamed from: y1 */
    public String f137105y1;

    /* renamed from: z */
    public ViewGroup f137106z;

    /* renamed from: z1 */
    public String f137107z1;

    /* renamed from: com.tencent.mm.plugin.luckymoney.story.EnvelopeAppBarLayout$25 */
    class AnonymousClass25 implements c75.s {
        public AnonymousClass25() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int i16) {
            return new g0(EnvelopeAppBarLayout.this);
        }
    }

    public EnvelopeAppBarLayout(Context context) {
        super(context, null);
        this.T = false;
        this.f137101x0 = false;
        this.f137087q1 = is4.a.b(a3.f181960a, 120);
        int iB = is4.a.b(a3.f181960a, 120);
        this.f137089r1 = iB;
        this.f137091s1 = is4.a.b(a3.f181960a, v2helper.EMethodSetPlayerPreCorrectCofOn) - iB;
        this.f137093t1 = 0;
        this.f137097v1 = new ArrayList();
        this.E1 = true;
        this.F1 = false;
        this.G1 = false;
        this.H1 = false;
        this.N1 = false;
        this.O1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = false;
        this.W1 = new k(this);
        this.X1 = a3.f181964e.getDimensionPixelSize(R.dimen.a4n);
        h();
    }

    public static void e(EnvelopeAppBarLayout envelopeAppBarLayout) {
        envelopeAppBarLayout.getClass();
        m2.j("MicroMsg.EnvelopeAppBarLayout", "story view normal", null);
        if (envelopeAppBarLayout.H1) {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "has normal", null);
            return;
        }
        envelopeAppBarLayout.H1 = true;
        if (envelopeAppBarLayout.f137102x1 == null) {
            return;
        }
        if (envelopeAppBarLayout.i()) {
            ((d7) envelopeAppBarLayout.U.component(d7.class)).B3(false);
        } else {
            LuckyMoneyDetailUI luckyMoneyDetailUI = envelopeAppBarLayout.V;
            if (luckyMoneyDetailUI != null) {
                ((l3) luckyMoneyDetailUI.component(l3.class)).B3(false);
            }
        }
        envelopeAppBarLayout.m();
        envelopeAppBarLayout.P.setClickable(false);
        if (envelopeAppBarLayout.f137102x1.f403896m != 0) {
            envelopeAppBarLayout.P.setVisibility(0);
        }
        envelopeAppBarLayout.Q.setVisibility(0);
        if (envelopeAppBarLayout.D1 == 2) {
            if (envelopeAppBarLayout.V1) {
                if (envelopeAppBarLayout.f137098w.g1(envelopeAppBarLayout.f137093t1)) {
                    envelopeAppBarLayout.f137098w.h1(2);
                } else {
                    envelopeAppBarLayout.f137098w.h1(1);
                }
            }
            envelopeAppBarLayout.G1 = false;
            EnvelopeStoryVideoManager envelopeStoryVideoManager = envelopeAppBarLayout.f137099w1;
            envelopeStoryVideoManager.f137116g = false;
            envelopeStoryVideoManager.d(envelopeAppBarLayout.f137093t1);
            if (envelopeAppBarLayout.i()) {
                envelopeAppBarLayout.U.f7(true);
                return;
            }
            LuckyMoneyDetailUI luckyMoneyDetailUI2 = envelopeAppBarLayout.V;
            if (luckyMoneyDetailUI2 != null) {
                luckyMoneyDetailUI2.a7(true);
            }
        }
    }

    private void setCoverFadeAnimation(int i16) {
        ImageView imageView = this.f137090s;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", imageView.getAlpha(), 0.0f);
        this.W = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(500L);
        long j16 = i16;
        objectAnimatorOfFloat.setStartDelay(j16);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addListener(new v(this, objectAnimatorOfFloat));
        MMPAGView mMPAGView = this.f137092t;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(mMPAGView, "alpha", mMPAGView.getAlpha(), 0.0f);
        this.f137085p0 = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(500L);
        objectAnimatorOfFloat2.setStartDelay(j16);
        objectAnimatorOfFloat2.start();
        objectAnimatorOfFloat2.addListener(new v(this, objectAnimatorOfFloat2));
    }

    public final void f() {
        int i16 = oj.h(getContext()).x;
        if (i16 > 0) {
            this.f137104y0 = i16;
        } else {
            Rect rect = new Rect();
            getWindowVisibleDisplayFrame(rect);
            this.f137104y0 = rect.right - rect.left;
        }
        int i17 = (int) (this.f137104y0 * 1.335f);
        this.f137084l1 = i17;
        this.f137090s.setMinimumHeight(i17);
        this.f137092t.setMinimumHeight(this.f137084l1);
        AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, this.f137084l1);
        layoutParams.f25929a = 3;
        this.f137088r.setLayoutParams(layoutParams);
        this.f137088r.setMinimumHeight(this.f137089r1);
        postDelayed(new b0(this), 50L);
    }

    public final void g() {
        ObjectAnimator objectAnimator = this.W;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.W.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f137085p0;
        if (objectAnimator2 == null || !objectAnimator2.isStarted()) {
            return;
        }
        this.f137085p0.cancel();
    }

    public final void h() {
        View.inflate(getContext(), R.layout.bua, this);
        setExpanded(false);
        post(new w(this));
        this.f137099w1 = new EnvelopeStoryVideoManager();
        this.f137088r = findViewById(R.id.nli);
        this.f137103y = (ViewGroup) findViewById(R.id.j03);
        this.f137106z = (ViewGroup) findViewById(R.id.j08);
        this.f137090s = (ImageView) findViewById(R.id.nni);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.nnl);
        this.f137092t = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.S = (ProgressBar) findViewById(R.id.nnj);
        this.f137098w = (EnvelopeStoryViewPager) findViewById(R.id.npf);
        this.A = (MediaBannerIndicator) findViewById(R.id.nlj);
        this.B = (TextView) findViewById(R.id.nlv);
        this.C = (RoundCornerImageView) findViewById(R.id.now);
        this.D = (TextView) findViewById(R.id.npz);
        this.E = (TextView) findViewById(R.id.nou);
        this.F = (TextView) findViewById(R.id.npy);
        this.P = (ViewGroup) findViewById(R.id.npm);
        this.Q = (ViewGroup) findViewById(R.id.npn);
        this.G = (TextView) findViewById(R.id.j06);
        this.H = (TextView) findViewById(R.id.j04);
        this.f137083J = (ViewGroup) findViewById(R.id.j05);
        this.I = (TextView) findViewById(R.id.npl);
        this.L = (ImageView) findViewById(R.id.j02);
        this.M = (ImageView) findViewById(R.id.nnd);
        this.N = (ImageView) findViewById(R.id.nne);
        RoundCornerImageView roundCornerImageView = this.C;
        roundCornerImageView.f198016o = 4;
        roundCornerImageView.f198017p = getResources().getColor(R.color.BW_100_Alpha_0_3);
        this.A.setSelectDrawable(getResources().getDrawable(R.drawable.amw));
        this.A.setUnSelectDrawable(getResources().getDrawable(R.drawable.amx));
        this.A.setIndicatorWidth(getResources().getDimensionPixelSize(R.dimen.dv));
        this.f137098w.setIndicator(this.A);
        this.f137098w.setEnvelopeStoryVideoManager(this.f137099w1);
        HorizontalLayoutManager horizontalLayoutManager = new HorizontalLayoutManager(getContext());
        horizontalLayoutManager.f137253v = 1;
        horizontalLayoutManager.setItemPrefetchEnabled(true);
        horizontalLayoutManager.f7557u = 3;
        horizontalLayoutManager.Q(0);
        this.f137098w.setHasFixedSize(true);
        this.f137098w.setItemViewCacheSize(4);
        this.f137098w.setLayoutManager(horizontalLayoutManager);
        com.tencent.mm.plugin.luckymoney.scaledLayout.b bVar = new com.tencent.mm.plugin.luckymoney.scaledLayout.b();
        bVar.f137061g = getContext();
        bVar.f137062h = true;
        this.f137098w.setSnapHelper(bVar);
        post(new s(this));
        this.f137098w.setEnvelopeStoryAdapter(new WxRecyclerAdapter<>(new c75.s() { // from class: com.tencent.mm.plugin.luckymoney.story.EnvelopeAppBarLayout.25
            public AnonymousClass25() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int i16) {
                return new g0(EnvelopeAppBarLayout.this);
            }
        }, this.f137097v1, false));
        this.f137098w.setOnInterceptTouchEvent(new t(this, bVar, horizontalLayoutManager));
        this.f137098w.setPageChangeListener(new u(this));
        x xVar = new x(this);
        this.M1 = xVar;
        a(xVar);
    }

    public boolean i() {
        return this.T && this.U != null;
    }

    public void j(boolean z16) {
        c75.s0 s0Var;
        if (this.f137093t1 < 0 || x8.K0(g1.f137178h) || (s0Var = (c75.s0) this.f137098w.o0(this.f137093t1)) == null) {
            return;
        }
        boolean zG1 = this.f137098w.g1(this.f137093t1);
        h0 h0Var = (h0) s0Var.f20435i;
        if (!zG1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19270, 1, this.f137105y1, 0, h0Var.f137186d.f408646e, "", 0, g1.f137178h, 0, i13.h.f266208a);
            return;
        }
        b1 b1Var = (b1) this.f137099w1.f137119m.get(Integer.valueOf(this.f137093t1));
        if (b1Var == null) {
            return;
        }
        b1Var.f137142k = b1Var.f137144m.getCurrPosSec();
        AtomicInteger atomicInteger = b1Var.f137143l;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19270, 2, this.f137105y1, atomicInteger, "", h0Var.f137186d.f408646e, Integer.valueOf(atomicInteger.get() == 1 ? (int) (b1Var.f137142k - b1Var.f137141j) : atomicInteger.get() > 1 ? (int) ((0 - b1Var.f137141j) + b1Var.f137142k + ((atomicInteger.get() - 1) * 0)) : 0), g1.f137178h, Integer.valueOf(b1Var.f137137f ? 1 : 0), i13.h.f266208a);
    }

    public void k(String str, String str2, int i16) {
        if (!x8.K0(this.f137107z1) || x8.K0(str)) {
            return;
        }
        this.f137107z1 = str;
        this.A1 = str2;
        this.S.setVisibility(0);
        ((r2) ((i13.f) bv4.n0.c(i13.f.class))).Sa(this.f137090s, this.f137107z1, this.A1, this.f137105y1, this.f137084l1, this.f137104y0, false, 0, new j(this), i16, 2, 0);
    }

    public void l(String str, String str2, int i16) {
        HashMap map = z4.f137047a;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_dynamic_detail_close_switch, false);
        m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyDynamicConfigDetail\uff1a%s ", Boolean.valueOf(zNa));
        if (zNa || !x8.K0(this.B1) || x8.K0(str)) {
            this.f137092t.setVisibility(8);
            return;
        }
        this.B1 = str;
        this.C1 = str2;
        if (this.f137094u == null) {
            o oVar = new o(this);
            this.f137094u = oVar;
            this.f137092t.a(oVar);
            this.f137092t.setRepeatCount(0);
            this.f137092t.setScaleMode(3);
            this.f137092t.b(new p(this));
        }
        this.f137090s.post(new q(this));
        if (this.f137096v == null) {
            this.f137096v = z1.f200684a.b();
        }
        em3 em3Var = new em3();
        em3Var.f398297e = i16;
        fm3 fm3Var = new fm3();
        em3Var.f398299g = fm3Var;
        fm3Var.f399185y = this.B1;
        fm3Var.C = this.C1;
        d3.f136561a.b(em3Var, 2, this.f137096v, new r(this, System.currentTimeMillis()));
    }

    public final void m() {
        ViewGroup viewGroup = this.f137103y;
        View.OnClickListener onClickListener = this.W1;
        viewGroup.setOnClickListener(onClickListener);
        if (this.G1 || this.D1 != 2) {
            this.f137103y.setBackgroundResource(R.drawable.c9g);
        } else {
            this.f137103y.setBackgroundResource(R.drawable.alv);
        }
        this.f137090s.setOnClickListener(onClickListener);
        this.f137092t.setOnClickListener(onClickListener);
    }

    public void n(la5 la5Var, String str, String str2, int i16, boolean z16) {
        Object[] objArr;
        int i17;
        boolean zK0 = x8.K0(this.f137107z1);
        int i18 = this.f137089r1;
        if (zK0) {
            o(0);
            this.f137084l1 = is4.a.b(a3.f181960a, 502);
            AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, this.f137084l1);
            layoutParams.f25929a = 3;
            this.f137088r.setMinimumHeight(i18);
            this.f137088r.setLayoutParams(layoutParams);
        } else if (la5Var == null) {
            o(1);
            f();
            this.G.setText(str2);
            f1.f137165d = str2;
        } else {
            this.f137102x1 = la5Var;
            this.f137105y1 = str;
            this.T1 = z16;
            this.B.setText(la5Var.f403893g);
            this.D.setText(this.f137102x1.f403894h);
            if (x8.K0(this.f137102x1.f403908y)) {
                this.E.setVisibility(8);
            } else {
                this.E.setText(this.f137102x1.f403908y);
                this.E.setVisibility(0);
                i13.h.a(24, this.f137107z1);
            }
            this.G.setText(this.f137102x1.f403890d);
            f1.f137165d = this.f137102x1.f403894h;
            ha5 ha5Var = la5Var.f403901r;
            if ((ha5Var != null ? ha5Var.f400681u : i16) == 2) {
                this.H.setVisibility(0);
                this.F.setVisibility(0);
            } else {
                this.H.setVisibility(8);
                this.F.setVisibility(8);
            }
            la5 la5Var2 = this.f137102x1;
            i13.h.f266214g = la5Var2.f403896m;
            if (x8.K0(la5Var2.f403907x)) {
                i13.h.f266215h = 0;
                i13.h.f266216i = "";
            } else {
                i13.h.f266215h = 1;
            }
            m2.j("MicroMsg.EnvelopeAppBarLayout", "[setStoryInfo] action_type\uff1a%s", Integer.valueOf(this.f137102x1.f403896m));
            la5 la5Var3 = this.f137102x1;
            int i19 = la5Var3.f403896m;
            if (i19 == 1) {
                this.P.setOnClickListener(new d0(this));
                this.I.setText(R.string.vt);
            } else if (i19 == 2) {
                if (!x8.K0(la5Var3.f403898o)) {
                    r1.k(this.P, 100);
                    g1.f137183m = 1;
                    this.P.setOnClickListener(new a(this));
                    this.I.setText(R.string.gke);
                }
            } else if (i19 == 3) {
                this.P.setOnClickListener(new b(this));
                this.I.setText(R.string.gkj);
            } else if (i19 == 4) {
                this.P.setOnClickListener(new c(this));
                this.I.setText(R.string.gkh);
            } else if (i19 == 5) {
                this.P.setOnClickListener(new d(this));
                this.I.setText(R.string.gkg);
            } else if (i19 == 6) {
                this.P.setOnClickListener(new e(this));
                this.I.setText(R.string.gkf);
            } else if (i19 != 7 || la5Var3.F == null) {
                this.P.setVisibility(8);
                g1.f137183m = 0;
            } else {
                m2.j("MicroMsg.EnvelopeAppBarLayout", "[setStoryInfo] clickInfo is ecs", null);
                ViewGroup viewGroup = this.P;
                if (viewGroup != null) {
                    viewGroup.setOnClickListener(new f(this));
                }
                TextView textView = this.I;
                if (textView != null) {
                    textView.setText(R.string.nym);
                }
            }
            if (!x8.K0(this.f137102x1.f403902s)) {
                this.I.setText(this.f137102x1.f403902s);
            }
            if (x8.K0(la5Var.f403891e)) {
                objArr = null;
                i17 = 2;
                this.C.setVisibility(8);
            } else {
                i13.f fVar = (i13.f) bv4.n0.c(i13.f.class);
                RoundCornerImageView roundCornerImageView = this.C;
                String str3 = la5Var.f403891e;
                String str4 = la5Var.f403892f;
                int i26 = this.X1;
                objArr = null;
                i17 = 2;
                ((r2) fVar).Ra(roundCornerImageView, str3, str4, str, i26, i26, null);
                this.C.setVisibility(0);
            }
            ArrayList arrayList = this.f137097v1;
            arrayList.clear();
            LinkedList linkedList = la5Var.f403895i;
            if (linkedList == null || linkedList.isEmpty()) {
                o(1);
                f();
            } else {
                g1.f137182l = 1;
                f1.f137166e = i17;
                for (int i27 = 0; i27 < linkedList.size(); i27++) {
                    r16 r16Var = (r16) linkedList.get(i27);
                    h0 h0Var = new h0(this);
                    h0Var.f137186d = r16Var;
                    h0Var.f137190h = i27;
                    int i28 = la5Var.G;
                    h0Var.f137189g = i28;
                    String strL = t3.l(i28, i27);
                    if (h0Var.f137189g > 0 && w6.k(strL)) {
                        m2.j("MicroMsg.EnvelopeAppBarLayout", "[static luckymoney resource] has local video,add path", objArr);
                        h0Var.f137191i = strL;
                    }
                    arrayList.add(h0Var);
                    if (r16Var.f408645d == i17) {
                        this.P1++;
                    } else {
                        this.Q1++;
                    }
                }
                this.A.setCount(arrayList.size());
                o(i17);
                int i29 = oj.h(getContext()).x;
                if (i29 > 0) {
                    this.f137104y0 = i29;
                } else {
                    Rect rect = new Rect();
                    getWindowVisibleDisplayFrame(rect);
                    this.f137104y0 = rect.right - rect.left;
                }
                float f16 = this.f137104y0;
                int i36 = (int) (1.667f * f16);
                this.f137084l1 = i36;
                int i37 = (int) (f16 * 1.335f);
                this.f137086p1 = i36 - i37;
                this.f137090s.setMinimumHeight(i37);
                this.f137092t.setMinimumHeight(i37);
                AppBarLayout.LayoutParams layoutParams2 = new AppBarLayout.LayoutParams(-1, this.f137084l1);
                layoutParams2.f25929a = 3;
                this.f137088r.setLayoutParams(layoutParams2);
                this.f137088r.setMinimumHeight(i18);
                postDelayed(new c0(this), 50L);
                int iIntValue = this.T1 ? ((Integer) j1.u().d().m(y2.USERINFO_LUCKY_MONEY_STORY_PREVIEW_GUIDE_TIME_INT_SYNC, 0)).intValue() : ((Integer) j1.u().d().m(y2.USERINFO_LUCKY_MONEY_STORY_GUIDE_TIME_INT_SYNC, 0)).intValue();
                m2.j("MicroMsg.EnvelopeAppBarLayout", "show first guide: %s", Integer.valueOf(iIntValue));
                int i38 = v55.c1.f378898a.i(v55.y.RepairerConfig_Pay_LuckyMoneyEnvelopeFirstGuide_Int, 0);
                if (i38 == 1 || (i38 != i17 && iIntValue < 3 && this.D1 == i17)) {
                    this.S1 = true;
                    ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.j07);
                    this.R = viewGroup2;
                    viewGroup2.setVisibility(0);
                    this.f137103y.setVisibility(4);
                    ValueAnimator valueAnimator = new ValueAnimator();
                    this.I1 = valueAnimator;
                    valueAnimator.setDuration(700L);
                    this.I1.setInterpolator(new AccelerateDecelerateInterpolator());
                    ValueAnimator valueAnimator2 = this.I1;
                    int i39 = this.f137087q1;
                    valueAnimator2.setIntValues(0, i39);
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    this.J1 = objectAnimator;
                    objectAnimator.setPropertyName("alpha");
                    float[] fArr = new float[i17];
                    // fill-array-data instruction
                    fArr[0] = 1.0f;
                    fArr[1] = 0.0f;
                    this.J1.setFloatValues(fArr);
                    this.J1.setTarget(this.R);
                    this.J1.setDuration(300L);
                    this.J1.setStartDelay(200L);
                    this.J1.addListener(new y(this));
                    ValueAnimator valueAnimator3 = new ValueAnimator();
                    this.K1 = valueAnimator3;
                    valueAnimator3.setInterpolator(m9.a.f303592e);
                    this.K1.setStartDelay(200L);
                    this.K1.setDuration(300L);
                    this.K1.setIntValues(i39, 0);
                    z zVar = new z(this);
                    this.I1.addUpdateListener(zVar);
                    this.K1.addUpdateListener(zVar);
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.L1 = animatorSet;
                    Animator[] animatorArr = new Animator[3];
                    animatorArr[0] = this.I1;
                    animatorArr[1] = this.J1;
                    animatorArr[i17] = this.K1;
                    animatorSet.playSequentially(animatorArr);
                    this.L1.addListener(new a0(this));
                    post(new i(this));
                    if (this.T1) {
                        com.tencent.mm.storage.r2 r2VarD = j1.u().d();
                        y2 y2Var = y2.USERINFO_LUCKY_MONEY_STORY_PREVIEW_GUIDE_TIME_INT_SYNC;
                        j1.u().d().x(y2Var, Integer.valueOf(((Integer) r2VarD.m(y2Var, 0)).intValue() + 1));
                    } else {
                        com.tencent.mm.storage.r2 r2VarD2 = j1.u().d();
                        y2 y2Var2 = y2.USERINFO_LUCKY_MONEY_STORY_GUIDE_TIME_INT_SYNC;
                        j1.u().d().x(y2Var2, Integer.valueOf(((Integer) r2VarD2.m(y2Var2, 0)).intValue() + 1));
                    }
                } else {
                    this.V1 = true;
                    q();
                }
            }
            this.f137098w.getAdapter().notifyDataSetChanged();
        }
        m2.j("MicroMsg.EnvelopeAppBarLayout", "set envelope story: %s", Integer.valueOf(this.D1));
    }

    public void o(int i16) {
        this.D1 = i16;
        if (i16 == 0) {
            this.E1 = true;
            this.F1 = true;
            this.f137103y.setVisibility(8);
            this.N.setVisibility(8);
            if (oj.C()) {
                this.M.setImageResource(R.drawable.d1q);
            } else {
                this.M.setImageResource(R.raw.icons_filled_detail_skin_hb_mask);
            }
            ImageView imageView = this.f137090s;
            Boolean bool = Boolean.FALSE;
            imageView.setTag(R.id.iz_, bool);
            this.f137092t.setTag(R.id.iz_, bool);
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            this.E1 = false;
            this.F1 = false;
            this.f137103y.setVisibility(0);
            this.L.setVisibility(0);
            this.f137103y.setPadding(is4.a.b(getContext(), 12), is4.a.b(getContext(), 4), is4.a.b(getContext(), 12), is4.a.b(getContext(), 4));
            this.N.setVisibility(0);
            this.N.setAlpha(0.0f);
            if (oj.C()) {
                this.M.setImageResource(R.drawable.d1q);
            } else {
                this.M.setImageResource(R.raw.icons_filled_detail_skin_hb_mask);
            }
            i13.h.a(4, this.f137107z1);
            ImageView imageView2 = this.f137090s;
            Boolean bool2 = Boolean.TRUE;
            imageView2.setTag(R.id.iz_, bool2);
            this.f137092t.setTag(R.id.iz_, bool2);
            this.f137092t.setVisibility(8);
            return;
        }
        this.E1 = true;
        this.F1 = false;
        this.f137103y.setVisibility(8);
        this.L.setVisibility(8);
        this.f137103y.setPadding(is4.a.b(getContext(), 12), is4.a.b(getContext(), 8), is4.a.b(getContext(), 12), is4.a.b(getContext(), 4));
        this.f137090s.setVisibility(0);
        this.f137092t.setVisibility(0);
        this.N.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = is4.a.b(a3.f181960a, 15);
        this.f137083J.setLayoutParams(layoutParams);
        if (oj.C()) {
            this.M.setImageResource(R.drawable.d1q);
        } else {
            this.M.setImageResource(R.raw.icons_filled_detail_skin_hb_mask);
        }
        ImageView imageView3 = this.f137090s;
        Boolean bool3 = Boolean.TRUE;
        imageView3.setTag(R.id.iz_, bool3);
        this.f137092t.setTag(R.id.iz_, bool3);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public void onUIDestroy() {
        j(true);
        this.f137099w1.f();
        EnvelopeStoryViewPager envelopeStoryViewPager = this.f137098w;
        envelopeStoryViewPager.needLoopPlay = false;
        envelopeStoryViewPager.f137127h2.removeMessages(1);
        EnvelopeStoryVideoManager envelopeStoryVideoManager = envelopeStoryViewPager.storyVideoManager;
        if (envelopeStoryVideoManager != null) {
            envelopeStoryVideoManager.f137120n = null;
        }
        int i16 = this.D1;
        if (i16 == 1 || i16 == 2) {
            g1.a(3);
        }
        i13.i.a(11);
        g();
        MMPAGView mMPAGView = this.f137092t;
        if (mMPAGView != null) {
            mMPAGView.n();
            this.f137092t.i(this.f137094u);
            this.f137094u = null;
            z1.f200684a.a(this.f137096v);
            this.f137096v = null;
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public void onUIPause() {
    }

    public final void p(c75.s0 s0Var, int i16, boolean z16) {
        String str;
        boolean z17;
        h0 h0Var = (h0) s0Var.f20435i;
        h0Var.a();
        if (EnvelopeStoryVideoManager.c(h0Var.f137189g, h0Var.f137191i)) {
            str = h0Var.f137191i;
            z17 = true;
        } else {
            str = h0Var.f137186d.f408646e;
            z17 = false;
        }
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137099w1;
        Context context = getContext();
        FrameLayout frameLayout = (FrameLayout) s0Var.n(R.id.j0c);
        ImageView imageView = (ImageView) s0Var.n(R.id.j09);
        ProgressBar progressBar = (ProgressBar) s0Var.n(R.id.j0a);
        envelopeStoryVideoManager.h(context, frameLayout, imageView, progressBar, str, h0Var.f137186d.f408647f, h0Var.f137187e, h0Var.f137188f, i16, true, z17, z16);
    }

    public final void q() {
        if (this.U1 && this.V1) {
            post(new g(this));
        } else {
            m2.e("MicroMsg.EnvelopeAppBarLayout", "not run this time", null);
        }
    }

    public void setActivityLifeCycle(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        m2.j("MicroMsg.EnvelopeAppBarLayout", "[isNewKtLogic] old style", null);
        luckyMoneyDetailUI.getLifecycle().a(this.f137099w1);
        luckyMoneyDetailUI.getLifecycle().a(this);
        this.V = luckyMoneyDetailUI;
        this.U = null;
        this.T = false;
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137099w1;
        envelopeStoryVideoManager.f137113d = luckyMoneyDetailUI;
        x3.h(new l0(envelopeStoryVideoManager));
    }

    public void setNewActivityLifeCycle(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        m2.j("MicroMsg.EnvelopeAppBarLayout", "[isNewKtLogic] new style", null);
        luckyMoneyNewDetailUI.getLifecycle().a(this.f137099w1);
        luckyMoneyNewDetailUI.getLifecycle().a(this);
        this.V = null;
        this.U = luckyMoneyNewDetailUI;
        this.T = true;
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137099w1;
        envelopeStoryVideoManager.f137113d = luckyMoneyNewDetailUI;
        x3.h(new l0(envelopeStoryVideoManager));
    }

    public EnvelopeAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T = false;
        this.f137101x0 = false;
        this.f137087q1 = is4.a.b(a3.f181960a, 120);
        int iB = is4.a.b(a3.f181960a, 120);
        this.f137089r1 = iB;
        this.f137091s1 = is4.a.b(a3.f181960a, v2helper.EMethodSetPlayerPreCorrectCofOn) - iB;
        this.f137093t1 = 0;
        this.f137097v1 = new ArrayList();
        this.E1 = true;
        this.F1 = false;
        this.G1 = false;
        this.H1 = false;
        this.N1 = false;
        this.O1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = false;
        this.W1 = new k(this);
        this.X1 = a3.f181964e.getDimensionPixelSize(R.dimen.a4n);
        h();
    }
}
