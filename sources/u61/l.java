package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class l implements t0 {

    /* renamed from: a */
    public final /* synthetic */ c0 f370240a;

    /* renamed from: b */
    public final /* synthetic */ int f370241b;

    /* renamed from: c */
    public final /* synthetic */ o f370242c;

    public l(o oVar, c0 c0Var, int i16) {
        this.f370242c = oVar;
        this.f370240a = c0Var;
        this.f370241b = i16;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errCode", i17);
            jSONObject.put("errMsg", this.f370242c.k() + ":" + str);
            m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaContainer", "createMediaContainer result, %s", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f370240a.a(this.f370241b, jSONObject.toString());
    }
}
