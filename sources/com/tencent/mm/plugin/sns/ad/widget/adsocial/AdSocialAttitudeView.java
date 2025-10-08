package com.tencent.mm.plugin.sns.ad.widget.adsocial;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv3.b0;
import bv3.d0;
import bv3.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.listener.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import is4.a;
import iv3.f6;
import iv3.g4;
import iv3.h4;
import iv3.i4;
import iv3.j4;
import iv3.k4;
import iv3.m4;
import iv3.n4;
import iv3.o4;
import iv3.p4;
import java.util.LinkedList;
import nr3.z2;
import nt0.w1;
import qy1.d;
import r75.a0;
import s65.u1;
import s65.v1;
import wq4.mv5;
import y45.r1;
import zx3.c;

/* loaded from: classes4.dex */
public class AdSocialAttitudeView extends FrameLayout implements f6, a0 {

    /* renamed from: w1 */
    public static final /* synthetic */ int f153652w1 = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f153653J;
    public int K;
    public int L;
    public int M;
    public long N;
    public boolean P;
    public boolean Q;
    public Drawable R;
    public String S;
    public int T;
    public int U;
    public String V;
    public boolean W;

    /* renamed from: d */
    public final String f153654d;

    /* renamed from: e */
    public int f153655e;

    /* renamed from: f */
    public WeImageView f153656f;

    /* renamed from: g */
    public MMPAGView f153657g;

    /* renamed from: h */
    public TextView f153658h;

    /* renamed from: i */
    public RelativeLayout f153659i;

    /* renamed from: l1 */
    public boolean f153660l1;

    /* renamed from: m */
    public LinearLayout f153661m;

    /* renamed from: n */
    public FrameLayout f153662n;

    /* renamed from: o */
    public LinearLayout f153663o;

    /* renamed from: p */
    public ImageView f153664p;

    /* renamed from: p0 */
    public boolean f153665p0;

    /* renamed from: p1 */
    public boolean f153666p1;

    /* renamed from: q */
    public TextView f153667q;

    /* renamed from: q1 */
    public boolean f153668q1;

    /* renamed from: r */
    public p4 f153669r;

    /* renamed from: r1 */
    public GestureDetector f153670r1;

    /* renamed from: s */
    public p4 f153671s;

    /* renamed from: s1 */
    public boolean f153672s1;

    /* renamed from: t */
    public i f153673t;

    /* renamed from: t1 */
    public final boolean f153674t1;

    /* renamed from: u */
    public SnsInfo f153675u;

    /* renamed from: u1 */
    public final u1 f153676u1;

    /* renamed from: v */
    public int f153677v;

    /* renamed from: v1 */
    public final v1 f153678v1;

    /* renamed from: w */
    public c f153679w;

    /* renamed from: x */
    public ViewGroup f153680x;

    /* renamed from: x0 */
    public boolean f153681x0;

    /* renamed from: y */
    public LinearLayout f153682y;

    /* renamed from: y0 */
    public String f153683y0;

    /* renamed from: z */
    public LinearLayout f153684z;

    public AdSocialAttitudeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ String a(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        String str = adSocialAttitudeView.f153654d;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return str;
    }

