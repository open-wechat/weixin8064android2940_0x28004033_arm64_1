package u61;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class c implements t0 {

    /* renamed from: a */
    public final /* synthetic */ d f370223a;

    public c(d dVar) {
        this.f370223a = dVar;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObject2 = new JSONObject();
        d dVar = this.f370223a;
        h.H(dVar.f370227d, dVar.f370224a, i16, i17, str, jSONObject, jSONObject2);
        m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "editFormatResult result, %s", jSONObject2.toString());
        dVar.f370224a.a(dVar.f370225b, jSONObject2.toString());
    }
}
