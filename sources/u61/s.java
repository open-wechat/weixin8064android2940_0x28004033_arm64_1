package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;

/* loaded from: classes6.dex */
public class s implements t0 {

    /* renamed from: a */
    public final /* synthetic */ c0 f370261a;

    /* renamed from: b */
    public final /* synthetic */ int f370262b;

    /* renamed from: c */
    public final /* synthetic */ t f370263c;

    public s(t tVar, c0 c0Var, int i16) {
        this.f370263c = tVar;
        this.f370261a = c0Var;
        this.f370262b = i16;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errCode", i17);
            jSONObject.put("errMsg", this.f370263c.k() + ":" + str);
            m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", "removeMediaTrack result, %s", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f370261a.a(this.f370262b, jSONObject.toString());
    }
}
