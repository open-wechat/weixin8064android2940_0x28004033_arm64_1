package mb4;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class c extends b {

    /* renamed from: c, reason: collision with root package name */
    public String f303766c = "";

    @Override // mb4.b, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        if (!x8.K0(this.f303766c)) {
            jSONObjectB.put("font", this.f303766c);
        }
        return jSONObjectB;
    }
}
