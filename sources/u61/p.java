package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class p implements t0 {

    /* renamed from: a */
    public final /* synthetic */ c0 f370252a;

    /* renamed from: b */
    public final /* synthetic */ int f370253b;

    /* renamed from: c */
    public final /* synthetic */ t f370254c;

    public p(t tVar, c0 c0Var, int i16) {
        this.f370254c = tVar;
        this.f370252a = c0Var;
        this.f370253b = i16;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errCode", i17);
            jSONObject.put("errMsg", this.f370254c.k() + ":" + str);
            m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", "getMediaTrack result, %s", jSONObject.toString());
        } catch (JSONException e16) {
            m2.n("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", e16, e16.getMessage(), new Object[0]);
        }
        this.f370252a.a(this.f370253b, jSONObject.toString());
    }
}
