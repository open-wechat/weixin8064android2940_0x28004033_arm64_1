package wu3;

import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.q84;

/* loaded from: classes4.dex */
public final class v0 extends bv3.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f417517a;

    /* renamed from: b, reason: collision with root package name */
    public SnsInfo f417518b;

    /* renamed from: c, reason: collision with root package name */
    public String f417519c = "";

    /* renamed from: d, reason: collision with root package name */
    public final Set f417520d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f417521e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public int f417522f;

    /* renamed from: g, reason: collision with root package name */
    public int f417523g;

    /* renamed from: h, reason: collision with root package name */
    public u0 f417524h;

    public v0(int i16) {
        this.f417517a = i16;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) throws JSONException {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("snsid", this.f417519c);
            } catch (JSONException e16) {
                m2.e("AdLookbookStatistic", "fillBaseJsonObject exp=" + e16, null);
            }
        }
        String str = "";
        if (jSONObject != null) {
            SnsInfo snsInfo = this.f417518b;
            String uxinfo = snsInfo != null ? snsInfo.getUxinfo() : null;
            if (uxinfo == null) {
                uxinfo = "";
            }
            jSONObject.putOpt("uxinfo", uxinfo);
        }
        if (jSONObject != null) {
            SnsInfo snsInfo2 = this.f417518b;
            String str2 = (snsInfo2 == null || (adXml = snsInfo2.getAdXml()) == null) ? null : adXml.adExtInfo;
            if (str2 != null) {
                str = str2;
            }
            jSONObject.putOpt("adExtInfo", str);
        }
        int i16 = this.f417517a == 0 ? 1 : 2;
        if (jSONObject != null) {
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i16));
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) throws JSONException {
        int i16;
        int iB;
        q84 q84VarB;
        int i17;
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        SnsInfo snsInfo = this.f417518b;
        boolean z16 = true;
        if (!(snsInfo != null && snsInfo.isLookbookCardAd())) {
            m2.e("AdLookbookStatistic", "getReportStr, not lookbookAd, snsId=" + this.f417519c, null);
            SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            return;
        }
        if (jSONObject != null) {
            try {
                jSONObject.put("scrollCount", this.f417522f);
            } catch (JSONException e16) {
                m2.e("AdLookbookStatistic", "fillExtJsonObject exp=" + e16, null);
                pw3.p.c("AdLookbookStatistic, fillExtJsonObject exp", e16);
            }
        }
        if (jSONObject != null) {
            jSONObject.put("slideCount", this.f417523g);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f417521e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            u0 u0Var = (u0) entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            q qVarE = e(iIntValue);
            if ((qVarE == null || qVarE.c() != z16) ? false : z16) {
                SnsMethodCalculate.markStartTimeMs("getMEDIA_TYPE_SIGHT", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getMEDIA_TYPE_SIGHT$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
                SnsMethodCalculate.markEndTimeMs("access$getMEDIA_TYPE_SIGHT$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
                SnsMethodCalculate.markEndTimeMs("getMEDIA_TYPE_SIGHT", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
                i16 = 2;
            } else {
                SnsMethodCalculate.markStartTimeMs("getMEDIA_TYPE_IMAGE", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getMEDIA_TYPE_IMAGE$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
                SnsMethodCalculate.markEndTimeMs("access$getMEDIA_TYPE_IMAGE$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
                SnsMethodCalculate.markEndTimeMs("getMEDIA_TYPE_IMAGE", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
                i16 = 1;
            }
            jSONObject2.put(oa.b.INDEX, iIntValue);
            jSONObject2.put("mediaType", i16);
            Iterator it5 = it;
            jSONObject2.put(gl.m.COL_EXPOSURECOUNT, u0Var.c());
            jSONObject2.put("clickCount", u0Var.a());
            SnsMethodCalculate.markStartTimeMs("getMEDIA_TYPE_SIGHT", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getMEDIA_TYPE_SIGHT$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
            SnsMethodCalculate.markEndTimeMs("access$getMEDIA_TYPE_SIGHT$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
            SnsMethodCalculate.markEndTimeMs("getMEDIA_TYPE_SIGHT", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
            if (i16 == 2) {
                if (u0Var.b() > 0) {
                    iB = u0Var.b();
                } else {
                    q qVarE2 = e(iIntValue);
                    iB = (int) (((qVarE2 == null || (q84VarB = qVarE2.b()) == null) ? 0.0f : q84VarB.R) * 1000);
                }
                if (u0Var.d() <= 0 || iB <= 0) {
                    SnsMethodCalculate.markStartTimeMs("getMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                    i17 = u0Var.f417511d;
                    SnsMethodCalculate.markEndTimeMs("getMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                } else {
                    i17 = iB;
                }
                int iG = u0Var.g() + u0Var.e();
                u0Var.g();
                u0Var.e();
                u0Var.h(0);
                jSONObject2.put("playCount", u0Var.f());
                jSONObject2.put("finishPlayCount", u0Var.d());
                jSONObject2.put("playTotalTime", iG);
                jSONObject2.put("maxPlayTime", i17);
                jSONObject2.put("videoTotalTime", iB);
            }
            jSONArray.put(jSONObject2);
            it = it5;
            z16 = true;
        }
        if (jSONObject != null) {
            jSONObject.put("reportItemList", jSONArray);
        }
        u0 u0Var2 = this.f417524h;
        if (u0Var2 != null && jSONObject != null) {
            jSONObject.put("brandNewItem", g(u0Var2));
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("clearStatisticData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        m2.j("AdLookbookStatistic", "clearStatisticData", null);
        this.f417522f = 0;
        this.f417523g = 0;
        this.f417521e.clear();
        this.f417520d.clear();
        this.f417524h = null;
        SnsMethodCalculate.markEndTimeMs("clearStatisticData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
    }

    public final u0 d(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        if (f(i16)) {
            HashMap map = this.f417521e;
            u0 u0Var = (u0) map.get(Integer.valueOf(i16));
            if (u0Var == null) {
                u0Var = new u0();
                map.put(Integer.valueOf(i16), u0Var);
            }
            SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            return u0Var;
        }
        m2.e("AdLookbookStatistic", "!isValidPosition, return fake ItemData, pos=" + i16 + ", snsId=" + this.f417519c, null);
        u0 u0Var2 = new u0();
        SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        return u0Var2;
    }

    public final q e(int i16) {
        SnsInfo snsInfo;
        ADXml adXml;
        m mVar;
        SnsMethodCalculate.markStartTimeMs("getLookbookItem", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        q qVar = (!f(i16) || (snsInfo = this.f417518b) == null || (adXml = snsInfo.getAdXml()) == null || (mVar = adXml.adLookbookInfo) == null) ? null : (q) mVar.c().get(i16);
        if (qVar == null) {
            m2.e("AdLookbookStatistic", "getLookbookItemData err, pos=" + i16 + ", snsId=" + this.f417519c, null);
        }
        SnsMethodCalculate.markEndTimeMs("getLookbookItem", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        return qVar;
    }

    public final boolean f(int i16) {
        ADXml adXml;
        m mVar;
        SnsMethodCalculate.markStartTimeMs("isValidPosition", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        SnsInfo snsInfo = this.f417518b;
        List listC = null;
        if (!(snsInfo != null && snsInfo.isLookbookCardAd())) {
            m2.e("AdLookbookStatistic", "!isValidPosition, pos=" + i16 + ", snsId=" + this.f417519c, null);
            SnsMethodCalculate.markEndTimeMs("isValidPosition", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            return false;
        }
        SnsInfo snsInfo2 = this.f417518b;
        if (snsInfo2 != null && (adXml = snsInfo2.getAdXml()) != null && (mVar = adXml.adLookbookInfo) != null) {
            listC = mVar.c();
        }
        boolean z16 = listC != null && i16 >= 0 && i16 < listC.size();
        SnsMethodCalculate.markEndTimeMs("isValidPosition", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        return z16;
    }

    public final JSONObject g(u0 u0Var) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeSplashCardDataJson", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(oa.b.INDEX, 0);
        SnsMethodCalculate.markStartTimeMs("getMEDIA_TYPE_SIGHT", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getMEDIA_TYPE_SIGHT$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        SnsMethodCalculate.markEndTimeMs("access$getMEDIA_TYPE_SIGHT$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
        SnsMethodCalculate.markEndTimeMs("getMEDIA_TYPE_SIGHT", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem$Companion");
        jSONObject.put("mediaType", 2);
        jSONObject.put(gl.m.COL_EXPOSURECOUNT, u0Var.c());
        jSONObject.put("clickCount", u0Var.a());
        jSONObject.put("playCount", u0Var.f());
        jSONObject.put("finishPlayCount", u0Var.d());
        jSONObject.put("playTotalTime", u0Var.g());
        SnsMethodCalculate.markStartTimeMs("getMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
        int i16 = u0Var.f417511d;
        SnsMethodCalculate.markEndTimeMs("getMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
        jSONObject.put("maxPlayTime", i16);
        jSONObject.put("videoTotalTime", u0Var.b());
        SnsMethodCalculate.markEndTimeMs("makeSplashCardDataJson", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        return jSONObject;
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        return "sns_ad_lookbook_report";
    }

    public final void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        if (f(i16)) {
            u0 u0VarD = d(i16);
            int iC = u0VarD.c() + 1;
            SnsMethodCalculate.markStartTimeMs("setExposureCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            u0VarD.f417514g = iC;
            SnsMethodCalculate.markEndTimeMs("setExposureCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            m2.j("AdLookbookStatistic", "onItemExposure, pos=" + i16 + ", total=" + d(i16).c(), null);
        } else {
            m2.e("AdLookbookStatistic", "onItemExposure, invalid pos=" + i16 + ", total=" + d(i16).c(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onItemExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
    }

    public final void i(int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemVisibleCheck", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        Set set = this.f417520d;
        if (!set.contains(Integer.valueOf(i16))) {
            h(i16);
            set.add(Integer.valueOf(i16));
        }
        SnsMethodCalculate.markEndTimeMs("onItemVisibleCheck", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
    }

    @Override // bv3.s0, bv3.r0
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        String strJ = super.j();
        kotlin.jvm.internal.o.d(strJ);
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        return strJ;
    }
}
