package rf4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public long f345146a;

    /* renamed from: b, reason: collision with root package name */
    public long f345147b;

    /* renamed from: c, reason: collision with root package name */
    public long f345148c;

    /* renamed from: d, reason: collision with root package name */
    public int f345149d;

    /* renamed from: e, reason: collision with root package name */
    public int f345150e;

    /* renamed from: f, reason: collision with root package name */
    public long f345151f;

    public void a(JSONObject jSONObject) {
        this.f345146a = jSONObject.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
        this.f345147b = jSONObject.optLong("activity_type", 0L);
        this.f345148c = jSONObject.optLong("award_id");
        this.f345149d = jSONObject.optInt("send_record_id");
        this.f345150e = jSONObject.optInt("user_record_id");
        this.f345151f = jSONObject.optLong("activity_mch_id", 0L);
    }
}
