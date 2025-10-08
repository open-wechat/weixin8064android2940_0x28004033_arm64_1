package iv2;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f272645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f272646b;

    public a0(z zVar, JSONObject jSONObject) {
        this.f272646b = zVar;
        this.f272645a = jSONObject;
    }

    @Override // i40.f0
    public void fail() throws JSONException {
        m2.j("LiteAppJsApiOpenGameUrlWithExtraWebView", "openLiteApp failed", null);
        this.f272646b.y(this.f272645a);
    }

    @Override // i40.f0
    public void success() throws JSONException {
        m2.j("LiteAppJsApiOpenGameUrlWithExtraWebView", "openLiteApp success", null);
        this.f272646b.f134947f.b();
    }
}
