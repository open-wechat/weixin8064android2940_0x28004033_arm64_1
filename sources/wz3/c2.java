package wz3;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.q84;

/* loaded from: classes4.dex */
public final class c2 extends b {

    /* renamed from: w */
    public static final y0 f418335w = new y0(null);

    /* renamed from: m */
    public final vu3.d f418336m;

    /* renamed from: n */
    public long f418337n;

    /* renamed from: o */
    public boolean f418338o;

    /* renamed from: p */
    public int f418339p;

    /* renamed from: q */
    public int f418340q;

    /* renamed from: r */
    public boolean f418341r;

    /* renamed from: s */
    public long f418342s;

    /* renamed from: t */
    public int f418343t;

    /* renamed from: u */
    public ImageView f418344u;

    /* renamed from: v */
    public AdAppCompatTextView f418345v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(x0 x0Var, w0 w0Var, x0 x0Var2, kotlinx.coroutines.x0 x0Var3, h2 restartPlayFlow, h2 playCommandFlow, SnsInfo snsInfo, di5.q setClickArea, com.tencent.mm.plugin.sns.storage.w0 w0Var2, q84 q84Var, mt3.a1 a1Var, vu3.d dVar, Object obj) {
        long j16;
        super(x0Var, w0Var, x0Var2, x0Var3, restartPlayFlow, playCommandFlow, snsInfo, setClickArea, w0Var2, q84Var, a1Var, obj);
        kotlin.jvm.internal.o.g(restartPlayFlow, "restartPlayFlow");
        kotlin.jvm.internal.o.g(playCommandFlow, "playCommandFlow");
        kotlin.jvm.internal.o.g(setClickArea, "setClickArea");
        this.f418336m = dVar;
        int i16 = 0;
        this.f418339p = 0;
        this.f418340q = 0;
        boolean z16 = obj instanceof z0;
        z0 z0Var = z16 ? (z0) obj : null;
        if (z0Var != null) {
            SnsMethodCalculate.markStartTimeMs("getVideoPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$IpInteractPlayReportInfo");
            SnsMethodCalculate.markEndTimeMs("getVideoPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$IpInteractPlayReportInfo");
            j16 = z0Var.f418563a;
        } else {
            j16 = 0;
        }
        this.f418342s = j16;
        z0 z0Var2 = z16 ? (z0) obj : null;
        if (z0Var2 != null) {
            SnsMethodCalculate.markStartTimeMs("getVideoPlayCount", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$IpInteractPlayReportInfo");
            SnsMethodCalculate.markEndTimeMs("getVideoPlayCount", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$IpInteractPlayReportInfo");
            i16 = z0Var2.f418564b;
        }
        this.f418343t = i16;
    }

    public static final /* synthetic */ int m(c2 c2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getCurrentState$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        int i16 = c2Var.f418339p;
        SnsMethodCalculate.markEndTimeMs("access$getCurrentState$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        return i16;
    }

    public static final /* synthetic */ ImageView n(c2 c2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getTagIconView$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        ImageView imageView = c2Var.f418344u;
        SnsMethodCalculate.markEndTimeMs("access$getTagIconView$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        return imageView;
    }

    public static final /* synthetic */ AdAppCompatTextView o(c2 c2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getTagTextView$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        AdAppCompatTextView adAppCompatTextView = c2Var.f418345v;
        SnsMethodCalculate.markEndTimeMs("access$getTagTextView$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        return adAppCompatTextView;
    }

    public static final /* synthetic */ void p(c2 c2Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setCurrentState$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        c2Var.f418339p = i16;
        SnsMethodCalculate.markEndTimeMs("access$setCurrentState$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
    }

    public static final q2 q(kotlinx.coroutines.x0 x0Var, c2 c2Var, com.tencent.mm.plugin.sns.storage.n1 n1Var, h2 h2Var) {
        SnsMethodCalculate.markStartTimeMs("access$startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markStartTimeMs("startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        q2 q2VarD = kotlinx.coroutines.l.d(x0Var, null, null, new f1(r(c2Var, n1Var), c2Var, c2Var.f418339p, h2Var, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        return q2VarD;
    }

    public static final com.tencent.mm.plugin.sns.storage.m1 r(c2 c2Var, com.tencent.mm.plugin.sns.storage.n1 n1Var) {
        com.tencent.mm.plugin.sns.storage.m1 m1VarA;
        SnsMethodCalculate.markStartTimeMs("startProcessCommandFlow$getPlayState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        int i16 = c2Var.f418339p;
        if (i16 == 4) {
            m1VarA = n1Var.b();
        } else if (i16 == 3) {
            n1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getCommentState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
            SnsMethodCalculate.markEndTimeMs("getCommentState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
            m1VarA = n1Var.f156344e;
        } else if (i16 == 2) {
            n1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getLikeState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
            SnsMethodCalculate.markEndTimeMs("getLikeState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
            m1VarA = n1Var.f156343d;
        } else {
            m1VarA = i16 == 0 ? n1Var.a() : n1Var.c();
        }
        SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow$getPlayState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        return m1VarA;
    }

    @Override // wz3.b
    public void a(com.tencent.mm.plugin.sns.storage.w0 w0Var) {
        SnsMethodCalculate.markStartTimeMs("addCurrentVideoTotalTimes", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SystemClock.elapsedRealtime();
        if (this.f418337n > 0) {
            this.f418342s += SystemClock.elapsedRealtime() - this.f418337n;
        }
        if (this.f418338o) {
            this.f418337n = SystemClock.elapsedRealtime();
        } else {
            this.f418337n = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("addCurrentVideoTotalTimes", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
    }

    @Override // wz3.b
    public void j() {
        View view;
        SnsMethodCalculate.markStartTimeMs("onClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        ImageView imageView = this.f418344u;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            rj.j jVar = bv3.m.f18311a;
            SnsMethodCalculate.markStartTimeMs("resetLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            imageView.setTag(R.id.n1z, "");
            SnsMethodCalculate.markEndTimeMs("resetLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        }
        AdAppCompatTextView adAppCompatTextView = this.f418345v;
        if (adAppCompatTextView != null) {
            adAppCompatTextView.setText("");
        }
        vu3.d dVar = this.f418336m;
        if (dVar != null && (view = dVar.P) != null) {
            view.setOnClickListener(null);
        }
        z0 z0Var = new z0(this.f418342s, this.f418343t);
        SnsMethodCalculate.markStartTimeMs("setStoredData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        this.f418301l = z0Var;
        SnsMethodCalculate.markEndTimeMs("setStoredData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("onClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
    }

    @Override // wz3.b
    public void k(SnsInfo snsInfo) throws JSONException {
        com.tencent.mm.plugin.sns.storage.b0 b0Var;
        com.tencent.mm.plugin.sns.storage.z zVarB;
        com.tencent.mm.plugin.sns.storage.w0 w0VarA;
        float durationMs;
        SnsMethodCalculate.markStartTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
            return;
        }
        try {
            b0Var = snsInfo.getAdXml().adBreakFrameInfo;
        } catch (Exception e16) {
            m2.e("IpInteractScheduleVideoController", "sns_ad_ip_interact_report, exp=" + e16, null);
        }
        if (b0Var != null && (zVarB = b0Var.b()) != null) {
            com.tencent.mm.plugin.sns.storage.b0 b0Var2 = snsInfo.getAdXml().adBreakFrameInfo;
            if (b0Var2 != null && (w0VarA = b0Var2.a()) != null) {
                SnsMethodCalculate.markStartTimeMs("getCurrentBreakVideoMedia", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
                SnsMethodCalculate.markEndTimeMs("getCurrentBreakVideoMedia", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
                q84 q84Var = this.f418299j;
                if (q84Var == null) {
                    SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                    return;
                }
                a(w0VarA);
                w0VarA.b().a();
                float f16 = q84Var.R;
                long j16 = 0;
                if (f16 > 0.0f) {
                    durationMs = f16 * 1000.0f;
                } else {
                    x0 x0VarF = f();
                    durationMs = x0VarF != null ? x0VarF.getDurationMs() : 0L;
                }
                com.tencent.mm.plugin.sns.storage.j1 j1VarB = w0VarA.b();
                j1VarB.getClass();
                SnsMethodCalculate.markStartTimeMs("getLoopEndTime", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
                SnsMethodCalculate.markEndTimeMs("getLoopEndTime", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
                float f17 = j1VarB.f156299d;
                if (f17 > 0.0f) {
                    Math.min(f17, durationMs);
                }
                mt3.a1 a1VarH = h();
                int i16 = (a1VarH != null ? a1VarH.f306594j : 0) == 0 ? 1 : 2;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("snsid", pw3.x0.t0(snsInfo.field_snsId));
                jSONObject.put("uxinfo", snsInfo.getUxinfo());
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
                String str = snsInfo.getAdXml().adExtInfo;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("adExtInfo", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("extInfo", jSONObject2);
                jSONObject2.put("videoDuration", Float.valueOf(durationMs));
                com.tencent.mm.plugin.sns.storage.w0 w0VarD = d();
                jSONObject2.put("videoCompositeType", w0VarD != null ? w0VarD.c() : 0);
                SnsMethodCalculate.markStartTimeMs("getClickStartTime", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
                SnsMethodCalculate.markEndTimeMs("getClickStartTime", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
                jSONObject2.put("clickAreaStartTime", Float.valueOf(zVarB.f156449e));
                long j17 = this.f418342s;
                if (j17 >= 0) {
                    j16 = j17;
                }
                jSONObject2.put("videoPlayTotalTime", j16);
                jSONObject2.put("videoSeekCount", this.f418343t + 1);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                pw3.l0.a("sns_ad_ip_interact_report", string);
                SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                return;
            }
            SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
    }

    @Override // wz3.b
    public void l() {
        com.tencent.mm.plugin.sns.storage.n1 n1VarB;
        String strA;
        String strB;
        View view;
        View view2;
        View view3;
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("startProcessCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsInfo snsInfoI = i();
        com.tencent.mm.plugin.sns.storage.b0 b0Var = (snsInfoI == null || (adXml = snsInfoI.getAdXml()) == null) ? null : adXml.adBreakFrameInfo;
        if (b0Var == null) {
            m2.e("IpInteractScheduleVideoController", "adBreakFrameInfo is null!", null);
            SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
            return;
        }
        com.tencent.mm.plugin.sns.storage.w0 w0VarA = b0Var.a();
        com.tencent.mm.plugin.sns.storage.j1 j1VarB = w0VarA != null ? w0VarA.b() : null;
        com.tencent.mm.plugin.sns.storage.z zVarB = b0Var.b();
        com.tencent.mm.plugin.sns.storage.z zVarB2 = b0Var.b();
        AdClickActionInfo adClickActionInfoA = zVarB2 != null ? zVarB2.a() : null;
        if (j1VarB == null || (n1VarB = j1VarB.b()) == null) {
            m2.e("IpInteractScheduleVideoController", "playStateInfo is null!", null);
            SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
            return;
        }
        vu3.d dVar = this.f418336m;
        this.f418344u = (dVar == null || (view3 = dVar.P) == null) ? null : (ImageView) view3.findViewById(R.id.n48);
        this.f418345v = (dVar == null || (view2 = dVar.P) == null) ? null : (AdAppCompatTextView) view2.findViewById(R.id.n4_);
        if (dVar != null && (view = dVar.P) != null) {
            view.setOnClickListener(new a1(this));
        }
        h2 h2VarB = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        t2 t2Var = (t2) ph5.n0.u0(n1VarB.a().a(), hi5.e.f262034d);
        String str = "";
        if (t2Var == null || (strA = t2Var.a()) == null) {
            strA = "";
        }
        bv3.m.a(strA, this.f418344u);
        AdAppCompatTextView adAppCompatTextView = this.f418345v;
        if (adAppCompatTextView != null) {
            if (t2Var != null && (strB = t2Var.b()) != null) {
                str = strB;
            }
            adAppCompatTextView.setText(str);
        }
        AdAppCompatTextView adAppCompatTextView2 = this.f418345v;
        if (adAppCompatTextView2 != null) {
            Context context = adAppCompatTextView2.getContext();
            SnsMethodCalculate.markStartTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
            int iRound = Math.round(is4.a.g(context) * 14);
            SnsMethodCalculate.markEndTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
            androidx.core.widget.a0.b(adAppCompatTextView2, 1, iRound, 1, 0);
        }
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.x0 x0VarE = e();
        if (x0VarE != null) {
            kotlinx.coroutines.l.d(x0VarE, null, null, new h1(this, n1VarB, null), 3, null);
        }
        kotlinx.coroutines.x0 x0VarE2 = e();
        if (x0VarE2 != null) {
            kotlinx.coroutines.l.d(x0VarE2, null, null, new a2(h2VarB, this, n1VarB, h0Var, j1VarB, h0Var2, t2Var, null), 3, null);
        }
        kotlinx.coroutines.x0 x0VarE3 = e();
        if (x0VarE3 != null) {
            kotlinx.coroutines.l.d(x0VarE3, null, null, new d1(this, zVarB, adClickActionInfoA, h0Var, n1VarB, h2VarB, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
    }
}
