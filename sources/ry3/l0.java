package ry3;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pa;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView;
import com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import iv3.d4;
import iv3.f4;
import kotlinx.coroutines.flow.g3;
import mt3.a1;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class l0 extends v implements mt3.i0 {
    public d4 A;
    public int B;

    /* renamed from: p, reason: collision with root package name */
    public final Activity f350729p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.storage.n f350730q;

    /* renamed from: r, reason: collision with root package name */
    public final a1 f350731r;

    /* renamed from: t, reason: collision with root package name */
    public vu3.d f350733t;

    /* renamed from: v, reason: collision with root package name */
    public final vz3.l f350735v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.ui.widget.l f350736w;

    /* renamed from: x, reason: collision with root package name */
    public rr3.z f350737x;

    /* renamed from: y, reason: collision with root package name */
    public final RelativeLayout f350738y;

    /* renamed from: z, reason: collision with root package name */
    public final FrameLayout f350739z;

    /* renamed from: s, reason: collision with root package name */
    public boolean f350732s = false;

    /* renamed from: u, reason: collision with root package name */
    public final vu3.f f350734u = new vu3.f();
    public final View.OnClickListener C = new i0(this);
    public boolean D = false;
    public boolean E = false;
    public final vu3.e F = new k0(this);

    public l0(Activity activity, int i16, TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var, RelativeLayout relativeLayout, FrameLayout frameLayout) {
        vz3.l fVar;
        this.f350729p = activity;
        this.f350791d = timeLineObject;
        this.f350792e = snsInfo;
        this.f350798n = iVar;
        this.f350731r = a1Var;
        this.f350738y = relativeLayout;
        this.f350739z = frameLayout;
        SnsMethodCalculate.markStartTimeMs("newFullCardBusinessByType", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.FullCardAdBusinessHelper");
        if (i16 == 35) {
            fVar = new vz3.f();
        } else if (i16 == 39) {
            fVar = new wz3.y(1);
        } else if (i16 == 41) {
            fVar = new vz3.m();
        } else if (i16 != 47) {
            switch (i16) {
                case 28:
                    fVar = new vz3.t();
                    break;
                case 29:
                    fVar = new vz3.k();
                    break;
                case 30:
                    fVar = new vz3.o();
                    break;
                case 31:
                    fVar = new vz3.r();
                    break;
                case 32:
                    fVar = new wz3.y(0);
                    break;
                default:
                    fVar = null;
                    break;
            }
        } else {
            fVar = new wz3.y(2);
        }
        SnsMethodCalculate.markEndTimeMs("newFullCardBusinessByType", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.FullCardAdBusinessHelper");
        this.f350735v = fVar;
    }

    public static /* synthetic */ vu3.d l(l0 l0Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        vu3.d dVar = l0Var.f350733t;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        return dVar;
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        vz3.l lVar = this.f350735v;
        if (lVar != null) {
            lVar.j();
        }
        mv3.e eVar = this.f350734u.f386243h;
        if (eVar != null) {
            eVar.a();
        }
        rr3.z zVar = this.f350737x;
        if (zVar != null) {
            zVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
    }

    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        m2.j("MicroMsg.FullCardAdDetailItemNew", "initView", null);
        this.f350793f = view;
        this.f350794g = view2;
        vu3.d dVarG = vu3.f.g(view);
        this.f350733t = dVarG;
        boolean z16 = this.f350799o;
        vu3.c cVar = dVarG.T;
        cVar.f386207g = z16;
        cVar.f386201a = ((SnsCommentDetailUI) this.f350729p).s7();
        vu3.d dVar = this.f350733t;
        vu3.c cVar2 = dVar.T;
        vz3.l lVar = this.f350735v;
        cVar2.f386205e = lVar;
        cVar2.f386206f = new e0(this);
        dVar.f386235z = view.findViewById(R.id.ggo);
        vu3.d dVar2 = this.f350733t;
        dVar2.f386233x = this.f350796i;
        dVar2.f386234y = this.f350797m;
        this.f350795h = dVar2.f386224o;
        SnsInfo snsInfo = this.f350792e;
        if (snsInfo != null) {
            dVar2.T.f386208h = snsInfo.isSolidBreakFrameAd();
        }
        if (lVar != null) {
            lVar.f(this.f350729p, this.f350731r, this.f350798n, this.f350733t, this.f350734u);
        }
        vu3.e eVar = this.F;
        vu3.f fVar = this.f350734u;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setWraperInterface", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        fVar.f386245j = eVar;
        SnsMethodCalculate.markEndTimeMs("setWraperInterface", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        fVar.f(this.f350733t);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
    }

    @Override // ry3.v
    public void g() {
        vu3.d dVar;
        f9 f9Var;
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        m2.j("MicroMsg.FullCardAdDetailItemNew", "onPause, hasPlayedVideo=" + this.D, null);
        this.E = true;
        try {
            if (this.D && (f9Var = (dVar = this.f350733t).f386224o) != null && f9Var.f158536g != null) {
                vu3.f fVar = this.f350734u;
                boolean z16 = dVar.T.f386203c;
                fVar.getClass();
                SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
                fVar.h(z16, false);
                SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
                d4 d4Var = this.A;
                if (d4Var != null && d4Var.n(this.f350792e)) {
                    d4 d4Var2 = this.A;
                    d4Var2.getClass();
                    SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                    m2.j(d4Var2.j(), "onPause", null);
                    ((g3) d4Var2.O).i(Boolean.FALSE);
                    SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                }
                SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
                vz3.l lVar = this.f350735v;
                if (lVar != null) {
                    lVar.onVideoPause();
                }
                SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
                a1 a1Var = this.f350731r;
                if (a1Var != null && (snsInfo = this.f350792e) != null) {
                    a1Var.s(snsInfo.field_snsId);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FullCardAdDetailItemNew", "onPause, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
    }

    @Override // ry3.v
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        super.i();
        vz3.l lVar = this.f350735v;
        if (lVar != null) {
            lVar.c();
        }
        mv3.e eVar = this.f350734u.f386243h;
        if (eVar != null) {
            eVar.a();
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.tencent.mm.plugin.sns.ui.f9] */
    /* JADX WARN: Type inference failed for: r2v33, types: [com.tencent.mm.plugin.sns.ui.OfflineVideoView, com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView] */
    /* JADX WARN: Type inference failed for: r2v35, types: [com.tencent.mm.plugin.sns.ui.OnlineVideoView, com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.tencent.mm.plugin.sns.ui.OnlineVideoView$IVideoViewCallback, com.tencent.mm.plugin.sns.ui.g7, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.app.Activity, android.content.Context] */
    @Override // ry3.v
    public void j() throws Throwable {
        ADXml adXml;
        int i16;
        String str;
        vu3.f fVar;
        Context context;
        a1 a1Var;
        String str2;
        String str3;
        String str4;
        Context context2;
        String str5;
        String str6;
        l0 l0Var;
        a1 a1Var2;
        vu3.f fVar2;
        String str7;
        String str8;
        boolean z16;
        ?? r76;
        ?? r36;
        vu3.f fVar3;
        String str9;
        String uxinfo;
        ?? r112;
        ViewGroup.LayoutParams layoutParamsC;
        SnsInfo snsInfo;
        View view;
        View view2;
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        m2.j("MicroMsg.FullCardAdDetailItemNew", "refreshView", null);
        SnsInfo snsInfoA = g1.a(this.f350792e.getSnsId());
        this.f350792e = snsInfoA;
        this.f350730q = null;
        if (snsInfoA == null || snsInfoA.getAdXml() == null) {
            adXml = null;
        } else {
            adXml = this.f350792e.getAdXml();
            this.f350730q = adXml.adFullCardInfo;
        }
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        a1 a1Var3 = this.f350731r;
        if (a1Var3 != null) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            i16 = a1Var3.f306594j;
        } else {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            i16 = 1;
        }
        boolean z17 = this.f350799o;
        ?? r86 = this.f350729p;
        this.B = pw3.l0.u("MicroMsg.FullCardAdDetailItemNew", r86, i16, z17);
        this.f350733t.T.f386203c = vu3.f.n(adXml);
        vu3.d dVar = this.f350733t;
        com.tencent.mm.plugin.sns.storage.n nVar = this.f350730q;
        SnsInfo snsInfo2 = this.f350792e;
        TimeLineObject timeLineObject = this.f350791d;
        vu3.f fVar4 = this.f350734u;
        fVar4.getClass();
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        fVar4.f386236a = dVar;
        fVar4.f386237b = nVar;
        fVar4.f386238c = snsInfo2;
        fVar4.f386239d = r86;
        fVar4.f386240e = a1Var3;
        fVar4.f386241f = timeLineObject;
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        f4.b(this.f350733t, this.f350792e, this.f350798n, null);
        SnsMethodCalculate.markStartTimeMs("bindAdContinuousLikeComponent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        if (this.f350736w == null) {
            androidx.lifecycle.y yVar = r86 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) r86 : null;
            View view3 = this.f350796i;
            vu3.d dVar2 = this.f350733t;
            a1Var = a1Var3;
            str2 = "MicroMsg.FullCardAdDetailItemNew";
            str3 = "refreshView";
            str4 = "bindAdContinuousLikeComponent";
            fVar = fVar4;
            context = r86;
            str = "initData";
            this.f350736w = new g0(this, "AdContinuousLikeComponentDetail", yVar, view3, dVar2.H, dVar2.O, dVar2.T.f386201a, this.f350731r, this.f350798n);
        } else {
            str = "initData";
            fVar = fVar4;
            context = r86;
            a1Var = a1Var3;
            str2 = "MicroMsg.FullCardAdDetailItemNew";
            str3 = "refreshView";
            str4 = "bindAdContinuousLikeComponent";
        }
        this.f350736w.f(this.f350792e);
        SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        SnsMethodCalculate.markStartTimeMs("bindAdFireworkCheerComponent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        if (this.A == null) {
            androidx.lifecycle.y yVar2 = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
            View view4 = this.f350796i;
            RelativeLayout relativeLayout = this.f350738y;
            FrameLayout frameLayout = this.f350739z;
            vu3.d dVar3 = this.f350733t;
            a1Var2 = a1Var;
            context2 = context;
            fVar2 = fVar;
            str8 = str2;
            str5 = "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew";
            str6 = "bindAdFireworkCheerComponent";
            str7 = str3;
            f0 f0Var = new f0(this, "AdFireworkCheerComponent", yVar2, view4, relativeLayout, frameLayout, dVar3.H, dVar3.O, dVar3.M, this.B, dVar3.T.f386201a, this.f350731r, this.f350798n, null, null);
            l0Var = this;
            l0Var.A = f0Var;
        } else {
            context2 = context;
            str5 = "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew";
            str6 = "bindAdFireworkCheerComponent";
            l0Var = this;
            a1Var2 = a1Var;
            fVar2 = fVar;
            str7 = str3;
            str8 = str2;
        }
        d4 d4Var = l0Var.A;
        vu3.d dVar4 = l0Var.f350733t;
        AdSocialAttitudeView adSocialAttitudeView = dVar4.H;
        AdAttitudeAttractView adAttitudeAttractView = dVar4.M;
        d4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("attachView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        if (adSocialAttitudeView != null) {
            d4Var.f272764q = adSocialAttitudeView;
        }
        if (adAttitudeAttractView != null) {
            d4Var.f272765r = adAttitudeAttractView;
        }
        SnsMethodCalculate.markEndTimeMs("attachView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        l0Var.A.f(l0Var.f350792e);
        String str10 = str5;
        SnsMethodCalculate.markEndTimeMs(str6, str10);
        SnsInfo snsInfo3 = l0Var.f350792e;
        SnsMethodCalculate.markStartTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        SnsMethodCalculate.markStartTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
        if (snsInfo3 == null) {
            SnsMethodCalculate.markEndTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
            z16 = false;
        } else {
            ADXml adXml2 = snsInfo3.getAdXml();
            z16 = (adXml2 != null ? adXml2.randomPickCardAdInfo : null) != null;
            SnsMethodCalculate.markEndTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        if (z16 && l0Var.f350737x == null && context2 != null && (view = l0Var.f350733t.f386235z) != null && (view2 = l0Var.f350796i) != null) {
            l0Var.f350737x = new rr3.z(context2, 1, l0Var.B, view, view2, l0Var.f350731r);
        }
        rr3.z zVar = l0Var.f350737x;
        if (zVar != null) {
            zVar.e(l0Var.f350792e);
            rr3.z zVar2 = l0Var.f350737x;
            zVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
            r76 = 0;
            m2.j("RandomPickCardLogic", "onScrollIdle", null);
            zVar2.f348861l.m();
            SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
            l0Var.f350737x.g();
        } else {
            r76 = 0;
        }
        View view5 = l0Var.f350733t.f386235z;
        if (view5 instanceof AdRoundedCornerFrameLayout) {
            AdRoundedCornerFrameLayout adRoundedCornerFrameLayout = (AdRoundedCornerFrameLayout) view5;
            r36 = 1;
            adRoundedCornerFrameLayout.setIsReportTouchDownPositon(true);
            adRoundedCornerFrameLayout.c(l0Var.f350792e, 2);
        } else {
            r36 = 1;
        }
        l0Var.D = false;
        l0Var.E = false;
        if (l0Var.f350730q != null) {
            fVar3 = fVar2;
            layoutParamsC = fVar3.c(l0Var.B);
            str9 = str8;
        } else {
            fVar3 = fVar2;
            str9 = str8;
            m2.e(str9, "invalid full card", r76);
            SnsInfo snsInfo4 = l0Var.f350792e;
            String strT0 = snsInfo4 == null ? "" : pw3.x0.t0(snsInfo4.field_snsId);
            SnsInfo snsInfo5 = l0Var.f350792e;
            if (snsInfo5 != null) {
                boolean zIsFullCardAd = snsInfo5.isFullCardAd();
                uxinfo = l0Var.f350792e.getUxinfo();
                r112 = zIsFullCardAd;
            } else {
                uxinfo = "";
                r112 = 0;
            }
            pw3.d0.a("fullcard_info_null", strT0, 0, r112, uxinfo);
            layoutParamsC = r76;
        }
        l0Var.f350733t.f386224o.a(l0Var.f350791d, 0, l0Var.f350792e.getLocalid(), r36);
        l0Var.f350733t.f386224o.f158540k.setVisibility(8);
        i1 i1VarNa = l4.Na();
        r50 r50Var = l0Var.f350791d.ContentObj;
        q84 q84Var = (r50Var == null || r50Var.f408750h.size() < r36) ? r76 : (q84) l0Var.f350791d.ContentObj.f408750h.get(0);
        if (q84Var != null) {
            SnsAdCardVideoEndView snsAdCardVideoEndView = l0Var.f350733t.f386225p;
            if (snsAdCardVideoEndView != null) {
                pa paVar = l0Var.f350730q.endCoverViewInfo;
                String str11 = str;
                SnsMethodCalculate.markStartTimeMs(str11, "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
                if (paVar == null) {
                    snsAdCardVideoEndView.c(false);
                }
                snsAdCardVideoEndView.f160946d = paVar;
                snsAdCardVideoEndView.f160957r = 2;
                SnsMethodCalculate.markEndTimeMs(str11, "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
                if (l0Var.f350733t.f386225p.a(l0Var.f350792e)) {
                    l0Var.f350732s = false;
                }
            }
            SnsMethodCalculate.markStartTimeMs("onRefresh", str10);
            vz3.l lVar = l0Var.f350735v;
            if (lVar != null) {
                a1 a1Var4 = a1Var2;
                if (a1Var4 != null && (snsInfo = l0Var.f350792e) != null) {
                    String strT02 = pw3.x0.t0(snsInfo.field_snsId);
                    if (!TextUtils.isEmpty(strT02)) {
                        a1Var4.a(strT02, l0Var);
                    }
                }
                lVar.a(0, l0Var.f350792e, l0Var.f350730q, layoutParamsC);
            }
            SnsMethodCalculate.markEndTimeMs("onRefresh", str10);
            StringBuilder sb6 = new StringBuilder("refreshView, hash=");
            sb6.append(hashCode());
            sb6.append(", snsId=");
            SnsInfo snsInfo6 = l0Var.f350792e;
            sb6.append(snsInfo6 != null ? Long.valueOf(snsInfo6.field_snsId) : "");
            sb6.append(", useOnlineVideo=");
            sb6.append(l0Var.f350733t.T.f386203c);
            m2.j(str9, sb6.toString(), r76);
            fVar3.e(q84Var, i1VarNa, 0, l0Var.f350733t.T.f386203c);
            int i17 = l0Var.f350791d.ContentObj.f408747e;
            View.OnClickListener onClickListener = l0Var.C;
            if (i17 == 1) {
                l0Var.f350733t.f386221l.setTag(l0Var);
                l0Var.f350733t.f386221l.setOnClickListener(onClickListener);
            } else if (i17 == 15 || i17 == 5) {
                l0Var.f350733t.f386224o.f158533d.setTag(l0Var);
                l0Var.f350733t.f386231v.setTag(l0Var);
                l0Var.f350733t.f386224o.f158533d.setOnClickListener(onClickListener);
                l0Var.f350733t.f386231v.setOnClickListener(onClickListener);
                SnsInfo snsInfo7 = l0Var.f350792e;
                if (snsInfo7 == null || !snsInfo7.isAdForbidAutoPlay()) {
                    fVar3.l(l0Var.f350733t.T.f386203c);
                } else {
                    n();
                }
                if (lVar != null) {
                    lVar.d();
                }
                d4 d4Var2 = l0Var.A;
                if (d4Var2 != null && d4Var2.n(l0Var.f350792e)) {
                    d4 d4Var3 = l0Var.A;
                    d4Var3.getClass();
                    SnsMethodCalculate.markStartTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                    m2.j(d4Var3.j(), "onPlay", r76);
                    ((g3) d4Var3.O).i(Boolean.TRUE);
                    SnsMethodCalculate.markEndTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                }
                l0Var.D = true;
            }
        } else {
            i1VarNa.h(l0Var.f350733t.f386224o.f158536g, -1, context2.hashCode(), 0);
            l0Var.f350733t.f386224o.f158541l.setVisibility(8);
            l0Var.f350733t.f386224o.f158536g.setVideoCallback(r76);
            ?? r26 = l0Var.f350733t.f386232w;
            if (r26 != 0) {
                r26.setVideoCallback(r76);
            }
        }
        SnsInfo snsInfo8 = l0Var.f350792e;
        if (snsInfo8 != null && snsInfo8.isAdForbidAutoPlay()) {
            n();
        }
        SnsMethodCalculate.markEndTimeMs(str7, str10);
    }

    @Override // ry3.v
    public SnsInfo k(SnsInfo snsInfo) {
        AdSocialAttitudeView adSocialAttitudeView;
        SnsInfo snsInfo2;
        SnsMethodCalculate.markStartTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        vu3.d dVar = this.f350733t;
        if (dVar == null || (adSocialAttitudeView = dVar.H) == null) {
            SnsMethodCalculate.markEndTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            return snsInfo;
        }
        SnsMethodCalculate.markStartTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        if (snsInfo != null && (snsInfo2 = adSocialAttitudeView.f153675u) != null) {
            snsInfo.setLikeFlag(snsInfo2.getLikeFlag());
        }
        SnsMethodCalculate.markEndTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        return snsInfo;
    }

    public vu3.d m() {
        SnsMethodCalculate.markStartTimeMs("getWrapViewHolder", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        vu3.d dVar = this.f350733t;
        SnsMethodCalculate.markEndTimeMs("getWrapViewHolder", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        return dVar;
    }

    public final void n() {
        Activity activity = this.f350729p;
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        m2.j("MicroMsg.FullCardAdDetailItemNew", "showPlayBtn", null);
        try {
            this.f350733t.f386224o.f158538i.setVisibility(0);
            this.f350733t.f386224o.f158539j.setVisibility(8);
            this.f350733t.f386224o.f158538i.setImageDrawable(is4.a.i(activity, R.raw.shortvideo_play_btn));
            this.f350733t.f386224o.f158538i.setContentDescription(activity.getString(R.string.hjf));
        } catch (Exception e16) {
            m2.e("MicroMsg.FullCardAdDetailItemNew", "showPlayBtn, exp=" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
    }
}
