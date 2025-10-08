package j11;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class y0 implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public float f275985d;

    /* renamed from: e, reason: collision with root package name */
    public float f275986e;

    /* renamed from: f, reason: collision with root package name */
    public String f275987f;

    /* renamed from: g, reason: collision with root package name */
    public String f275988g;

    /* renamed from: h, reason: collision with root package name */
    public String f275989h;

    /* renamed from: i, reason: collision with root package name */
    public long f275990i;

    /* renamed from: m, reason: collision with root package name */
    public String f275991m;

    @Override // j11.p0
    public String a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("latitude", this.f275985d);
            jSONObject.put("longitude", this.f275986e);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f275987f);
            jSONObject.put("clickTime", this.f275990i);
            jSONObject.put("cityName", this.f275989h);
            jSONObject.put("cityCode", this.f275988g);
            if (!x8.K0(this.f275991m)) {
                jSONObject.put("poiId", this.f275991m);
            }
            return new JSONObject().put(oa.b.LOCATION, jSONObject).toString();
        } catch (JSONException e16) {
            m2.n("MicroMsg.WeAppOpenPoiNativeExtraData", e16, "", new Object[0]);
            return "{}";
        }
    }
}