    public static boolean b(AdSocialAttitudeView adSocialAttitudeView, boolean z16) {
        View.OnClickListener onClickListener;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        String str = adSocialAttitudeView.f153654d;
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        boolean z17 = false;
        try {
        } catch (Throwable th6) {
            m2.n(str, th6, "error in cheerClick", new Object[0]);
        }
        if (System.currentTimeMillis() - adSocialAttitudeView.N <= 800) {
            m2.s(str, "you must click button slowly", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            return z17;
        }
        adSocialAttitudeView.N = System.currentTimeMillis();
        if (adSocialAttitudeView.m() && !adSocialAttitudeView.f153679w.f447924k) {
            p4 p4Var = adSocialAttitudeView.f153669r;
            if (p4Var != null) {
                p4Var.a();
            }
            p4 p4Var2 = adSocialAttitudeView.f153671s;
            if (p4Var2 != null) {
                p4Var2.a();
            }
            if (!adSocialAttitudeView.f153675u.isFireworkCheerAd()) {
                adSocialAttitudeView.x();
            }
        }
        if (adSocialAttitudeView.m()) {
            if (z16) {
                z2.f313937a.j(adSocialAttitudeView.f153675u);
                m2.j(str, "single tap to do like", null);
            } else {
                z2.f313937a.i(adSocialAttitudeView.f153675u);
                m2.j(str, "double tap to do like", null);
            }
        } else if (z16) {
            z2.f313937a.g(adSocialAttitudeView.f153675u);
            m2.j(str, "single tap to do unlike", null);
        }
        i iVar = adSocialAttitudeView.f153673t;
        if (iVar != null && (onClickListener = iVar.f159811s) != null) {
            onClickListener.onClick(adSocialAttitudeView.f153661m);
        }
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        z17 = true;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return z17;
    }

    public static /* synthetic */ ViewGroup c(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        ViewGroup viewGroup = adSocialAttitudeView.f153680x;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return viewGroup;
    }

    public static /* synthetic */ int d(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        int i16 = adSocialAttitudeView.f153655e;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return i16;
    }

    public static void e(AdSocialAttitudeView adSocialAttitudeView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        adSocialAttitudeView.getClass();
        SnsMethodCalculate.markStartTimeMs("resizeContentMarginParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        LinearLayout linearLayout = adSocialAttitudeView.f153661m;
        int i18 = adSocialAttitudeView.H;
        linearLayout.setPadding(i16, i18, i16, i18);
        LinearLayout linearLayout2 = adSocialAttitudeView.f153663o;
        int i19 = adSocialAttitudeView.H;
        linearLayout2.setPadding(i16, i19, i16, i19);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) adSocialAttitudeView.f153662n.getLayoutParams();
        layoutParams.rightMargin = i17;
        adSocialAttitudeView.f153662n.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) adSocialAttitudeView.f153664p.getLayoutParams();
        layoutParams2.rightMargin = i17;
        adSocialAttitudeView.f153664p.setLayoutParams(layoutParams2);
        SnsMethodCalculate.markEndTimeMs("resizeContentMarginParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public static void f(AdSocialAttitudeView adSocialAttitudeView, boolean z16, int i16) {
        SnsInfo snsInfo;
        SnsInfo snsInfo2;
        SnsInfo snsInfo3;
        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        adSocialAttitudeView.getClass();
        SnsMethodCalculate.markStartTimeMs("resizeCheerAndCommentContainerParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) adSocialAttitudeView.f153661m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) adSocialAttitudeView.f153663o.getLayoutParams();
        if (!z16 || i16 <= 0) {
            layoutParams.width = -2;
            layoutParams2.width = -2;
            if (adSocialAttitudeView.f153658h != null && (snsInfo = adSocialAttitudeView.f153675u) != null && snsInfo.isFireworkCheerAd()) {
                ViewGroup.LayoutParams layoutParams3 = adSocialAttitudeView.f153658h.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = -2;
                    layoutParams3.height = -2;
                }
                adSocialAttitudeView.f153658h.requestLayout();
            }
        } else {
            layoutParams.width = i16;
            layoutParams2.width = i16;
            if (adSocialAttitudeView.f153658h != null && (snsInfo3 = adSocialAttitudeView.f153675u) != null && snsInfo3.isFireworkCheerAd() && adSocialAttitudeView.f153658h.getPaint() != null && adSocialAttitudeView.f153658h.getText() != null) {
                ViewGroup.LayoutParams layoutParams4 = adSocialAttitudeView.f153658h.getLayoutParams();
                if (layoutParams4 != null) {
                    float fMeasureText = adSocialAttitudeView.f153658h.getPaint().measureText(adSocialAttitudeView.f153658h.getText().toString()) + d0.b(6);
                    float fB = i16 - d0.b(48);
                    m2.j(adSocialAttitudeView.f153654d, " resizeCheerAndCommentContainerParams textW " + fMeasureText + " containerW " + fB, null);
                    layoutParams4.width = (int) Math.min(fMeasureText, fB);
                    layoutParams4.height = (int) d0.b(32);
                }
                adSocialAttitudeView.f153658h.requestLayout();
            }
        }
        adSocialAttitudeView.f153661m.setLayoutParams(layoutParams);
        adSocialAttitudeView.f153663o.setLayoutParams(layoutParams2);
        if (adSocialAttitudeView.f153658h != null && (snsInfo2 = adSocialAttitudeView.f153675u) != null && snsInfo2.isFireworkCheerAd()) {
            float fB2 = d0.b(15);
            if (z16) {
                androidx.core.widget.a0.c(adSocialAttitudeView.f153658h, 0);
                int i17 = (int) fB2;
                adSocialAttitudeView.f153658h.setTextSize(0, i17);
                androidx.core.widget.a0.b(adSocialAttitudeView.f153658h, 1, i17, 1, 0);
            } else {
                androidx.core.widget.a0.c(adSocialAttitudeView.f153658h, 0);
                adSocialAttitudeView.f153658h.setTextSize(0, (int) fB2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resizeCheerAndCommentContainerParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public static void g(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        adSocialAttitudeView.getClass();
        SnsMethodCalculate.markStartTimeMs("removeViewFromParent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        ViewParent parent = adSocialAttitudeView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(adSocialAttitudeView);
        }
        SnsMethodCalculate.markEndTimeMs("removeViewFromParent", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public static void h(AdSocialAttitudeView adSocialAttitudeView, boolean z16) {
        RelativeLayout.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        adSocialAttitudeView.getClass();
        SnsMethodCalculate.markStartTimeMs("resizeParamsInSnsCommentUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (z16) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(3, R.id.kq);
        } else {
            if (adSocialAttitudeView.f153659i.getHeight() > 0) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) adSocialAttitudeView.f153682y.getLayoutParams();
                int i16 = adSocialAttitudeView.H;
                layoutParams2.topMargin = i16;
                layoutParams2.bottomMargin = i16;
                adSocialAttitudeView.f153682y.setLayoutParams(layoutParams2);
            }
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(3, R.id.n_6);
            layoutParams.addRule(21, -1);
        }
        adSocialAttitudeView.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("resizeParamsInSnsCommentUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public static /* synthetic */ LinearLayout i(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        LinearLayout linearLayout = adSocialAttitudeView.f153684z;
        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return linearLayout;
    }

    public static /* synthetic */ WeImageView j(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        WeImageView weImageView = adSocialAttitudeView.f153656f;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return weImageView;
    }

    public static /* synthetic */ MMPAGView k(AdSocialAttitudeView adSocialAttitudeView) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        MMPAGView mMPAGView = adSocialAttitudeView.f153657g;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return mMPAGView;
    }

    public MMPAGView getCheerPAGView() {
        SnsMethodCalculate.markStartTimeMs("getCheerPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        MMPAGView mMPAGView = this.f153657g;
        SnsMethodCalculate.markEndTimeMs("getCheerPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return mMPAGView;
    }

    public void l() {
        SnsMethodCalculate.markStartTimeMs("calcAdSocialAttitudeParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (this.f153679w == null) {
            SnsMethodCalculate.markEndTimeMs("calcAdSocialAttitudeParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            return;
        }
        if (this.f153680x == null || this.f153682y == null) {
            SnsMethodCalculate.markEndTimeMs("calcAdSocialAttitudeParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            return;
        }
        if (!this.P) {
            getViewTreeObserver().addOnPreDrawListener(new n4(this));
            this.P = true;
        }
        SnsMethodCalculate.markEndTimeMs("calcAdSocialAttitudeParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public boolean m() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("checkLikeStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsInfo snsInfo = this.f153675u;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkLikeStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            return false;
        }
        if (this.f153677v != 0) {
            z16 = snsInfo.getLikeFlag() == 0;
            SnsMethodCalculate.markEndTimeMs("checkLikeStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            return z16;
        }
        Object tag = getTag();
        if (!(tag instanceof BaseTimeLineItem.BaseViewHolder)) {
            SnsMethodCalculate.markEndTimeMs("checkLikeStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            return false;
        }
        z16 = ((BaseTimeLineItem.BaseViewHolder) tag).f159368h == 0;
        SnsMethodCalculate.markEndTimeMs("checkLikeStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        return z16;
    }

    public void n(SnsInfo snsInfo, int i16, ViewGroup viewGroup, LinearLayout linearLayout, LinearLayout linearLayout2) throws Resources.NotFoundException {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("fillAdSocialAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        String str = this.f153654d;
        m2.j(str, "fillAdSocialAttitudeView() called with: snsInfo = [" + snsInfo + "]", null);
        SnsMethodCalculate.markStartTimeMs("fillData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        this.f153675u = snsInfo;
        this.f153677v = i16;
        SnsMethodCalculate.markStartTimeMs("fixLikeFlagToLikeList", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsObject snsObjectE = s5.e(this.f153675u);
        String strS = w1.s();
        if (snsObjectE == null || TextUtils.isEmpty(strS)) {
            t(0);
            SnsMethodCalculate.markEndTimeMs("fixLikeFlagToLikeList", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        } else {
            LinkedList<mv5> linkedList = snsObjectE.LikeUserList;
            if (b0.b(linkedList)) {
                t(0);
                SnsMethodCalculate.markEndTimeMs("fixLikeFlagToLikeList", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            } else {
                int size = linkedList.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size) {
                        mv5 mv5Var = linkedList.get(i17);
                        if (mv5Var != null && x8.D0(strS, mv5Var.f405204d)) {
                            z16 = true;
                            t(1);
                            break;
                        }
                        i17++;
                    } else {
                        z16 = false;
                        break;
                    }
                }
                if (!z16) {
                    t(0);
                }
                SnsMethodCalculate.markEndTimeMs("fixLikeFlagToLikeList", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            }
        }
        this.f153679w = snsInfo.getAdXml().adSocialInfo;
        this.f153680x = viewGroup;
        this.f153682y = linearLayout;
        this.f153684z = linearLayout2;
        SnsMethodCalculate.markEndTimeMs("fillData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (this.f153668q1) {
            m2.j(str, "fillAdSocialAttitudeView UI refresh pending!", null);
            SnsMethodCalculate.markEndTimeMs("fillAdSocialAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        } else {
            p();
            SnsMethodCalculate.markEndTimeMs("fillAdSocialAttitudeView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0038 A[PHI: r6 r7
  0x0038: PHI (r6v10 java.lang.String) = (r6v3 java.lang.String), (r6v7 java.lang.String), (r6v12 java.lang.String) binds: [B:101:0x0068, B:93:0x005b, B:78:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x0038: PHI (r7v14 java.lang.String) = (r7v7 java.lang.String), (r7v11 java.lang.String), (r7v16 java.lang.String) binds: [B:101:0x0068, B:93:0x005b, B:78:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(boolean r9) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView.o(boolean):void");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        super.onConfigurationChanged(configuration);
        if (this.f153668q1 && !this.f153675u.isPatAd()) {
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        } else {
            l();
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        try {
            m2.j(this.f153654d, "onDetachedFromWindow() called", null);
            super.onDetachedFromWindow();
            if (!this.f153660l1 || (snsInfo = this.f153675u) == null || !snsInfo.isFireworkCheerAd()) {
                x();
            }
            this.f153683y0 = "";
            this.f153666p1 = false;
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        super.onFinishInflate();
        try {
            this.f153659i = (RelativeLayout) findViewById(R.id.cgi);
            this.f153661m = (LinearLayout) findViewById(R.id.btv);
            this.f153662n = (FrameLayout) findViewById(R.id.h68);
            this.f153656f = (WeImageView) findViewById(R.id.qc);
            MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.ko5);
            this.f153657g = mMPAGView;
            if (mMPAGView != null) {
                mMPAGView.o(this.f153674t1);
            }
            this.f153658h = (TextView) findViewById(R.id.btw);
            this.f153664p = (ImageView) findViewById(R.id.c78);
            this.f153663o = (LinearLayout) findViewById(R.id.c6o);
            this.f153667q = (TextView) findViewById(R.id.c86);
            r();
            this.f153670r1 = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener());
            this.f153661m.setClickable(true);
            y(false);
            this.f153670r1.setOnDoubleTapListener(new g4(this));
        } catch (Throwable th6) {
            m2.n(this.f153654d, th6, "error in cheer inflate", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void p() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("fillUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        q(m());
        SnsMethodCalculate.markEndTimeMs("fillUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void q(boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("fillUIWithStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markStartTimeMs("setRoundCorner", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        setClipToOutline(true);
        setOutlineProvider(new r1(d0.a(4)));
        SnsMethodCalculate.markEndTimeMs("setRoundCorner", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        o(z16);
        SnsMethodCalculate.markStartTimeMs("fillImgWithStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (z16) {
            if (oj.C()) {
                this.S = this.f153679w.cheerIconDark;
            } else {
                this.S = this.f153679w.cheerIcon;
            }
        } else if (oj.C()) {
            this.S = this.f153679w.likedIconDark;
        } else {
            this.S = this.f153679w.likedIcon;
        }
        String snsId = this.f153675u.getSnsId();
        if (!x8.K0(snsId) && !x8.D0(snsId, this.f153683y0)) {
            x();
            this.f153666p1 = false;
        }
        this.f153683y0 = snsId;
        Drawable drawableE = gk.e(getContext(), R.drawable.at7, getContext().getResources().getColor(R.color.a5));
        this.R = drawableE;
        drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), this.R.getIntrinsicHeight());
        WeImageView weImageView = this.f153656f;
        if (weImageView != null) {
            weImageView.setTag(R.id.n5q, this.S);
            this.f153656f.setTag(R.id.qaf, this.f153675u);
            m.g(this.S, new o4(this));
        }
        if (this.f153675u.isPatAd()) {
            this.f153664p.setImageDrawable(getContext().getDrawable(R.drawable.cxb));
        } else {
            this.f153664p.setImageDrawable(gk.e(getContext(), R.drawable.bi, getContext().getResources().getColor(R.color.a5)));
        }
        SnsMethodCalculate.markEndTimeMs("fillImgWithStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        l();
        SnsMethodCalculate.markEndTimeMs("fillUIWithStatus", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public final void r() {
        SnsMethodCalculate.markStartTimeMs("initCalcParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        this.C = a.b(getContext(), 12);
        this.D = a.b(getContext(), 4);
        this.E = a.b(getContext(), 6);
        this.F = a.b(getContext(), 40);
        this.G = a.b(getContext(), 32);
        this.H = a.b(getContext(), 8);
        this.I = 56;
        this.f153653J = a.b(getContext(), this.I);
        this.K = this.I / 2;
        this.L = a.b(getContext(), this.K);
        this.M = a.b(getContext(), 16);
        SnsMethodCalculate.markEndTimeMs("initCalcParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void s() {
        SnsMethodCalculate.markStartTimeMs("onPAGAnimationGone", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (this.f153661m != null) {
            m2.j(this.f153654d, "cheerContainer enable", null);
            this.f153661m.setEnabled(true);
        }
        SnsMethodCalculate.markEndTimeMs("onPAGAnimationGone", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void setCheerTextColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCheerTextColor", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        TextView textView = this.f153658h;
        if (textView != null) {
            textView.setTextColor(i16);
        }
        SnsMethodCalculate.markEndTimeMs("setCheerTextColor", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void setOnCancelAttractAnimationListener(p4 p4Var) {
        SnsMethodCalculate.markStartTimeMs("setOnCancelAttractAnimationListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        this.f153671s = p4Var;
        SnsMethodCalculate.markEndTimeMs("setOnCancelAttractAnimationListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void setOnCommentClickListener(i iVar) {
        SnsMethodCalculate.markStartTimeMs("setOnCommentClickListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        LinearLayout linearLayout = this.f153663o;
        if (linearLayout != null && iVar != null) {
            this.f153673t = iVar;
            linearLayout.setOnClickListener(iVar.f159810r);
        }
        SnsMethodCalculate.markEndTimeMs("setOnCommentClickListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void setOnShowAttitudeListener(p4 p4Var) {
        SnsMethodCalculate.markStartTimeMs("setOnShowAttitudeListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        this.f153669r = p4Var;
        SnsMethodCalculate.markEndTimeMs("setOnShowAttitudeListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void setPendingFillItem(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPendingFillItem", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        this.f153668q1 = z16;
        SnsMethodCalculate.markEndTimeMs("setPendingFillItem", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        SnsMethodCalculate.markStartTimeMs("setTag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        super.setTag(obj);
        LinearLayout linearLayout = this.f153663o;
        if (linearLayout != null) {
            linearLayout.setTag(obj);
        }
        LinearLayout linearLayout2 = this.f153661m;
        if (linearLayout2 != null) {
            linearLayout2.setTag(obj);
        }
        SnsMethodCalculate.markEndTimeMs("setTag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public final void t(int i16) {
        SnsMethodCalculate.markStartTimeMs("resetLikeFlag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (this.f153677v == 0) {
            Object tag = getTag();
            if (tag instanceof BaseTimeLineItem.BaseViewHolder) {
                ((BaseTimeLineItem.BaseViewHolder) tag).f159368h = i16;
            }
        }
        this.f153675u.setLikeFlag(i16);
        SnsMethodCalculate.markEndTimeMs("resetLikeFlag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean u(boolean r17) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView.u(boolean):boolean");
    }

    public final void v() {
        SnsMethodCalculate.markStartTimeMs("stopListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        try {
            MMPAGView mMPAGView = this.f153657g;
            if (mMPAGView != null && this.f153681x0) {
                this.f153681x0 = false;
                mMPAGView.j(this.f153676u1);
                m2.j(this.f153654d, "stopListenFlushListener", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stopListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public final void w() {
        SnsMethodCalculate.markStartTimeMs("stopListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        try {
            MMPAGView mMPAGView = this.f153657g;
            if (mMPAGView != null && this.f153665p0) {
                this.f153665p0 = false;
                mMPAGView.i(this.f153678v1);
                m2.j(this.f153654d, "stopListenPagView", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stopListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void x() {
        SnsMethodCalculate.markStartTimeMs("stopPlayIconAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        String str = this.f153654d;
        m2.j(str, "stopPlayIconAttractAnimation() called", null);
        try {
            WeImageView weImageView = this.f153656f;
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            if (this.f153657g != null) {
                w();
                v();
                this.f153657g.setVisibility(8);
                this.f153657g.post(new m4(this));
            }
        } catch (Throwable th6) {
            m2.n(str, th6, "stopPlayIconAttractAnimation error", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("stopPlayIconAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public void y(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("supportDoubleTap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        this.f153672s1 = z16;
        this.f153661m.setOnTouchListener(null);
        this.f153661m.setOnClickListener(null);
        if (this.f153672s1) {
            this.f153661m.setOnTouchListener(new h4(this));
        } else {
            this.f153661m.setOnClickListener(new i4(this));
        }
        SnsMethodCalculate.markEndTimeMs("supportDoubleTap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
    }

    public AdSocialAttitudeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153654d = "AdSocialAttitudeView " + hashCode();
        this.f153655e = 0;
        this.f153665p0 = false;
        this.f153681x0 = false;
        this.f153660l1 = false;
        this.f153666p1 = false;
        this.f153668q1 = false;
        this.f153672s1 = false;
        this.f153674t1 = d.g().c(new RepairerConfigRfxSnsSwitch()) == 1;
        this.f153676u1 = new j4(this);
        this.f153678v1 = new k4(this);
    }
}
