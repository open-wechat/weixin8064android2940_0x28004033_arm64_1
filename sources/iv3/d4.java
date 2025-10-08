package iv3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public abstract class d4 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public static final r1 V = new r1(null);
    public static final kotlinx.coroutines.q0 W;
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
    public boolean f272761J;
    public boolean K;
    public int L;
    public kotlinx.coroutines.q2 M;
    public s1 N;
    public final kotlinx.coroutines.flow.i2 O;
    public final oh5.g P;
    public ValueAnimator Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public ValueAnimator T;
    public kotlinx.coroutines.q2 U;

    /* renamed from: o */
    public final View f272762o;

    /* renamed from: p */
    public final View f272763p;

    /* renamed from: q */
    public AdSocialAttitudeView f272764q;

    /* renamed from: r */
    public AdAttitudeAttractView f272765r;

    /* renamed from: s */
    public final int f272766s;

    /* renamed from: t */
    public final int f272767t;

    /* renamed from: u */
    public final mt3.a1 f272768u;

    /* renamed from: v */
    public final com.tencent.mm.plugin.sns.ui.listener.i f272769v;

    /* renamed from: w */
    public final pp f272770w;

    /* renamed from: x */
    public final BaseTimeLineItem.BaseViewHolder f272771x;

    /* renamed from: y */
    public vs f272772y;

    /* renamed from: z */
    public final oh5.g f272773z;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        W = new f3(kotlinx.coroutines.p0.f293213d);
    }

    public d4(String str, androidx.lifecycle.y yVar, View view, View view2, View view3, AdSocialAttitudeView adSocialAttitudeView, AdAttitudePlayView adAttitudePlayView, AdAttitudeAttractView adAttitudeAttractView, int i16, int i17, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, pp ppVar, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        super(str, yVar, view);
        this.f272762o = view2;
        this.f272763p = view3;
        this.f272764q = adSocialAttitudeView;
        this.f272765r = adAttitudeAttractView;
        this.f272766s = i16;
        this.f272767t = i17;
        this.f272768u = a1Var;
        this.f272769v = iVar;
        this.f272770w = ppVar;
        this.f272771x = baseViewHolder;
        this.f272773z = oh5.h.a(new y3(view, this, yVar));
        this.A = oh5.h.a(new x3(this));
        this.B = oh5.h.a(new b4(this));
        this.C = oh5.h.a(new w3(this));
        this.D = oh5.h.a(new a4(this));
        this.E = oh5.h.a(new z3(this));
        this.F = oh5.h.a(new x2(this));
        this.G = oh5.h.a(new a3(this));
        this.H = oh5.h.a(new y2(this));
        this.I = oh5.h.a(new z2(this));
        this.L = -1;
        this.N = new s1(0, null, 0);
        this.O = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.P = oh5.h.a(new e3(view));
    }

    public static void a0(d4 d4Var, SnsInfo snsInfo, int i16, Object obj) throws Resources.NotFoundException {
        String str;
        zx3.g0 g0VarK;
        SnsMethodCalculate.markStartTimeMs("setUIForNoAnim$default", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUIForNoAnim");
            SnsMethodCalculate.markEndTimeMs("setUIForNoAnim$default", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            throw unsupportedOperationException;
        }
        String str2 = null;
        if ((i16 & 1) != 0) {
            snsInfo = null;
        }
        d4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setUIForNoAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        boolean z16 = d4Var.K;
        com.tencent.mm.sdk.platformtools.m2.j(d4Var.j(), "setUIForNoAnim  checkLikeStatus = " + z16 + " holdingAnimState " + d4Var.f272761J, null);
        if (snsInfo != null) {
            z16 = snsInfo.getLikeFlag() != 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j(d4Var.j(), "refresh  checkLikeStatus = " + z16, null);
        ViewGroup viewGroupU = d4Var.U();
        Context context = viewGroupU != null ? viewGroupU.getContext() : null;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("setUIForNoAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        } else {
            AppCompatButton appCompatButtonZ = d4Var.z();
            if (appCompatButtonZ != null) {
                appCompatButtonZ.setTextColor(d4Var.L);
            }
            AppCompatButton appCompatButtonZ2 = d4Var.z();
            if (appCompatButtonZ2 != null) {
                appCompatButtonZ2.setOutlineProvider(new y45.r1(bv3.d0.a(4)));
            }
            AppCompatButton appCompatButtonZ3 = d4Var.z();
            if (appCompatButtonZ3 != null) {
                appCompatButtonZ3.setClipToOutline(true);
            }
            int i17 = d4Var.f272767t;
            if (z16) {
                ViewGroup viewGroupU2 = d4Var.U();
                if (viewGroupU2 != null) {
                    viewGroupU2.setVisibility(4);
                }
                ViewGroup viewGroupT = d4Var.T();
                if (viewGroupT != null) {
                    viewGroupT.setVisibility(0);
                }
                com.tencent.mm.sdk.platformtools.m2.j(d4Var.j(), "setTopLikeBackground and album like area", null);
                RelativeLayout relativeLayoutH = d4Var.H();
                if (relativeLayoutH != null) {
                    relativeLayoutH.setVisibility(0);
                }
                FrameLayout frameLayoutC = d4Var.C();
                if (frameLayoutC != null) {
                    frameLayoutC.setVisibility(0);
                }
                AppCompatButton appCompatButtonZ4 = d4Var.z();
                if (appCompatButtonZ4 != null) {
                    appCompatButtonZ4.setOnClickListener(new d3(d4Var, context));
                }
                if (i17 == 0) {
                    LinearLayout linearLayoutD = d4Var.D();
                    if (linearLayoutD != null) {
                        linearLayoutD.setPadding(0, 0, 0, bv3.d0.a(8));
                    }
                    View viewE = d4Var.E();
                    ViewGroup.LayoutParams layoutParams = viewE != null ? viewE.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        layoutParams2.topMargin = bv3.d0.a(4);
                    }
                    if (layoutParams2 != null) {
                        layoutParams2.bottomMargin = bv3.d0.a(4);
                    }
                    View viewE2 = d4Var.E();
                    if (viewE2 != null) {
                        viewE2.requestLayout();
                    }
                }
                if (d4Var.f272761J) {
                    RelativeLayout relativeLayoutH2 = d4Var.H();
                    if (relativeLayoutH2 != null) {
                        relativeLayoutH2.setVisibility(4);
                    }
                    FrameLayout frameLayoutC2 = d4Var.C();
                    if (frameLayoutC2 != null) {
                        frameLayoutC2.setVisibility(4);
                    }
                    ImageView imageViewF = d4Var.F();
                    if (imageViewF != null) {
                        imageViewF.setAlpha(0.0f);
                    }
                    d4Var.e0();
                } else {
                    ImageView imageViewF2 = d4Var.F();
                    if (imageViewF2 != null) {
                        imageViewF2.setAlpha(1.0f);
                    }
                    d4Var.d0();
                }
                d4Var.Z();
            } else {
                ViewGroup viewGroupU3 = d4Var.U();
                if (viewGroupU3 != null) {
                    viewGroupU3.setVisibility(0);
                }
                ViewGroup viewGroupT2 = d4Var.T();
                if (viewGroupT2 != null) {
                    viewGroupT2.setVisibility(4);
                }
                RelativeLayout relativeLayoutH3 = d4Var.H();
                if (relativeLayoutH3 != null) {
                    relativeLayoutH3.setVisibility(8);
                }
                FrameLayout frameLayoutC3 = d4Var.C();
                if (frameLayoutC3 != null) {
                    frameLayoutC3.setVisibility(8);
                }
                ImageView imageViewF3 = d4Var.F();
                if (imageViewF3 != null) {
                    imageViewF3.setVisibility(8);
                }
                if (i17 == 0) {
                    LinearLayout linearLayoutD2 = d4Var.D();
                    if (linearLayoutD2 != null) {
                        linearLayoutD2.setPadding(0, 0, 0, bv3.d0.a(0));
                    }
                    View viewE3 = d4Var.E();
                    ViewGroup.LayoutParams layoutParams3 = viewE3 != null ? viewE3.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                    if (layoutParams4 != null) {
                        layoutParams4.topMargin = 0;
                    }
                    if (layoutParams4 != null) {
                        layoutParams4.bottomMargin = 0;
                    }
                    View viewE4 = d4Var.E();
                    if (viewE4 != null) {
                        viewE4.requestLayout();
                    }
                }
                d4Var.b0();
                d4Var.e0();
            }
            d4Var.Y();
            SnsMethodCalculate.markStartTimeMs("getAlbumLikedTopWording", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            View view = d4Var.f272762o;
            TextView textView = view != null ? (TextView) view.findViewById(R.id.fir) : null;
            SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopWording", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            if (textView != null) {
                zx3.p pVarA = d4Var.A();
                if (pVarA == null || (g0VarK = pVarA.k()) == null) {
                    str = null;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getTopLikeTitle", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
                    str = g0VarK.f447956b;
                    SnsMethodCalculate.markEndTimeMs("getTopLikeTitle", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
                }
                textView.setText(str);
            }
            SnsMethodCalculate.markStartTimeMs("getAlbumLikedTopWording", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            TextView textView2 = view != null ? (TextView) view.findViewById(R.id.fir) : null;
            SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopWording", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            if (textView2 != null) {
                textView2.setTextColor(d4Var.L);
            }
            AppCompatButton appCompatButtonZ5 = d4Var.z();
            if (appCompatButtonZ5 != null) {
                zx3.p pVarA2 = d4Var.A();
                if (pVarA2 != null) {
                    SnsMethodCalculate.markStartTimeMs("getBottomButtonTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
                    String str3 = pVarA2.f447997q;
                    SnsMethodCalculate.markEndTimeMs("getBottomButtonTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
                    str2 = str3;
                }
                appCompatButtonZ5.setText(str2);
            }
            AdSocialAttitudeView adSocialAttitudeView = d4Var.f272764q;
            if (adSocialAttitudeView != null) {
                adSocialAttitudeView.setVisibility(0);
            }
            SnsMethodCalculate.markEndTimeMs("setUIForNoAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        }
        SnsMethodCalculate.markEndTimeMs("setUIForNoAnim$default", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object x(iv3.d4 r29, com.tencent.mm.plugin.sns.ui.pp r30, android.content.Context r31, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r32, kotlin.coroutines.Continuation r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.d4.x(iv3.d4, com.tencent.mm.plugin.sns.ui.pp, android.content.Context, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0313  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object y(iv3.d4 r27, android.content.Context r28, zx3.p r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.d4.y(iv3.d4, android.content.Context, zx3.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final zx3.p A() {
        ADXml adXml;
        zx3.c cVar;
        SnsMethodCalculate.markStartTimeMs("getAdFireworkCheerInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsInfo snsInfo = (SnsInfo) i();
        zx3.p pVar = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (cVar = adXml.adSocialInfo) == null) ? null : cVar.f447926m;
        SnsMethodCalculate.markEndTimeMs("getAdFireworkCheerInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return pVar;
    }

    public final zx3.c B() {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("getAdSocialInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsInfo snsInfo = (SnsInfo) i();
        zx3.c cVar = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adSocialInfo;
        SnsMethodCalculate.markEndTimeMs("getAdSocialInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return cVar;
    }

    public final FrameLayout C() {
        SnsMethodCalculate.markStartTimeMs("getAlbumLikedBottomContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272763p;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.d1s) : null;
        SnsMethodCalculate.markEndTimeMs("getAlbumLikedBottomContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return frameLayout;
    }

    public final LinearLayout D() {
        SnsMethodCalculate.markStartTimeMs("getAlbumLikedContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272762o;
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(R.id.emm) : null;
        SnsMethodCalculate.markEndTimeMs("getAlbumLikedContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return linearLayout;
    }

    public final View E() {
        SnsMethodCalculate.markStartTimeMs("getAlbumLikedListLine", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272762o;
        View viewFindViewById = view != null ? view.findViewById(R.id.qj) : null;
        SnsMethodCalculate.markEndTimeMs("getAlbumLikedListLine", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return viewFindViewById;
    }

    public final ImageView F() {
        SnsMethodCalculate.markStartTimeMs("getAlbumLikedListTvAnimBg", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272762o;
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.exo) : null;
        SnsMethodCalculate.markEndTimeMs("getAlbumLikedListTvAnimBg", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return imageView;
    }

    public final MMPAGView G() {
        SnsMethodCalculate.markStartTimeMs("getAlbumLikedTopPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        if (H() == null) {
            SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            return null;
        }
        RelativeLayout relativeLayoutH = H();
        if ((relativeLayoutH != null ? g4.x1.a(relativeLayoutH, 0) : null) instanceof MMPAGView) {
            RelativeLayout relativeLayoutH2 = H();
            KeyEvent.Callback callbackA = relativeLayoutH2 != null ? g4.x1.a(relativeLayoutH2, 0) : null;
            MMPAGView mMPAGView = callbackA instanceof MMPAGView ? (MMPAGView) callbackA : null;
            SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            return mMPAGView;
        }
        View view = this.f272762o;
        Context context = view != null ? view.getContext() : null;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            return null;
        }
        MMPAGView mMPAGView2 = new MMPAGView(context);
        mMPAGView2.o(qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
        RelativeLayout relativeLayoutH3 = H();
        if (relativeLayoutH3 != null) {
            relativeLayoutH3.addView(mMPAGView2, 0);
        }
        mMPAGView2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        mMPAGView2.requestLayout();
        mMPAGView2.o(qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
        SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return mMPAGView2;
    }

    public final RelativeLayout H() {
        SnsMethodCalculate.markStartTimeMs("getAlbumLikedTopTitleContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272762o;
        RelativeLayout relativeLayout = view != null ? (RelativeLayout) view.findViewById(R.id.fcl) : null;
        SnsMethodCalculate.markEndTimeMs("getAlbumLikedTopTitleContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return relativeLayout;
    }

    public final AdSocialAttitudeView I() {
        SnsMethodCalculate.markStartTimeMs("getAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        AdSocialAttitudeView adSocialAttitudeView = this.f272764q;
        SnsMethodCalculate.markEndTimeMs("getAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return adSocialAttitudeView;
    }

    public final ValueAnimator J() {
        SnsMethodCalculate.markStartTimeMs("getBottomButtonAnimAnimator", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ValueAnimator valueAnimator = this.T;
        SnsMethodCalculate.markEndTimeMs("getBottomButtonAnimAnimator", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return valueAnimator;
    }

    public final ValueAnimator K() {
        SnsMethodCalculate.markStartTimeMs("getBottomStretchAnimAnimator", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ValueAnimator valueAnimator = this.S;
        SnsMethodCalculate.markEndTimeMs("getBottomStretchAnimAnimator", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return valueAnimator;
    }

    public final StateListDrawable L() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getBtnNormalDrawable", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        StateListDrawable stateListDrawable = new StateListDrawable();
        int color = com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.d);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new ColorDrawable(x3.b.c(color, com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.f5), 0.2f)));
        stateListDrawable.addState(new int[0], new ColorDrawable(color));
        SnsMethodCalculate.markEndTimeMs("getBtnNormalDrawable", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return stateListDrawable;
    }

    public final LinearLayout M() {
        SnsMethodCalculate.markStartTimeMs("getCheerContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.F).getValue();
        SnsMethodCalculate.markEndTimeMs("getCheerContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return linearLayout;
    }

    public final WeImageView N() {
        SnsMethodCalculate.markStartTimeMs("getCheerIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        WeImageView weImageView = (WeImageView) ((oh5.n) this.H).getValue();
        SnsMethodCalculate.markEndTimeMs("getCheerIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return weImageView;
    }

    public final WeImageView O() {
        SnsMethodCalculate.markStartTimeMs("getCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        WeImageView weImageView = (WeImageView) ((oh5.n) this.I).getValue();
        SnsMethodCalculate.markEndTimeMs("getCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return weImageView;
    }

    public final LinearLayout P() {
        SnsMethodCalculate.markStartTimeMs("getCommentContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.G).getValue();
        SnsMethodCalculate.markEndTimeMs("getCommentContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return linearLayout;
    }

    public final kotlinx.coroutines.o0 Q() {
        kotlinx.coroutines.o0 o0Var;
        SnsMethodCalculate.markStartTimeMs("getDispatcherInUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272762o;
        if ((view != null ? view.findViewById(R.id.exu) : null) == null) {
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            o0Var = kotlinx.coroutines.internal.b0.f293133a;
        } else {
            kotlinx.coroutines.o0 o0Var3 = kotlinx.coroutines.p1.f293214a;
            o0Var = ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h;
        }
        SnsMethodCalculate.markEndTimeMs("getDispatcherInUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return o0Var;
    }

    public final ValueAnimator R() {
        SnsMethodCalculate.markStartTimeMs("getGoldAnimAnimator", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ValueAnimator valueAnimator = this.R;
        SnsMethodCalculate.markEndTimeMs("getGoldAnimAnimator", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return valueAnimator;
    }

    public final BaseTimeLineItem.BaseViewHolder S() {
        SnsMethodCalculate.markStartTimeMs("getHolder", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("getHolder", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return this.f272771x;
    }

    public final ViewGroup T() {
        SnsMethodCalculate.markStartTimeMs("getTagAfterLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.C).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagAfterLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return viewGroup;
    }

    public final ViewGroup U() {
        SnsMethodCalculate.markStartTimeMs("getTagBeforeLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagBeforeLikeContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return viewGroup;
    }

    public final ViewGroup V() {
        SnsMethodCalculate.markStartTimeMs("getTagContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f272773z).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return viewGroup;
    }

    public final TextView W() {
        SnsMethodCalculate.markStartTimeMs("getTagWordAfterLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        TextView textView = (TextView) ((oh5.n) this.D).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagWordAfterLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return textView;
    }

    public final TextView X() {
        SnsMethodCalculate.markStartTimeMs("getTagWordBeforeLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        TextView textView = (TextView) ((oh5.n) this.B).getValue();
        SnsMethodCalculate.markEndTimeMs("getTagWordBeforeLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return textView;
    }

    public final void Y() {
        SnsMethodCalculate.markStartTimeMs("setCommentLayout", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        LinearLayout linearLayoutP = P();
        if (linearLayoutP != null) {
            linearLayoutP.setBackground(L());
        }
        LinearLayout linearLayoutM = M();
        if (linearLayoutM != null) {
            linearLayoutM.setBackground(L());
        }
        View view = this.f272762o;
        View viewFindViewById = view != null ? view.findViewById(R.id.emn) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(new ColorDrawable(this.L));
        }
        View viewFindViewById2 = view != null ? view.findViewById(R.id.emr) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackground(new ColorDrawable(this.L));
        }
        SnsMethodCalculate.markEndTimeMs("setCommentLayout", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    public final void Z() throws Resources.NotFoundException {
        String strA;
        zx3.g0 g0VarK;
        Context context;
        Resources resources;
        String strA2;
        zx3.g0 g0VarK2;
        String strA3;
        zx3.g0 g0VarK3;
        SnsMethodCalculate.markStartTimeMs("setLikedAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        com.tencent.mm.sdk.platformtools.m2.j(j(), "setLikedAttitudeView() called", null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = "";
        if (oj.C()) {
            zx3.p pVarA = A();
            if (pVarA == null || (g0VarK = pVarA.k()) == null || (strA = g0VarK.a()) == null) {
                strA = "";
            }
            h0Var.f292782d = strA;
            zx3.c cVarB = B();
            String str = cVarB != null ? cVarB.likedIconDark : null;
            if (str == null) {
                str = "";
            }
            h0Var2.f292782d = str;
        } else {
            zx3.p pVarA2 = A();
            if (pVarA2 == null || (g0VarK3 = pVarA2.k()) == null || (strA3 = g0VarK3.a()) == null) {
                strA3 = "";
            }
            h0Var.f292782d = strA3;
            zx3.c cVarB2 = B();
            String str2 = cVarB2 != null ? cVarB2.likedIcon : null;
            if (str2 == null) {
                str2 = "";
            }
            h0Var2.f292782d = str2;
        }
        CharSequence charSequence = (CharSequence) h0Var.f292782d;
        if (charSequence == null || wk5.n0.K(charSequence)) {
            zx3.p pVarA3 = A();
            if (pVarA3 == null || (g0VarK2 = pVarA3.k()) == null || (strA2 = g0VarK2.a()) == null) {
                strA2 = "";
            }
            h0Var.f292782d = strA2;
        }
        CharSequence charSequence2 = (CharSequence) h0Var2.f292782d;
        if (charSequence2 == null || wk5.n0.K(charSequence2)) {
            zx3.c cVarB3 = B();
            String str3 = cVarB3 != null ? cVarB3.likedIcon : null;
            h0Var2.f292782d = str3 != null ? str3 : "";
        }
        AdSocialAttitudeView adSocialAttitudeView = this.f272764q;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.x();
        }
        WeImageView weImageViewN = N();
        if (weImageViewN != null) {
            weImageViewN.setVisibility(0);
        }
        WeImageView weImageViewO = O();
        if (weImageViewO != null) {
            weImageViewO.setVisibility(8);
        }
        ImageView imageViewF = F();
        if (imageViewF != null) {
            imageViewF.setOutlineProvider(new b3());
        }
        ImageView imageViewF2 = F();
        if (imageViewF2 != null) {
            imageViewF2.setClipToOutline(true);
        }
        ImageView imageViewF3 = F();
        if (imageViewF3 != null) {
            imageViewF3.setVisibility(0);
        }
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            kotlinx.coroutines.l.d(x0VarH, W, null, new c3(h0Var, this, h0Var2, null), 2, null);
        }
        AdSocialAttitudeView adSocialAttitudeView2 = this.f272764q;
        if (adSocialAttitudeView2 != null && (context = adSocialAttitudeView2.getContext()) != null && (resources = context.getResources()) != null) {
            int color = resources.getColor(R.color.a5);
            AdSocialAttitudeView adSocialAttitudeView3 = this.f272764q;
            if (adSocialAttitudeView3 != null) {
                adSocialAttitudeView3.setCheerTextColor(color);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setLikedAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    public final void b0() {
        SnsMethodCalculate.markStartTimeMs("setUnlikedAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        com.tencent.mm.sdk.platformtools.m2.j(j(), "setUnlikedAttitudeView() called", null);
        WeImageView weImageViewN = N();
        if (weImageViewN != null) {
            weImageViewN.setVisibility(8);
        }
        f0();
        int i16 = this.L;
        AdSocialAttitudeView adSocialAttitudeView = this.f272764q;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.setCheerTextColor(i16);
        }
        SnsMethodCalculate.markEndTimeMs("setUnlikedAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    public final void c0() {
        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        com.tencent.mm.sdk.platformtools.m2.j(j(), "startAnim", null);
        kotlinx.coroutines.q2 q2Var = this.U;
        kotlinx.coroutines.x0 x0VarH = h();
        kotlinx.coroutines.q2 q2VarD = x0VarH != null ? kotlinx.coroutines.l.d(x0VarH, W, null, new m3(this, q2Var, null), 2, null) : null;
        this.U = q2VarD;
        if (q2VarD != null) {
            ((kotlinx.coroutines.b3) q2VarD).N(new n3(this));
        }
        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:311:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x053b  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r34, boolean r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.d4.d(java.lang.Object, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d0() {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.d4.d0():void");
    }

    public final void e0() {
        SnsMethodCalculate.markStartTimeMs("stopTopPag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        com.tencent.mm.sdk.platformtools.m2.j(j(), "stop top pag", null);
        MMPAGView mMPAGViewG = G();
        if (mMPAGViewG != null) {
            mMPAGViewG.n();
        }
        MMPAGView mMPAGViewG2 = G();
        if (mMPAGViewG2 != null) {
            mMPAGViewG2.setVisibility(4);
        }
        SnsMethodCalculate.markEndTimeMs("stopTopPag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0() {
        /*
            r7 = this;
            java.lang.String r0 = "tryShowLikeIcon"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            kotlinx.coroutines.flow.i2 r2 = r7.O
            kotlinx.coroutines.flow.g3 r2 = (kotlinx.coroutines.flow.g3) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r3 = 0
            if (r2 != 0) goto Lad
            iv3.e4 r2 = iv3.e4.f272785d
            java.lang.Object r4 = r7.i()
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r4
            if (r4 == 0) goto L28
            java.lang.String r4 = bv3.d0.c(r4)
            goto L2a
        L28:
            java.lang.String r4 = ""
        L2a:
            java.lang.Object r2 = r2.c(r4)
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.o.b(r2, r4)
            if (r2 != 0) goto L38
            goto Lad
        L38:
            com.tencent.mm.ui.widget.imageview.WeImageView r2 = r7.O()
            if (r2 != 0) goto L3f
            goto L44
        L3f:
            r5 = 8
            r2.setVisibility(r5)
        L44:
            zx3.p r2 = r7.A()
            r5 = 0
            if (r2 == 0) goto L64
            zx3.r r2 = r2.c()
            if (r2 == 0) goto L64
            java.lang.String r2 = r2.a()
            if (r2 == 0) goto L64
            int r2 = r2.length()
            r6 = 1
            if (r2 <= 0) goto L60
            r2 = r6
            goto L61
        L60:
            r2 = r5
        L61:
            if (r2 != r6) goto L64
            goto L65
        L64:
            r6 = r5
        L65:
            if (r6 == 0) goto L7c
            java.lang.String r2 = r7.j()
            java.lang.String r4 = "tryShowLikeIcon has pagThumbUrl"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            com.tencent.mm.ui.widget.imageview.WeImageView r2 = r7.O()
            if (r2 != 0) goto L78
            goto La9
        L78:
            r2.setVisibility(r5)
            goto La9
        L7c:
            java.lang.String r2 = r7.j()
            java.lang.String r6 = "tryShowLikeIcon no pagThumbUrl"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r3)
            com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView r2 = r7.f272764q
            if (r2 == 0) goto L92
            boolean r2 = r2.u(r5)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
        L92:
            boolean r2 = kotlin.jvm.internal.o.b(r3, r4)
            if (r2 == 0) goto La9
            com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView r2 = r7.f272764q
            if (r2 == 0) goto L9f
            r2.x()
        L9f:
            com.tencent.mm.ui.widget.imageview.WeImageView r2 = r7.O()
            if (r2 != 0) goto La6
            goto La9
        La6:
            r2.setVisibility(r5)
        La9:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        Lad:
            java.lang.String r2 = r7.j()
            java.lang.String r4 = "do not show like icon"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.d4.f0():void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void p(Object obj) {
        BaseTimeLineItem baseTimeLineItem;
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        kotlin.jvm.internal.o.g(model, "model");
        super.p(model);
        com.tencent.mm.sdk.platformtools.m2.j(j(), "onDetach", null);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f272771x;
        if (baseViewHolder != null && (baseTimeLineItem = baseViewHolder.f159379m0) != null) {
            SnsMethodCalculate.markStartTimeMs("setOnCommentInflateCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
            baseTimeLineItem.f159350q = null;
            SnsMethodCalculate.markEndTimeMs("setOnCommentInflateCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        }
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        BaseTimeLineItem baseTimeLineItem;
        LinearLayout linearLayoutD;
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        super.u((SnsInfo) obj);
        RelativeLayout relativeLayoutH = H();
        if (relativeLayoutH != null) {
            relativeLayoutH.setVisibility(8);
        }
        FrameLayout frameLayoutC = C();
        if (frameLayoutC != null) {
            frameLayoutC.setVisibility(8);
        }
        AdSocialAttitudeView adSocialAttitudeView = this.f272764q;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.setPendingFillItem(false);
        }
        RelativeLayout relativeLayoutH2 = H();
        if (relativeLayoutH2 != null) {
            relativeLayoutH2.setTranslationY(0.0f);
        }
        RelativeLayout relativeLayoutH3 = H();
        if (relativeLayoutH3 != null) {
            relativeLayoutH3.setAlpha(1.0f);
        }
        ImageView imageViewF = F();
        if (imageViewF != null) {
            imageViewF.setAlpha(1.0f);
        }
        AppCompatButton appCompatButtonZ = z();
        if (appCompatButtonZ != null) {
            appCompatButtonZ.setAlpha(1.0f);
        }
        SnsMethodCalculate.markStartTimeMs("getAdAlbumCommentListBottomBg", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272763p;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.cm5) : null;
        SnsMethodCalculate.markEndTimeMs("getAdAlbumCommentListBottomBg", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        if (frameLayout != null) {
            frameLayout.setTranslationY(0.0f);
        }
        ValueAnimator valueAnimator = this.Q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        LinearLayout linearLayoutM = M();
        if (linearLayoutM != null) {
            linearLayoutM.setBackground(L());
        }
        if (this.f272767t == 0 && (linearLayoutD = D()) != null) {
            linearLayoutD.setPadding(0, 0, 0, bv3.d0.a(0));
        }
        ImageView imageViewF2 = F();
        if (imageViewF2 != null) {
            imageViewF2.setVisibility(8);
        }
        ViewGroup viewGroupV = V();
        if (viewGroupV != null) {
            viewGroupV.setVisibility(8);
        }
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f272771x;
        if (baseViewHolder != null && (baseTimeLineItem = baseViewHolder.f159379m0) != null) {
            SnsMethodCalculate.markStartTimeMs("setOnCommentInflateCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
            baseTimeLineItem.f159350q = null;
            SnsMethodCalculate.markEndTimeMs("setOnCommentInflateCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        }
        View viewE = E();
        ViewGroup.LayoutParams layoutParams = viewE != null ? viewE.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = 0;
        }
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = 0;
        }
        View viewE2 = E();
        if (viewE2 != null) {
            viewE2.requestLayout();
        }
        WeImageView weImageViewO = O();
        if (weImageViewO != null) {
            weImageViewO.setImageResource(R.drawable.cqv);
        }
        ((kotlinx.coroutines.flow.g3) this.O).i(Boolean.FALSE);
        e0();
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
    }

    public final AppCompatButton z() {
        SnsMethodCalculate.markStartTimeMs("getAdAlbumCommentListBottomButton", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        View view = this.f272763p;
        AppCompatButton appCompatButton = view != null ? (AppCompatButton) view.findViewById(R.id.d0w) : null;
        SnsMethodCalculate.markEndTimeMs("getAdAlbumCommentListBottomButton", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        return appCompatButton;
    }
}
