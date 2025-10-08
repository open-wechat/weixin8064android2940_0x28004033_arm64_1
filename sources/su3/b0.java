package su3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b0 extends bv3.s0 {

    /* renamed from: b */
    public String f359051b;

    /* renamed from: c */
    public String f359052c;

    /* renamed from: d */
    public String f359053d;

    /* renamed from: e */
    public final int f359054e;

    /* renamed from: f */
    public int f359055f;

    /* renamed from: g */
    public int f359056g;

    /* renamed from: h */
    public int f359057h;

    /* renamed from: a */
    public final List f359050a = new ArrayList();

    /* renamed from: i */
    public int f359058i = -1;

    public b0(int i16) {
        this.f359054e = i16;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        try {
            jSONObject.putOpt("snsid", this.f359051b);
            jSONObject.putOpt("uxinfo", this.f359052c);
            jSONObject.putOpt("adExtInfo", this.f359053d);
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f359054e));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.putOpt("reportItemList", jSONArray);
            c(jSONArray);
            jSONObject.put("sliderCardStyle", this.f359056g);
            jSONObject.put("slideJumpCount", this.f359057h);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
    }

    public final void c(JSONArray jSONArray) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        List list = this.f359050a;
        if (bv3.b0.b(list)) {
            SnsMethodCalculate.markEndTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            a0 a0Var = (a0) it.next();
            if (a0Var != null) {
                SnsMethodCalculate.markStartTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData$ItemData");
                try {
                    jSONObject = new JSONObject();
                    jSONObject.putOpt(oa.b.INDEX, Integer.valueOf(a0Var.f359030a));
                    jSONObject.putOpt("mediaType", Integer.valueOf(a0Var.f359031b));
                    jSONObject.putOpt("hasBorder", Integer.valueOf(a0Var.f359042m));
                    jSONObject.putOpt(gl.m.COL_EXPOSURECOUNT, Integer.valueOf(a0Var.f359032c));
                    jSONObject.putOpt("autoSlideInCount", Integer.valueOf(a0Var.f359033d));
                    jSONObject.putOpt("clickCount", Integer.valueOf(a0Var.f359034e));
                    jSONObject.putOpt("btnClickCount", Integer.valueOf(a0Var.f359035f));
                    jSONObject.putOpt("productClickCount", Integer.valueOf(a0Var.f359043n));
                    jSONObject.putOpt("playCount", Integer.valueOf(a0Var.f359036g));
                    jSONObject.putOpt("finishPlayCount", Integer.valueOf(a0Var.f359037h));
                    jSONObject.putOpt("playTotalTime", Integer.valueOf(a0Var.f359038i + a0Var.f359041l));
                    jSONObject.putOpt("maxPlayTime", Integer.valueOf(a0Var.f359037h > 0 ? a0Var.f359040k : a0Var.f359039j));
                    jSONObject.putOpt("videoTotalTime", Integer.valueOf(a0Var.f359040k));
                    SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData$ItemData");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData$ItemData");
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONArray.put(jSONObject);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
    }

    public a0 d(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        int i17 = this.f359055f;
        if (i17 <= 4) {
            i16 %= i17;
        }
        SnsMethodCalculate.markStartTimeMs("isIdxValid", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        List list = this.f359050a;
        boolean z16 = i16 >= 0 && i16 < ((ArrayList) list).size();
        SnsMethodCalculate.markEndTimeMs("isIdxValid", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            return null;
        }
        a0 a0Var = (a0) ((ArrayList) list).get(i16);
        SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        return a0Var;
    }

    public void e(SnsInfo snsInfo, int i16, uq3.x0 x0Var) {
        List<uq3.u0> list;
        SnsMethodCalculate.markStartTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        if (snsInfo == null) {
            m2.j("SlideFullCardAdChannelData", "the sns info is null!", null);
            SnsMethodCalculate.markEndTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            return;
        }
        String strV = pw3.x0.V(snsInfo);
        if (!TextUtils.isEmpty(this.f359051b) && this.f359051b.equals(strV)) {
            m2.j("SlideFullCardAdChannelData", "the new sns id is same as the old one!", null);
            SnsMethodCalculate.markEndTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        boolean z16 = x8.f182599a;
        if (strV == null) {
            strV = "";
        }
        this.f359051b = strV;
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        if (snsInfo.getAdInfo(i16) != null) {
            String uxinfo = snsInfo.getUxinfo();
            SnsMethodCalculate.markStartTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            if (uxinfo == null) {
                uxinfo = "";
            }
            this.f359052c = uxinfo;
            SnsMethodCalculate.markEndTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        }
        String str = snsInfo.getAdXml().adExtInfo;
        SnsMethodCalculate.markStartTimeMs("setAdExtInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        this.f359053d = str != null ? str : "";
        SnsMethodCalculate.markEndTimeMs("setAdExtInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        List list2 = this.f359050a;
        ((ArrayList) list2).clear();
        if (x0Var != null && (list = x0Var.resInfoList) != null) {
            int size = list.size();
            this.f359055f = x0Var.f375053a;
            for (int i17 = 0; i17 < size; i17++) {
                int i18 = this.f359055f;
                if (i18 <= 4 && i17 == i18) {
                    break;
                }
                uq3.u0 u0Var = x0Var.resInfoList.get(i17);
                a0 a0Var = new a0();
                a0Var.f359030a = i17;
                ((ArrayList) list2).add(a0Var);
                if (u0Var != null) {
                    a0Var.f359031b = u0Var.a() ? 2 : 1;
                    a0Var.f359042m = 0;
                    if (!x8.K0(u0Var.frontBorderImage) || !x8.K0(u0Var.backBorderImage)) {
                        a0Var.f359042m = 1;
                    }
                }
            }
        }
        if (x0Var == null || x0Var.overSlideJumpInfo == null) {
            this.f359056g = 0;
        } else {
            this.f359056g = 1;
        }
        SnsMethodCalculate.markEndTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
    }

    public void f(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("updateItemDataVideoTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        a0 a0VarD = d(i16);
        if (a0VarD != null) {
            a0VarD.f359040k = i17;
            a0VarD.f359038i += a0VarD.f359041l;
            a0VarD.f359041l = 0;
        }
        SnsMethodCalculate.markEndTimeMs("updateItemDataVideoTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        return "sns_ad_slider_card_report";
    }

    @Override // bv3.s0, bv3.r0
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        String strJ = super.j();
        List list = this.f359050a;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        this.f359051b = "";
        this.f359057h = 0;
        this.f359056g = 0;
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        return strJ;
    }
}
