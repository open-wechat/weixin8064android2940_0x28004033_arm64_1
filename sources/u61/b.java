package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class b implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f370220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f370221b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f370222c;

    public b(h hVar, c0 c0Var, int i16) {
        this.f370222c = hVar;
        this.f370220a = c0Var;
        this.f370221b = i16;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObject2 = new JSONObject();
        h.H(this.f370222c, this.f370220a, i16, i17, str, jSONObject, jSONObject2);
        m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "editFormatResult result, %s", jSONObject2.toString());
        this.f370220a.a(this.f370221b, jSONObject2.toString());
    }
}
