package wz3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.q84;

/* loaded from: classes4.dex */
public final class v0 extends b {

    /* renamed from: s */
    public static final a0 f418544s = new a0(null);

    /* renamed from: m */
    public boolean f418545m;

    /* renamed from: n */
    public boolean f418546n;

    /* renamed from: o */
    public boolean f418547o;

    /* renamed from: p */
    public int f418548p;

    /* renamed from: q */
    public int f418549q;

    /* renamed from: r */
    public boolean f418550r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var, w0 w0Var, x0 x0Var2, kotlinx.coroutines.x0 x0Var3, h2 restartPlayFlow, h2 playCommandFlow, SnsInfo snsInfo, di5.q setClickArea, com.tencent.mm.plugin.sns.storage.w0 w0Var2, q84 q84Var, mt3.a1 a1Var, Object obj) {
        int i16;
        super(x0Var, w0Var, x0Var2, x0Var3, restartPlayFlow, playCommandFlow, snsInfo, setClickArea, w0Var2, q84Var, a1Var, obj);
        kotlin.jvm.internal.o.g(restartPlayFlow, "restartPlayFlow");
        kotlin.jvm.internal.o.g(playCommandFlow, "playCommandFlow");
        kotlin.jvm.internal.o.g(setClickArea, "setClickArea");
        boolean z16 = obj instanceof b0;
        b0 b0Var = z16 ? (b0) obj : null;
        int i17 = 0;
        if (b0Var != null) {
            SnsMethodCalculate.markStartTimeMs("getVideoPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$PlayReportInfo");
            SnsMethodCalculate.markEndTimeMs("getVideoPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$PlayReportInfo");
            i16 = (int) b0Var.f418302a;
        } else {
            i16 = 0;
        }
        this.f418548p = i16;
        b0 b0Var2 = z16 ? (b0) obj : null;
        if (b0Var2 != null) {
            SnsMethodCalculate.markStartTimeMs("getVideoPlayCount", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$PlayReportInfo");
            SnsMethodCalculate.markEndTimeMs("getVideoPlayCount", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$PlayReportInfo");
            i17 = b0Var2.f418303b;
        }
        this.f418549q = i17;
    }

    public static final /* synthetic */ int m(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getVideoPlayTotalTimeMs$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        int i16 = v0Var.f418548p;
        SnsMethodCalculate.markEndTimeMs("access$getVideoPlayTotalTimeMs$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        return i16;
    }

    public static final /* synthetic */ boolean n(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$isFirstPlayed$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        boolean z16 = v0Var.f418545m;
        SnsMethodCalculate.markEndTimeMs("access$isFirstPlayed$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        return z16;
    }

    public static final /* synthetic */ void o(v0 v0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setVideoPlayTotalTimeMs$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        v0Var.f418548p = i16;
        SnsMethodCalculate.markEndTimeMs("access$setVideoPlayTotalTimeMs$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
    }

    public static final q2 p(kotlinx.coroutines.x0 x0Var, v0 v0Var, kotlin.jvm.internal.e0 e0Var, float f16, h2 h2Var) {
        SnsMethodCalculate.markStartTimeMs("access$startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        SnsMethodCalculate.markStartTimeMs("startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        q2 q2VarD = kotlinx.coroutines.l.d(x0Var, null, null, new i0(v0Var, e0Var, f16, h2Var, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$startProcessCommandFlow$reseekBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        return q2VarD;
    }

    @Override // wz3.b
    public void a(com.tencent.mm.plugin.sns.storage.w0 w0Var) {
        com.tencent.mm.plugin.sns.storage.j1 j1VarB;
        SnsMethodCalculate.markStartTimeMs("addCurrentVideoTotalTimes", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        if (this.f418547o) {
            if (this.f418545m) {
                Number numberValueOf = (w0Var == null || (j1VarB = w0Var.b()) == null) ? 0 : Float.valueOf(j1VarB.a());
                int i16 = this.f418548p;
                x0 x0VarF = f();
                this.f418548p = i16 + (((int) (x0VarF != null ? x0VarF.getCurrentPosInMills() : 0L)) - numberValueOf.intValue());
            } else {
                int i17 = this.f418548p;
                x0 x0VarF2 = f();
                this.f418548p = i17 + ((int) (x0VarF2 != null ? x0VarF2.getCurrentPosInMills() : 0L));
            }
        }
        SnsMethodCalculate.markEndTimeMs("addCurrentVideoTotalTimes", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
    }

    @Override // wz3.b
    public void j() {
        SnsMethodCalculate.markStartTimeMs("onClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        this.f418545m = false;
        this.f418546n = false;
        this.f418547o = false;
        b0 b0Var = new b0(this.f418548p, this.f418549q);
        SnsMethodCalculate.markStartTimeMs("setStoredData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        this.f418301l = b0Var;
        SnsMethodCalculate.markEndTimeMs("setStoredData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("onClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
    }

    @Override // wz3.b
    public void k(SnsInfo snsInfo) throws JSONException {
        com.tencent.mm.plugin.sns.storage.b0 b0Var;
        com.tencent.mm.plugin.sns.storage.z zVarB;
        com.tencent.mm.plugin.sns.storage.w0 w0VarA;
        float durationMs;
        SnsMethodCalculate.markStartTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
            return;
        }
        try {
            b0Var = snsInfo.getAdXml().adBreakFrameInfo;
        } catch (Exception e16) {
            m2.e("CycleScheduleVideoController", "sns_ad_break_frame_report, exp=" + e16, null);
        }
        if (b0Var != null && (zVarB = b0Var.b()) != null) {
            com.tencent.mm.plugin.sns.storage.b0 b0Var2 = snsInfo.getAdXml().adBreakFrameInfo;
            if (b0Var2 != null && (w0VarA = b0Var2.a()) != null) {
                SnsMethodCalculate.markStartTimeMs("getCurrentBreakVideoMedia", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
                SnsMethodCalculate.markEndTimeMs("getCurrentBreakVideoMedia", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
                q84 q84Var = this.f418299j;
                if (q84Var == null) {
                    SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
                    return;
                }
                a(w0VarA);
                float fA = w0VarA.b().a();
                float f16 = q84Var.R;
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
                float fMin = f17 > 0.0f ? Math.min(f17, durationMs) : durationMs;
                mt3.a1 a1VarH = h();
                int i16 = 0;
                int i17 = (a1VarH != null ? a1VarH.f306594j : 0) == 0 ? 1 : 2;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("snsid", pw3.x0.t0(snsInfo.field_snsId));
                jSONObject.put("uxinfo", snsInfo.getUxinfo());
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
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
                jSONObject2.put("loopStartTime", Float.valueOf(fA));
                jSONObject2.put("loopEndTime", Float.valueOf(fMin));
                int i18 = this.f418548p;
                if (i18 >= 0) {
                    i16 = i18;
                }
                jSONObject2.put("videoPlayTotalTime", i16);
                jSONObject2.put("videoPlayCount", this.f418549q);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                pw3.l0.a("sns_ad_break_frame_report", string);
                SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
                return;
            }
            SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("reportBreakFrameInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
    }

    @Override // wz3.b
    public void l() {
        ADXml adXml;
        com.tencent.mm.plugin.sns.storage.b0 b0Var;
        com.tencent.mm.plugin.sns.storage.z zVarB;
        ADXml adXml2;
        com.tencent.mm.plugin.sns.storage.b0 b0Var2;
        ADXml adXml3;
        com.tencent.mm.plugin.sns.storage.b0 b0Var3;
        com.tencent.mm.plugin.sns.storage.w0 w0VarA;
        SnsMethodCalculate.markStartTimeMs("startProcessCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        SnsInfo snsInfoI = i();
        com.tencent.mm.plugin.sns.storage.j1 j1VarB = (snsInfoI == null || (adXml3 = snsInfoI.getAdXml()) == null || (b0Var3 = adXml3.adBreakFrameInfo) == null || (w0VarA = b0Var3.a()) == null) ? null : w0VarA.b();
        SnsInfo snsInfoI2 = i();
        com.tencent.mm.plugin.sns.storage.z zVarB2 = (snsInfoI2 == null || (adXml2 = snsInfoI2.getAdXml()) == null || (b0Var2 = adXml2.adBreakFrameInfo) == null) ? null : b0Var2.b();
        SnsInfo snsInfoI3 = i();
        AdClickActionInfo adClickActionInfoA = (snsInfoI3 == null || (adXml = snsInfoI3.getAdXml()) == null || (b0Var = adXml.adBreakFrameInfo) == null || (zVarB = b0Var.b()) == null) ? null : zVarB.a();
        float f16 = 0.0f;
        float fA = j1VarB != null ? j1VarB.a() : 0.0f;
        kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
        if (j1VarB != null) {
            SnsMethodCalculate.markStartTimeMs("getStartOffset", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
            SnsMethodCalculate.markEndTimeMs("getStartOffset", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
            f16 = j1VarB.f156297b;
        }
        h2 h2VarB = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.x0 x0VarE = e();
        if (x0VarE != null) {
            kotlinx.coroutines.l.d(x0VarE, null, null, new k0(this, fA, null), 3, null);
        }
        kotlinx.coroutines.x0 x0VarE2 = e();
        if (x0VarE2 != null) {
            kotlinx.coroutines.l.d(x0VarE2, null, null, new u0(this, h2VarB, fA, h0Var, e0Var, null), 3, null);
        }
        kotlinx.coroutines.x0 x0VarE3 = e();
        if (x0VarE3 != null) {
            kotlinx.coroutines.l.d(x0VarE3, null, null, new g0(this, zVarB2, adClickActionInfoA, h0Var, j1VarB, e0Var, f16, fA, h2VarB, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("startProcessCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
    }
}
