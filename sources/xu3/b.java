package xu3;

import android.text.TextUtils;
import bv3.b0;
import bv3.s0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import pw3.x0;
import uq3.g0;
import uq3.h0;

/* loaded from: classes4.dex */
public class b extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f427697a;

    /* renamed from: b, reason: collision with root package name */
    public String f427698b;

    /* renamed from: c, reason: collision with root package name */
    public final int f427699c;

    /* renamed from: d, reason: collision with root package name */
    public int f427700d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final List f427701e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f427702f = -1;

    public b(int i16) {
        this.f427699c = i16;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        try {
            jSONObject.putOpt("snsid", this.f427697a);
            jSONObject.putOpt("uxinfo", this.f427698b);
            jSONObject.putOpt("adExtInfo", null);
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f427699c));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        try {
            jSONObject.putOpt("infoBarClickCount", Integer.valueOf(this.f427700d));
            JSONArray jSONArray = new JSONArray();
            jSONObject.putOpt("reportItemList", jSONArray);
            c(jSONArray);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
    }

    public final void c(JSONArray jSONArray) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        List list = this.f427701e;
        if (b0.b(list)) {
            SnsMethodCalculate.markEndTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                SnsMethodCalculate.markStartTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData$ItemData");
                try {
                    jSONObject = new JSONObject();
                    jSONObject.putOpt(oa.b.INDEX, Integer.valueOf(aVar.f427686a));
                    jSONObject.putOpt("mediaType", Integer.valueOf(aVar.f427687b));
                    String str = aVar.f427695j;
                    boolean z16 = x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.putOpt("finderType", str);
                    jSONObject.putOpt(m.COL_EXPOSURECOUNT, Integer.valueOf(aVar.f427688c));
                    jSONObject.putOpt("clickCount", Integer.valueOf(aVar.f427689d));
                    jSONObject.putOpt("playCount", Integer.valueOf(aVar.f427690e));
                    jSONObject.putOpt("finishPlayCount", Integer.valueOf(aVar.f427691f));
                    jSONObject.putOpt("playTotalTime", Integer.valueOf(aVar.f427692g + aVar.f427696k));
                    jSONObject.putOpt("maxPlayTime", Integer.valueOf(aVar.f427691f > 0 ? aVar.f427694i : aVar.f427693h));
                    jSONObject.putOpt("videoTotalTime", Integer.valueOf(aVar.f427694i));
                    SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData$ItemData");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData$ItemData");
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONArray.put(jSONObject);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
    }

    public a d(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        SnsMethodCalculate.markStartTimeMs("isIdxValid", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        List list = this.f427701e;
        boolean z16 = i16 >= 0 && i16 < ((ArrayList) list).size();
        SnsMethodCalculate.markEndTimeMs("isIdxValid", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            return null;
        }
        a aVar = (a) ((ArrayList) list).get(i16);
        SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        return aVar;
    }

    public void e(SnsInfo snsInfo, int i16, g0 g0Var) {
        List list;
        SnsMethodCalculate.markStartTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        if (snsInfo == null) {
            m2.j("SnsAd.AdChannelData", "the sns info is null!", null);
            SnsMethodCalculate.markEndTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            return;
        }
        String strV = x0.V(snsInfo);
        if (!TextUtils.isEmpty(this.f427697a) && this.f427697a.equals(strV)) {
            m2.j("SnsAd.AdChannelData", "the new sns id is same as the old one!", null);
            SnsMethodCalculate.markEndTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        boolean z16 = x8.f182599a;
        if (strV == null) {
            strV = "";
        }
        this.f427697a = strV;
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        if (snsInfo.getAdInfo(i16) != null) {
            String uxinfo = snsInfo.getUxinfo();
            SnsMethodCalculate.markStartTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            if (uxinfo == null) {
                uxinfo = "";
            }
            this.f427698b = uxinfo;
            SnsMethodCalculate.markEndTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        }
        List list2 = this.f427701e;
        ((ArrayList) list2).clear();
        if (g0Var != null && (list = g0Var.f374913f) != null) {
            int size = ((ArrayList) list).size();
            for (int i17 = 0; i17 < size; i17++) {
                h0 h0Var = (h0) ((ArrayList) g0Var.f374913f).get(i17);
                a aVar = new a();
                aVar.f427686a = i17;
                ((ArrayList) list2).add(aVar);
                if (h0Var != null) {
                    aVar.f427687b = h0Var.a() ? 2 : 1;
                    String str = h0Var.f374932j;
                    if (str == null) {
                        str = "";
                    }
                    aVar.f427695j = str;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("setPrimaryData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
    }

    public void f(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("updateItemDataVideoTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        a aVarD = d(i16);
        if (aVarD != null) {
            aVarD.f427694i = i17;
            aVarD.f427692g += aVarD.f427696k;
            aVarD.f427696k = 0;
        }
        SnsMethodCalculate.markEndTimeMs("updateItemDataVideoTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        return "sns_ad_finder_topic_report";
    }

    @Override // bv3.s0, bv3.r0
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        String strJ = super.j();
        List list = this.f427701e;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        this.f427697a = "";
        this.f427700d = 0;
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
        return strJ;
    }
}
