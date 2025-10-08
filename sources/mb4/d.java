package mb4;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class d extends ou4.a {

    /* renamed from: a, reason: collision with root package name */
    public int f303767a;

    /* renamed from: b, reason: collision with root package name */
    public int f303768b;

    /* renamed from: c, reason: collision with root package name */
    public int f303769c;

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f303767a);
        sb6.append('K');
        jSONObject.put("pss", sb6.toString());
        jSONObject.put("thumbCount", this.f303768b);
        jSONObject.put("thumbMem", x8.g0(this.f303769c));
        return jSONObject;
    }
}
