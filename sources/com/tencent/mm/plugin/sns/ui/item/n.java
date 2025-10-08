package com.tencent.mm.plugin.sns.ui.item;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.oa;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.qa;
import com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import qu3.p1;
import qu3.z1;
import wq4.q84;

/* loaded from: classes4.dex */
public class n extends BaseTimeLineItem implements n04.d, mt3.i0, x4 {
    public com.tencent.mm.plugin.sns.ad.widget.living.v B;
    public cr3.k C;
    public com.tencent.mm.plugin.sns.ui.widget.l D;
    public int E;
    public CommonShakeLogic H;

    /* renamed from: t, reason: collision with root package name */
    public m f159474t;

    /* renamed from: u, reason: collision with root package name */
    public oa f159475u;

    /* renamed from: v, reason: collision with root package name */
    public qa f159476v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.ad.widget.living.j0 f159477w;

    /* renamed from: x, reason: collision with root package name */
    public p1 f159478x;

    /* renamed from: z, reason: collision with root package name */
    public SnsInfo f159480z;

    /* renamed from: y, reason: collision with root package name */
    public boolean f159479y = false;
    public String A = "";
    public final boolean F = nr3.a0.a();
    public final au3.l G = new k(this);
    public final boolean I = CommonShakeLogic.e();

    public static /* synthetic */ m G(n nVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m mVar = nVar.f159474t;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        return mVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        return true;
    }

