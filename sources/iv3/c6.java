package iv3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class c6 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public static final r4 Q = new r4(null);
    public static final kotlinx.coroutines.q0 R;
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public zx3.c F;
    public zx3.a G;
    public SnsInfo H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final kotlinx.coroutines.flow.i2 f272741J;
    public boolean K;
    public boolean L;
    public boolean M;
    public kotlinx.coroutines.q2 N;
    public final i5 O;
    public final k5 P;

    /* renamed from: o, reason: collision with root package name */
    public final mt3.a1 f272742o;

    /* renamed from: p, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f272743p;

    /* renamed from: q, reason: collision with root package name */
    public final BaseTimeLineItem.BaseViewHolder f272744q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f272745r;

    /* renamed from: s, reason: collision with root package name */
    public AdSocialAttitudeView f272746s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f272747t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f272748u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f272749v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f272750w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f272751x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f272752y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f272753z;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        R = new u5(kotlinx.coroutines.p0.f293213d);
    }

    public c6(String str, androidx.lifecycle.y yVar, View view, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        super(str, yVar, view);
        this.f272742o = a1Var;
        this.f272743p = iVar;
        this.f272744q = baseViewHolder;
        this.f272745r = oh5.h.a(new n5(view));
        this.f272748u = oh5.h.a(new b5(this));
        this.f272749v = oh5.h.a(new f5(this));
        this.f272750w = oh5.h.a(new d5(this));
        this.f272751x = oh5.h.a(new j5(this));
        this.f272752y = oh5.h.a(new c5(this));
        this.f272753z = oh5.h.a(new e5(this));
        this.A = oh5.h.a(new g5(this));
        this.B = oh5.h.a(new o5(this, view));
        this.C = oh5.h.a(new l5(view));
        this.D = oh5.h.a(new a5(view));
        this.E = oh5.h.a(new h5(view));
        this.I = oh5.h.a(m5.f272895d);
        this.f272741J = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.O = new i5(this);
        this.P = new k5(this);
    }

    public static final WeImageView A(c6 c6Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMCheerIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        c6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getMCheerIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        WeImageView weImageView = (WeImageView) ((oh5.n) c6Var.f272752y).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCheerIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMCheerIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return weImageView;
    }

    public static final WeImageView B(c6 c6Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        c6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getMCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        WeImageView weImageView = (WeImageView) ((oh5.n) c6Var.f272750w).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return weImageView;
    }

    public static final /* synthetic */ MMPAGView C(c6 c6Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        MMPAGView mMPAGViewG = c6Var.G();
        SnsMethodCalculate.markEndTimeMs("access$getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return mMPAGViewG;
    }

    public static final /* synthetic */ AdSocialAttitudeView D(c6 c6Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMShowAdPatAttitudeView$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        AdSocialAttitudeView adSocialAttitudeView = c6Var.f272746s;
        SnsMethodCalculate.markEndTimeMs("access$getMShowAdPatAttitudeView$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return adSocialAttitudeView;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void E(iv3.c6 r21, android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.c6.E(iv3.c6, android.content.Context):void");
    }

    public static final void x(c6 c6Var, int i16) throws JSONException {
        Object obj;
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("access$doClickReport", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        c6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        mt3.a1 a1Var = c6Var.f272742o;
        int i17 = a1Var != null ? a1Var.f306594j : 0;
        int i18 = i17 == 0 ? 1 : 2;
        JSONObject jSONObject = new JSONObject();
        zx3.a aVar = c6Var.G;
        Object obj2 = null;
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("getNumberRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
            obj = aVar.f447896a;
            SnsMethodCalculate.markEndTimeMs("getNumberRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
        } else {
            obj = null;
        }
        jSONObject.put("numberRequestId", obj);
        SnsInfo snsInfo = c6Var.H;
        if (snsInfo != null && (adInfo = snsInfo.getAdInfo(i17)) != null) {
            obj2 = adInfo.uxInfo;
        }
        jSONObject.put("uxinfo", obj2);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i18);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("act_type", i16);
        jSONObject2.put("act_cnt", 1);
        jSONObject2.put("tag", "clk");
        jSONArray.put(jSONObject2);
        jSONObject.put("ad_trace_msg", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        pw3.l0.a("sns_ad_social_like_pat_click_report", string);
        SnsMethodCalculate.markEndTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("access$doClickReport", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }

    public static final /* synthetic */ zx3.a y(c6 c6Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdPatInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        zx3.a aVar = c6Var.G;
        SnsMethodCalculate.markEndTimeMs("access$getMAdPatInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return aVar;
    }

    public static final /* synthetic */ zx3.c z(c6 c6Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdSocialInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        zx3.c cVar = c6Var.F;
        SnsMethodCalculate.markEndTimeMs("access$getMAdSocialInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return cVar;
    }

    public final void F(int i16) {
        SnsMethodCalculate.markStartTimeMs("doCommentViewVisibility", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        if (i16 == 0) {
            View viewH = H();
            if (viewH != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "doCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "doCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewH2 = H();
            if (viewH2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewH2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "doCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewH2, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "doCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("doCommentViewVisibility", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }

    public final MMPAGView G() {
        SnsMethodCalculate.markStartTimeMs("getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        MMPAGView mMPAGView = (MMPAGView) ((oh5.n) this.f272751x).getValue();
        SnsMethodCalculate.markEndTimeMs("getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return mMPAGView;
    }

    public final View H() {
        SnsMethodCalculate.markStartTimeMs("getMShowCommentView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        View view = (View) ((oh5.n) this.B).getValue();
        SnsMethodCalculate.markEndTimeMs("getMShowCommentView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        return view;
    }

    public final void I(int i16) {
        SnsMethodCalculate.markStartTimeMs("resetCommentViewVisibility", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        if (i16 == 0) {
            View viewH = H();
            if (viewH != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "resetCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "resetCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            AdSocialAttitudeView adSocialAttitudeView = this.f272746s;
            if (adSocialAttitudeView != null) {
                adSocialAttitudeView.setVisibility(8);
            }
        } else {
            View viewH2 = H();
            if (viewH2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewH2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "resetCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewH2, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent", "resetCommentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            AdSocialAttitudeView adSocialAttitudeView2 = this.f272746s;
            if (adSocialAttitudeView2 != null) {
                adSocialAttitudeView2.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetCommentViewVisibility", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }

    public final void J() {
        SnsMethodCalculate.markStartTimeMs("stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        MMPAGView mMPAGViewG = G();
        if (mMPAGViewG != null) {
            mMPAGViewG.setProgress(0.0d);
        }
        MMPAGView mMPAGViewG2 = G();
        if (mMPAGViewG2 != null) {
            mMPAGViewG2.setVisibility(8);
        }
        MMPAGView mMPAGViewG3 = G();
        if (mMPAGViewG3 != null) {
            mMPAGViewG3.i(this.P);
        }
        MMPAGView mMPAGViewG4 = G();
        if (mMPAGViewG4 != null) {
            mMPAGViewG4.j(this.O);
        }
        if (!this.K) {
            com.tencent.mm.sdk.platformtools.m2.s(j(), "stopPAGPlay return", null);
            SnsMethodCalculate.markEndTimeMs("stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            return;
        }
        this.K = false;
        MMPAGView mMPAGViewG5 = G();
        if (mMPAGViewG5 != null) {
            mMPAGViewG5.post(new b6(this));
        }
        SnsMethodCalculate.markEndTimeMs("stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        kotlin.jvm.internal.o.g(model, "model");
        if (!this.f272747t) {
            SnsMethodCalculate.markStartTimeMs("getMShowAdPatAttitudeStub", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            ViewStub viewStub = (ViewStub) ((oh5.n) this.f272745r).getValue();
            SnsMethodCalculate.markEndTimeMs("getMShowAdPatAttitudeStub", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.f272746s = viewInflate instanceof AdSocialAttitudeView ? (AdSocialAttitudeView) viewInflate : null;
            this.f272747t = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(j(), "bindComponentModel, snsId is " + pw3.x0.t0(model.field_snsId) + ", isSame is " + z16, null);
        this.H = model;
        zx3.c cVar = model.getAdXml().adSocialInfo;
        this.F = cVar;
        this.G = cVar != null ? cVar.f447927n : null;
        I(8);
        AdSocialAttitudeView adSocialAttitudeView = this.f272746s;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.setTag(this.f272744q);
        }
        AdSocialAttitudeView adSocialAttitudeView2 = this.f272746s;
        if (adSocialAttitudeView2 != null) {
            adSocialAttitudeView2.setOnCommentClickListener(this.f272743p);
        }
        SnsMethodCalculate.markStartTimeMs("adjustCornerUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("getMCheerContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        oh5.g gVar = this.f272748u;
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCheerContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        if (linearLayout != null) {
            linearLayout.setClipToOutline(true);
        }
        SnsMethodCalculate.markStartTimeMs("getMCheerContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        LinearLayout linearLayout2 = (LinearLayout) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCheerContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        if (linearLayout2 != null) {
            linearLayout2.setOutlineProvider(new y45.r1(bv3.d0.a(4)));
        }
        SnsMethodCalculate.markStartTimeMs("getMCommentContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        oh5.g gVar2 = this.f272749v;
        LinearLayout linearLayout3 = (LinearLayout) ((oh5.n) gVar2).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCommentContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        if (linearLayout3 != null) {
            linearLayout3.setClipToOutline(true);
        }
        SnsMethodCalculate.markStartTimeMs("getMCommentContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        LinearLayout linearLayout4 = (LinearLayout) ((oh5.n) gVar2).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCommentContainer", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        if (linearLayout4 != null) {
            linearLayout4.setOutlineProvider(new y45.r1(bv3.d0.a(4)));
        }
        SnsMethodCalculate.markEndTimeMs("adjustCornerUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        AdSocialAttitudeView adSocialAttitudeView3 = this.f272746s;
        boolean z17 = false;
        if (adSocialAttitudeView3 != null) {
            mt3.a1 a1Var = this.f272742o;
            int i16 = a1Var != null ? a1Var.f306594j : 0;
            SnsMethodCalculate.markStartTimeMs("getMParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.C).getValue();
            SnsMethodCalculate.markEndTimeMs("getMParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            SnsMethodCalculate.markStartTimeMs("getMAdSocialLeftView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            LinearLayout linearLayout5 = (LinearLayout) ((oh5.n) this.D).getValue();
            SnsMethodCalculate.markEndTimeMs("getMAdSocialLeftView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            SnsMethodCalculate.markStartTimeMs("getMNextLineParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            LinearLayout linearLayout6 = (LinearLayout) ((oh5.n) this.E).getValue();
            SnsMethodCalculate.markEndTimeMs("getMNextLineParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            adSocialAttitudeView3.n(model, i16, viewGroup, linearLayout5, linearLayout6);
        }
        AdSocialAttitudeView adSocialAttitudeView4 = this.f272746s;
        if (adSocialAttitudeView4 != null) {
            zx3.a aVar = this.G;
            if (aVar != null) {
                SnsMethodCalculate.markStartTimeMs("getSupportDoubleClick", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
                z17 = aVar.f447903h;
                SnsMethodCalculate.markEndTimeMs("getSupportDoubleClick", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
            }
            adSocialAttitudeView4.y(z17);
        }
        if (model.getLikeFlag() == 1) {
            q4.f272976d.a(bv3.d0.c(model), Boolean.TRUE);
        } else {
            q4.f272976d.a(bv3.d0.c(model), Boolean.FALSE);
        }
        SnsMethodCalculate.markStartTimeMs("initUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("initCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        kotlinx.coroutines.x0 x0VarH = h();
        kotlinx.coroutines.q0 q0Var = R;
        if (x0VarH != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarH, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h.plus(q0Var), null, new x4(this, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("initCheerNormalIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("initLikedIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        kotlinx.coroutines.x0 x0VarH2 = h();
        if (x0VarH2 != null) {
            kotlinx.coroutines.l.d(x0VarH2, q0Var, null, new y4(this, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("initLikedIcon", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        kotlinx.coroutines.x0 x0VarH3 = h();
        if (x0VarH3 != null) {
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarH3, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h.plus(q0Var), null, new z4(this, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("getMCheerTv", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        AppCompatTextView appCompatTextView = (AppCompatTextView) ((oh5.n) this.f272753z).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCheerTv", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        oj.o0(appCompatTextView != null ? appCompatTextView.getPaint() : null, 0.8f);
        SnsMethodCalculate.markStartTimeMs("getMCommentTv", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ((oh5.n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getMCommentTv", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        oj.o0(appCompatTextView2 != null ? appCompatTextView2.getPaint() : null, 0.8f);
        SnsMethodCalculate.markEndTimeMs("initUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("setAttitudeViewUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        kotlinx.coroutines.x0 x0VarH4 = h();
        if (x0VarH4 != null) {
            kotlinx.coroutines.o0 o0Var3 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarH4, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h.plus(q0Var), null, new t5(model, this, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("setAttitudeViewUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("handleInteractType", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        kotlinx.coroutines.x0 x0VarH5 = h();
        if (x0VarH5 != null) {
            kotlinx.coroutines.o0 o0Var4 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarH5, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h.plus(q0Var), null, new w4(model, this, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("handleInteractType", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void q(Object obj) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        super.q(snsInfo);
        AdSocialAttitudeView adSocialAttitudeView = this.f272746s;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.setPendingFillItem(true);
        }
        AdSocialAttitudeView adSocialAttitudeView2 = this.f272746s;
        if (adSocialAttitudeView2 != null) {
            mt3.a1 a1Var = this.f272742o;
            int i16 = a1Var != null ? a1Var.f306594j : 0;
            SnsMethodCalculate.markStartTimeMs("getMParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.C).getValue();
            SnsMethodCalculate.markEndTimeMs("getMParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            SnsMethodCalculate.markStartTimeMs("getMAdSocialLeftView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.D).getValue();
            SnsMethodCalculate.markEndTimeMs("getMAdSocialLeftView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            SnsMethodCalculate.markStartTimeMs("getMNextLineParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            LinearLayout linearLayout2 = (LinearLayout) ((oh5.n) this.E).getValue();
            SnsMethodCalculate.markEndTimeMs("getMNextLineParentViewGroup", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            adSocialAttitudeView2.n(snsInfo, i16, viewGroup, linearLayout, linearLayout2);
        }
        SnsMethodCalculate.markEndTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        super.u((SnsInfo) obj);
        com.tencent.mm.sdk.platformtools.m2.j(j(), "resetComponentState", null);
        AdSocialAttitudeView adSocialAttitudeView = this.f272746s;
        if (adSocialAttitudeView != null) {
            adSocialAttitudeView.setOnShowAttitudeListener(null);
        }
        AdSocialAttitudeView adSocialAttitudeView2 = this.f272746s;
        if (adSocialAttitudeView2 != null) {
            adSocialAttitudeView2.setOnCancelAttractAnimationListener(null);
        }
        AdSocialAttitudeView adSocialAttitudeView3 = this.f272746s;
        if (adSocialAttitudeView3 != null) {
            adSocialAttitudeView3.setPendingFillItem(false);
        }
        AdSocialAttitudeView adSocialAttitudeView4 = this.f272746s;
        if (adSocialAttitudeView4 != null) {
            adSocialAttitudeView4.y(false);
        }
        ((kotlinx.coroutines.flow.g3) this.f272741J).i(Boolean.FALSE);
        I(0);
        J();
        this.K = false;
        this.L = false;
        this.M = false;
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
    }
}
