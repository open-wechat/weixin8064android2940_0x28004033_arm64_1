package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class r implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f370258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f370259b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f370260c;

    public r(t tVar, c0 c0Var, int i16) {
        this.f370260c = tVar;
        this.f370258a = c0Var;
        this.f370259b = i16;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errCode", i17);
            jSONObject.put("errMsg", this.f370260c.k() + ":" + str);
            m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", "updateMediaTrack result, %s", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f370258a.a(this.f370259b, jSONObject.toString());
    }
}