    public final void H(SnsInfo snsInfo, pp ppVar) {
        mt3.a1 a1VarT7;
        l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        if (ppVar == null || (l1Var = ppVar.f160244b) == null || (a1VarT7 = l1Var.f159688c) == null) {
            Activity activity = this.f159342f;
            a1VarT7 = activity instanceof SnsTimeLineUI ? ((SnsTimeLineUI) activity).t7() : null;
        }
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        if (a1VarT7 != null) {
            String strV = pw3.x0.V(snsInfo);
            if (!TextUtils.isEmpty(strV) && !"0".equals(strV)) {
                a1VarT7.a(strV, this);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final void I(uq3.q0 q0Var, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        if (FinderLivingAnimWrapper.e(q0Var, z16)) {
            m mVar = this.f159474t;
            if (mVar.f159467i1 == null) {
                mVar.f159467i1 = (FinderLivingAnimWrapper) mVar.f159466h1.inflate();
            }
            if (this.f159474t.f159467i1 != null) {
                int iB = is4.a.b(this.f159342f, 60);
                ViewGroup viewGroup = this.f159474t.I0;
                viewGroup.getViewTreeObserver().addOnPreDrawListener(new uz3.h(this, viewGroup, q0Var, str, iB));
            }
        } else {
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.f159474t.f159467i1;
            if (finderLivingAnimWrapper != null) {
                finderLivingAnimWrapper.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public boolean J() {
        l1 l1Var;
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        int i16 = this.f159474t.timeLineObject.ContentObj.f408747e;
        if (i16 != 5 && i16 != 15) {
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return false;
        }
        boolean zA = com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f159480z);
        m2.j("MiroMsg.CardAdTimeLineItem", "%s cardAd doPause", this);
        if (zA) {
            com.tencent.mm.plugin.sns.ad.widget.living.v vVar = this.B;
            if (vVar != null) {
                vVar.g();
            }
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return false;
        }
        SnsInfo snsInfo = this.f159480z;
        SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        pp ppVar = this.f159344h;
        if (ppVar != null && (l1Var = ppVar.f160244b) != null && (a1Var = l1Var.f159688c) != null && snsInfo != null) {
            a1Var.s(snsInfo.field_snsId);
        }
        SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        this.f159479y = false;
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        return true;
    }

    public final void K(m mVar, SnsInfo snsInfo, q84 q84Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        if (mVar == null) {
            SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return;
        }
        ViewStub viewStub = mVar.f159468j1;
        if (viewStub != null && mVar.f159469k1 == null) {
            mVar.f159469k1 = (AdLivingStreamContainer) bv3.y0.g(viewStub);
        }
        if (mVar.f159469k1 == null) {
            SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return;
        }
        mVar.M0.setTag(mVar);
        mVar.N0.setTag(mVar);
        mVar.f159365f0.f158537h.setTag(mVar);
        View view = mVar.f159365f0.f158533d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem", "fillAdLivingStreamViewInfo", "(Lcom/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$CardAdViewHolder;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/protocal/protobuf/MediaObj;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem", "fillAdLivingStreamViewInfo", "(Lcom/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$CardAdViewHolder;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/protocal/protobuf/MediaObj;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mVar.f159365f0.f158538i.setVisibility(8);
        mVar.f159365f0.f158539j.setVisibility(8);
        mVar.f159460b1.setVisibility(8);
        mVar.K0.setVisibility(8);
        bv3.y0.n(mVar.f159365f0.f158533d, i16, i17);
        bv3.y0.n(mVar.f159469k1, i16, i17);
        if (this.B == null) {
            this.B = new com.tencent.mm.plugin.sns.ad.widget.living.v(mVar.f159469k1);
        }
        this.B.d(snsInfo, 0, q84Var, Integer.valueOf(i16), Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final void L(SnsInfo snsInfo) {
        LivingDescBarLayout livingDescBarLayout;
        ViewStub viewStub;
        ViewStub viewStub2;
        SnsMethodCalculate.markStartTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        try {
            if (Q(snsInfo)) {
                TimeLineObject timeLine = snsInfo.getTimeLine();
                m mVar = this.f159474t;
                if (mVar.f159464f1 == null && (viewStub2 = (ViewStub) mVar.H0.findViewById(R.id.f39395ke)) != null) {
                    this.f159474t.f159464f1 = (ViewGroup) bv3.y0.g(viewStub2);
                    m2.j("MiroMsg.CardAdTimeLineItem", "inflate the living status", null);
                }
                m mVar2 = this.f159474t;
                if (mVar2.f159463e1 == null && (viewStub = (ViewStub) mVar2.H0.findViewById(R.id.f39392kb)) != null) {
                    this.f159474t.f159463e1 = (LivingDescBarLayout) bv3.y0.g(viewStub);
                    m2.j("MiroMsg.CardAdTimeLineItem", "inflate the living des bar", null);
                }
                m mVar3 = this.f159474t;
                ViewGroup viewGroup = mVar3.f159464f1;
                if (viewGroup != null && (livingDescBarLayout = mVar3.f159463e1) != null) {
                    if (this.f159477w == null) {
                        this.f159477w = new com.tencent.mm.plugin.sns.ad.widget.living.j0(viewGroup, livingDescBarLayout, this.f159475u);
                    }
                    if (timeLine != null && this.f159477w != null) {
                        uq3.q0 q0Var = snsInfo.getAdXml().adLiveInfo;
                        int iC = com.tencent.mm.plugin.sns.ad.widget.living.i0.c(timeLine.Id, q0Var.f375003a);
                        this.f159477w.g(timeLine.Id, q0Var);
                        this.f159477w.h(iC);
                        com.tencent.mm.plugin.sns.ad.widget.living.i0.a(timeLine.Id, this.f159477w);
                        if (!com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f159480z)) {
                            iu3.g.e().c(0, snsInfo);
                        }
                        I(q0Var, timeLine.Id, com.tencent.mm.plugin.sns.ad.widget.living.j0.f(iC));
                    }
                    if (pw3.l0.S(this.f159342f)) {
                        this.f159474t.f159463e1.setVisibility(8);
                    }
                }
                m2.e("MiroMsg.CardAdTimeLineItem", "the livingStatusLayout or livingDescBar is null!!", null);
                SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                return;
            }
            ViewGroup viewGroup2 = this.f159474t.f159464f1;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            LivingDescBarLayout livingDescBarLayout2 = this.f159474t.f159463e1;
            if (livingDescBarLayout2 != null) {
                livingDescBarLayout2.setVisibility(8);
            }
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.f159474t.f159467i1;
            if (finderLivingAnimWrapper != null) {
                finderLivingAnimWrapper.setVisibility(8);
            }
        } catch (Throwable th6) {
            m2.e("MiroMsg.CardAdTimeLineItem", "fillLivingViewInfo, exp=" + Log.getStackTraceString(th6), null);
        }
        SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final void M(SnsInfo snsInfo) {
        boolean z16;
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("fillPromotionalBar", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        try {
            SnsMethodCalculate.markStartTimeMs("shouldShowPromotionalBar", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            if (snsInfo == null || snsInfo.getAdXml() == null) {
                SnsMethodCalculate.markEndTimeMs("shouldShowPromotionalBar", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                z16 = false;
            } else {
                uq3.s0 s0Var = snsInfo.getAdXml().adPromotionInfo;
                z16 = (s0Var == null || !bv3.f0.c(s0Var.f375023a, s0Var.f375024b) || pw3.l0.S(this.f159342f)) ? false : true;
                SnsMethodCalculate.markEndTimeMs("shouldShowPromotionalBar", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            }
            if (z16) {
                uq3.s0 s0Var2 = snsInfo.getAdXml().adPromotionInfo;
                m mVar = this.f159474t;
                if (mVar.f159462d1 == null && (viewStub = (ViewStub) mVar.H0.findViewById(R.id.f39402kl)) != null) {
                    this.f159474t.f159462d1 = (PromotionBarLayout) bv3.y0.g(viewStub);
                    m2.j("MiroMsg.CardAdTimeLineItem", "inflate the promotionBar", null);
                }
                PromotionBarLayout promotionBarLayout = this.f159474t.f159462d1;
                if (promotionBarLayout != null) {
                    promotionBarLayout.setVisibility(0);
                    this.f159474t.f159462d1.setPromotionalPrice(s0Var2.f375027e);
                    this.f159474t.f159462d1.setRightTitle(s0Var2.f375028f);
                    bv3.y0.i(this.f159474t.f159462d1, bv3.c0.c(s0Var2.f375026d, s0Var2.f375025c));
                    this.f159474t.f159462d1.b(new nv3.c(s0Var2.f375023a, s0Var2.f375024b));
                }
            } else {
                PromotionBarLayout promotionBarLayout2 = this.f159474t.f159462d1;
                if (promotionBarLayout2 != null) {
                    promotionBarLayout2.setVisibility(8);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillPromotionalBar", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final void N(SnsInfo snsInfo) {
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("fillRollViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        try {
            SnsMethodCalculate.markStartTimeMs("shouldShowRollView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            boolean z16 = (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adRollInfo == null) ? false : true;
            SnsMethodCalculate.markEndTimeMs("shouldShowRollView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            if (z16) {
                uq3.t0 t0Var = snsInfo.getAdXml().adRollInfo;
                m mVar = this.f159474t;
                if (mVar.f159465g1 == null && (viewStub = (ViewStub) mVar.H0.findViewById(R.id.f39405ko)) != null) {
                    this.f159474t.f159465g1 = (LivingDescBarLayout) bv3.y0.g(viewStub);
                    m2.j("MiroMsg.CardAdTimeLineItem", "inflate the rollTextBar", null);
                }
                LivingDescBarLayout livingDescBarLayout = this.f159474t.f159465g1;
                if (livingDescBarLayout != null && t0Var != null) {
                    if (this.f159478x == null) {
                        this.f159478x = new p1(livingDescBarLayout);
                    }
                    p1 p1Var = this.f159478x;
                    p1Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("setAdRollInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
                    p1Var.f340362b = t0Var;
                    SnsMethodCalculate.markEndTimeMs("setAdRollInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
                    this.f159478x.a();
                    this.f159478x.d();
                    this.f159478x.e();
                    if (pw3.l0.S(this.f159342f)) {
                        this.f159474t.f159465g1.setVisibility(8);
                    }
                }
                m2.e("MiroMsg.CardAdTimeLineItem", "the rollingBar or adRollInfo is null!!", null);
                SnsMethodCalculate.markEndTimeMs("fillRollViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                return;
            }
            LivingDescBarLayout livingDescBarLayout2 = this.f159474t.f159465g1;
            if (livingDescBarLayout2 != null) {
                livingDescBarLayout2.setVisibility(8);
            }
        } catch (Throwable th6) {
            m2.e("MiroMsg.CardAdTimeLineItem", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("fillRollViewInfo", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final void O() {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m mVar = this.f159474t;
        if (mVar == null) {
            m2.e("MiroMsg.CardAdTimeLineItem", "initCommonShakeLogic, cardHolder==null", null);
            SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return;
        }
        ViewGroup viewGroup = mVar.I0;
        if (viewGroup instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewGroup;
        } else {
            m2.e("MiroMsg.CardAdTimeLineItem", "initCommonShakeLogic, shakeViewContainer err", null);
            frameLayout = null;
        }
        View view = this.f159474t.f159397v0;
        Activity activity = this.f159342f;
        if (activity == null || frameLayout == null || view == null) {
            m2.e("MiroMsg.CardAdTimeLineItem", "initCommonShakeLogic, params err", null);
        } else {
            this.H = new CommonShakeLogic(activity, frameLayout, view, 0, new uz3.i(this));
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final void P(SnsInfo snsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        try {
            if (this.I && CommonShakeLogic.d(snsInfo)) {
                if (this.H == null) {
                    O();
                }
                CommonShakeLogic commonShakeLogic = this.H;
                if (commonShakeLogic != null) {
                    commonShakeLogic.j(snsInfo, snsInfo.getAdInfo().commonShakeInfo, i17, i16);
                }
            } else {
                CommonShakeLogic commonShakeLogic2 = this.H;
                if (commonShakeLogic2 != null) {
                    commonShakeLogic2.j(snsInfo, null, i17, i16);
                }
            }
        } catch (Exception e16) {
            m2.e("MiroMsg.CardAdTimeLineItem", "refreshCommonShakeView, exp=" + e16, null);
            pw3.p.c("refreshCommonShakeView, cardAd", e16);
        }
        SnsMethodCalculate.markEndTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    public final boolean Q(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adLiveInfo == null) {
            SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        return true;
    }

    public final void S() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m2.j("MiroMsg.CardAdTimeLineItem", "try show play btn", null);
        m mVar = this.f159474t;
        if (mVar != null && mVar.f159365f0 != null && !this.f159479y) {
            m2.j("MiroMsg.CardAdTimeLineItem", "show play btn", null);
            this.f159474t.f159365f0.f158538i.setVisibility(0);
            this.f159474t.f159365f0.f158539j.setVisibility(8);
            this.f159474t.f159365f0.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
            this.f159474t.f159365f0.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f159480z) && (vVar = this.B) != null) {
            vVar.b();
        }
        String strV = pw3.x0.V(this.f159480z);
        if (strV == null || strV.equals(str)) {
            m2.j("MiroMsg.CardAdTimeLineItem", "onAdRemoved:" + str, null);
        } else {
            m2.e("MiroMsg.CardAdTimeLineItem", "onAdRemoved, curSnsId=" + strV + ", snsId=" + str, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 123);
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        int i17 = baseViewHolder.timeLineObject.ContentObj.f408747e;
        if (i17 == 5 || i17 == 15) {
            boolean zA = com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f159480z);
            m2.j("MiroMsg.CardAdTimeLineItem", "%s cardAd autoPlay pos %d", this, Integer.valueOf(i16));
            if (zA) {
                n04.e0.d().k();
                n04.g.a().e(this);
                com.tencent.mm.plugin.sns.ad.widget.living.v vVar = this.B;
                if (vVar != null) {
                    vVar.i();
                }
                SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                return;
            }
            n04.g.a().d();
            m2.s("MiroMsg.CardAdTimeLineItem", "%s cardAd autoPlay pos %d", this, Integer.valueOf(i16));
            SnsInfo snsInfo = this.f159480z;
            q84 q84VarA = z1.a(baseViewHolder);
            String strD = z1.d(baseViewHolder);
            mt3.a1 a1VarC = z1.c(this.f159344h);
            m mVar = (m) baseViewHolder;
            ViewGroup viewGroup = mVar.f159460b1;
            String str = baseViewHolder.f159366g;
            if (snsInfo != null && q84VarA != null && viewGroup != null) {
                m2.s("MiroMsg.CardAdTimeLineItem", "the sns info is " + snsInfo + " the media is " + q84VarA, null);
                av3.h hVar = new av3.h("MiroMsg.CardAdTimeLineItem");
                hVar.a(viewGroup);
                hVar.b(q84VarA);
                hVar.c(snsInfo);
                hVar.d(str);
                hVar.g(strD);
                hVar.f(a1VarC);
                hVar.e(3, new l(this));
            }
            SnsMethodCalculate.markStartTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            m2.j("MiroMsg.CardAdTimeLineItem", "try hide play btn", null);
            m mVar2 = this.f159474t;
            if (mVar2 != null && mVar2.f159365f0 != null) {
                m2.j("MiroMsg.CardAdTimeLineItem", "hide play btn", null);
                this.f159474t.f159365f0.f158538i.setVisibility(8);
                this.f159474t.f159365f0.f158539j.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            this.f159479y = true;
            if (baseViewHolder instanceof m) {
                mVar.f159459a1 = false;
            }
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        CommonShakeLogic commonShakeLogic = this.H;
        if (commonShakeLogic != null) {
            commonShakeLogic.d2();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m2.j("MiroMsg.CardAdTimeLineItem", "onUIPause", null);
        J();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        ViewGroup viewGroup;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m mVar = this.f159474t;
        if (mVar == null || (viewGroup = mVar.I0) == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            return null;
        }
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, this.f159474t.I0.getMeasuredWidth() + i16, this.f159474t.I0.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        return rect;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        this.f159474t = (m) baseViewHolder;
        if (BaseTimeLineItem.s(baseViewHolder) != null) {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cok);
            if (!baseViewHolder.f159386q) {
                this.f159474t.H0 = (ViewGroup) BaseTimeLineItem.s(baseViewHolder).inflate();
                baseViewHolder.f159386q = true;
            }
        } else if (!baseViewHolder.f159386q) {
            this.f159474t.H0 = (ViewGroup) baseViewHolder.f159370i.findViewById(R.id.f39365jn);
            baseViewHolder.f159386q = true;
        }
        SnsMethodCalculate.markStartTimeMs("initActionButtonComponent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        ComponentCallbacks2 componentCallbacks2 = this.f159342f;
        this.D = new uz3.g(this, "actionButtonLayoutRoot", componentCallbacks2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) componentCallbacks2 : null, this.f159474t.H0);
        SnsMethodCalculate.markEndTimeMs("initActionButtonComponent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m mVar = this.f159474t;
        mVar.I0 = (ViewGroup) mVar.H0.findViewById(R.id.jdk);
        ViewGroup viewGroup = this.f159474t.I0;
        if (viewGroup instanceof RoundedCornerFrameLayout) {
            ((RoundedCornerFrameLayout) viewGroup).setRadius(is4.a.b(this.f159342f, 4));
        }
        m mVar2 = this.f159474t;
        mVar2.J0 = (ViewGroup) mVar2.H0.findViewById(R.id.kmv);
        m mVar3 = this.f159474t;
        mVar3.K0 = (MaskImageView) mVar3.H0.findViewById(R.id.n6s);
        this.f159474t.K0.setOnClickListener(this.f159344h.f160248f.f159807o);
        m mVar4 = this.f159474t;
        mVar4.Y0 = (TextView) mVar4.H0.findViewById(R.id.cue);
        this.f159474t.Y0.setClickable(false);
        this.f159474t.Y0.setLongClickable(false);
        m mVar5 = this.f159474t;
        mVar5.X0 = (TextView) mVar5.H0.findViewById(R.id.cud);
        this.f159474t.X0.setClickable(false);
        this.f159474t.X0.setLongClickable(false);
        m mVar6 = this.f159474t;
        f9 f9Var = new f9();
        mVar6.f159365f0 = f9Var;
        f9Var.f158537h = mVar6.H0.findViewById(R.id.n6u);
        f9 f9Var2 = this.f159474t.f159365f0;
        View view = f9Var2.f158537h;
        f9Var2.f158533d = view;
        view.setOnClickListener(this.f159344h.f160248f.I);
        f9 f9Var3 = this.f159474t.f159365f0;
        f9Var3.f158535f = (ImageView) f9Var3.f158537h.findViewById(R.id.f43475o70);
        f9 f9Var4 = this.f159474t.f159365f0;
        f9Var4.f158538i = (ImageView) f9Var4.f158537h.findViewById(R.id.nhn);
        f9 f9Var5 = this.f159474t.f159365f0;
        f9Var5.f158539j = (MMPinProgressBtn) f9Var5.f158537h.findViewById(R.id.lbi);
        f9 f9Var6 = this.f159474t.f159365f0;
        f9Var6.f158541l = (TextView) f9Var6.f158537h.findViewById(R.id.dgp);
        f9 f9Var7 = this.f159474t.f159365f0;
        f9Var7.f158540k = (TextView) f9Var7.f158537h.findViewById(R.id.dhd);
        m mVar7 = this.f159474t;
        mVar7.O0 = mVar7.H0.findViewById(R.id.n1x);
        m mVar8 = this.f159474t;
        mVar8.P0 = (ImageView) mVar8.H0.findViewById(R.id.n1w);
        m mVar9 = this.f159474t;
        mVar9.Q0 = (TextView) mVar9.H0.findViewById(R.id.n1y);
        m mVar10 = this.f159474t;
        mVar10.S0 = mVar10.H0.findViewById(R.id.bcp);
        m mVar11 = this.f159474t;
        mVar11.T0 = mVar11.H0.findViewById(R.id.bcq);
        m mVar12 = this.f159474t;
        mVar12.U0 = (ImageView) mVar12.H0.findViewById(R.id.phc);
        m mVar13 = this.f159474t;
        mVar13.W0 = (ImageView) mVar13.H0.findViewById(R.id.phe);
        m mVar14 = this.f159474t;
        mVar14.V0 = (TextView) mVar14.H0.findViewById(R.id.phf);
        this.f159474t.V0.setTextSize(0, is4.a.f(a3.f181960a, R.dimen.akg));
        m mVar15 = this.f159474t;
        mVar15.L0 = mVar15.H0.findViewById(R.id.b8d);
        m mVar16 = this.f159474t;
        mVar16.M0 = (Button) mVar16.H0.findViewById(R.id.b8e);
        m mVar17 = this.f159474t;
        mVar17.N0 = (Button) mVar17.H0.findViewById(R.id.b8f);
        this.f159474t.M0.setOnClickListener(this.f159344h.f160248f.Q);
        this.f159474t.N0.setOnClickListener(this.f159344h.f160248f.R);
        m mVar18 = this.f159474t;
        mVar18.R0 = (SnsCardAdTagListView) mVar18.H0.findViewById(R.id.b7k);
        this.f159474t.R0.setActivityContext(this.f159342f);
        m mVar19 = this.f159474t;
        mVar19.f159460b1 = (ViewGroup) mVar19.H0.findViewById(R.id.n6t);
        m mVar20 = this.f159474t;
        mVar20.Z0 = mVar20.H0.findViewById(R.id.f39188eu);
        m mVar21 = this.f159474t;
        mVar21.f159466h1 = (ViewStub) mVar21.H0.findViewById(R.id.f39387k6);
        m mVar22 = this.f159474t;
        mVar22.f159468j1 = (ViewStub) mVar22.H0.findViewById(R.id.n4i);
        m mVar23 = this.f159474t;
        mVar23.f159470l1 = (ViewStub) mVar23.H0.findViewById(R.id.b9y);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m2.j("MiroMsg.CardAdTimeLineItem", "pause", null);
        if (J()) {
            S();
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(58:6|(1:8)|9|(1:15)|16|(2:21|(2:23|(1:29)(1:28))(1:30))(1:20)|31|(1:33)|34|(1:36)|37|(1:39)|40|(1:42)|43|(2:45|(1:47)(1:48))|49|(1:51)|52|(2:59|(1:61)(39:63|(1:65)(2:66|(3:68|(1:70)|71)(2:72|(1:74)))|75|(1:77)|78|(1:82)|83|(1:85)(1:86)|87|(1:89)(1:90)|91|(1:93)(1:94)|291|95|(3:97|(1:99)|100)(2:101|(1:103))|107|(1:109)(1:110)|111|(1:117)|118|(1:120)(1:121)|122|(3:124|(1:126)|127)(2:128|(3:130|(1:132)|133))|134|(1:136)(1:137)|138|(2:142|(8:144|(2:148|(1:150))|151|(1:153)|154|(1:156)|157|(1:159))(5:160|(1:162)|163|(1:176)(3:169|(1:171)(2:172|(1:174))|175)|(1:178)))|179|(1:184)(1:183)|185|(8:187|(6:189|(1:191)(1:192)|193|(1:195)|196|(1:198))(2:199|(7:211|(1:213)(14:214|(1:216)|217|(1:219)|220|(1:222)|223|(2:225|(1:227)(2:228|(1:230)(2:231|(1:233)(2:234|(1:236)))))(2:237|(1:239)(2:240|(1:242)(2:243|(2:245|(1:247))(1:248))))|249|(1:251)(1:252)|253|(1:255)(1:256)|257|(4:259|292|260|261))|262|(1:264)|265|(1:267)|268)(4:204|(1:206)|207|(1:209)))|210|262|(0)|265|(0)|268)(1:269)|270|(1:272)|273|(1:275)(2:276|(1:282))|283|(1:287)|288|289))(1:58)|62|75|(0)|78|(2:80|82)|83|(0)(0)|87|(0)(0)|91|(0)(0)|291|95|(0)(0)|107|(0)(0)|111|(3:113|115|117)|118|(0)(0)|122|(0)(0)|134|(0)(0)|138|(3:140|142|(0)(0))(0)|179|(2:181|184)(0)|185|(0)(0)|270|(0)|273|(0)(0)|283|(2:285|287)|288|289) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x067d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x067e, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.d("MiroMsg.CardAdTimeLineItem", r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0666 A[Catch: Exception -> 0x067d, TryCatch #0 {Exception -> 0x067d, blocks: (B:95:0x060d, B:97:0x0623, B:99:0x0638, B:100:0x0658, B:101:0x0666, B:103:0x0676), top: B:291:0x060d }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0e76  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0ea0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0ea4  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0eb0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0ed3  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0ed7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0623 A[Catch: Exception -> 0x067d, TryCatch #0 {Exception -> 0x067d, blocks: (B:95:0x060d, B:97:0x0623, B:99:0x0638, B:100:0x0658, B:101:0x0666, B:103:0x0676), top: B:291:0x060d }] */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r46, int r47, com.tencent.mm.plugin.sns.ui.vs r48, com.tencent.mm.protocal.protobuf.TimeLineObject r49, int r50, com.tencent.mm.plugin.sns.ui.pp r51) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.n.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // n04.d
    public void stop() {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        m2.j("MiroMsg.CardAdTimeLineItem", "%s cardAd stop", this);
        this.f159479y = false;
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f159480z) && (vVar = this.B) != null) {
            vVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        return "CardAdTimeLineItem";
    }
}
