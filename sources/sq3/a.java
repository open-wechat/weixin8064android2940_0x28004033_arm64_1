package sq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f357971a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f357972b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f357973c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f357974d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f357975e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f357976f;

    public final void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("updateFromJson", "com.tencent.mm.plugin.sns.ad.adinfo.AdDynamicConfig");
        if (jSONObject != null) {
            this.f357971a = jSONObject.optInt("forbidAutoPlay") == 1;
            this.f357972b = jSONObject.optInt("hideFirstBossComment") == 1;
            this.f357973c = jSONObject.has("finderLiveStreamDisplayType") ? Integer.valueOf(jSONObject.optInt("finderLiveStreamDisplayType")) : null;
            this.f357974d = jSONObject.optInt("hideGameGiftTag") == 1;
            this.f357975e = jSONObject.optInt("hideConsultBar") == 1;
            this.f357976f = jSONObject.optInt("hideAdChainStrengthenLabel") == 1;
        }
        SnsMethodCalculate.markEndTimeMs("updateFromJson", "com.tencent.mm.plugin.sns.ad.adinfo.AdDynamicConfig");
    }
}
