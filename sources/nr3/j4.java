package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class j4 extends bv3.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f313711a;

    public j4(List list) {
        this.f313711a = list;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
        try {
            jSONObject.putOpt("snsId", "");
            jSONObject.putOpt("uxinfo", "");
            jSONObject.putOpt("adExtInfo", "");
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        List list = this.f313711a;
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
        if (bv3.b0.b(list)) {
            SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        jSONObject.putOpt("totalCount", Integer.valueOf(list.size()));
        jSONObject.putOpt("reportItemList", jSONArray);
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            c(jSONArray, (l4) it.next());
            i16++;
            if (i16 >= 10) {
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
    }

    public final void c(JSONArray jSONArray, l4 l4Var) {
        SnsMethodCalculate.markStartTimeMs("fillReportItem", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
        if (l4Var == null) {
            SnsMethodCalculate.markEndTimeMs("fillReportItem", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("snsId", pw3.x0.t0(l4Var.f313745b));
            jSONObject.putOpt("reserveSnsId", pw3.x0.t0(l4Var.f313744a));
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillReportItem", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper$AdChannel");
        return "sns_ad_remove_consecutive_ad_report";
    }
}
