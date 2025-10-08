package sv;

import j11.p0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f359285d;

    public j(JSONObject jSONObject) {
        this.f359285d = jSONObject;
    }

    @Override // j11.p0
    public final String a() {
        return this.f359285d.optString("nativeExtraData");
    }
}
