package y42;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class t0 extends p {

    /* renamed from: l, reason: collision with root package name */
    public boolean f429712l;

    /* renamed from: m, reason: collision with root package name */
    public int f429713m;

    /* renamed from: n, reason: collision with root package name */
    public int f429714n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(lf0.g data) throws JSONException {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MutualJumpInfoCache", "aid:" + this.f429667i, null);
        try {
            JSONArray jSONArray = new JSONArray(data.optString("crt_info"));
            if (jSONArray.length() > 0) {
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                this.f429595c = jSONObject.optString("image_url");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("card_info");
                if (jSONObjectOptJSONObject != null) {
                    this.f429593a = jSONObjectOptJSONObject.optString("description");
                    this.f429594b = jSONObjectOptJSONObject.optString("caption");
                }
            }
        } catch (Exception unused) {
        }
    }
}
