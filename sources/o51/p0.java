package o51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePusher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p0 implements TXLivePusher.ITXAudioVolumeEvaluationListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f316601b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316602c;

    public p0(x0 x0Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316601b = i16;
        this.f316602c = tVar;
    }

    @Override // com.tencent.rtmp.TXLivePusher.ITXAudioVolumeEvaluationListener
    public void onAudioVolumeEvaluationNotify(int i16) throws JSONException {
        m2.j("MicroMsg.JsApiInsertLivePusher", "onAudioVolumeEvaluationNotify, volume:%s", Integer.valueOf(i16));
        q0 q0Var = new q0(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("volume", i16);
            jSONObject.put("livePusherId", this.f316601b);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertLivePusher", "onAudioVolumeEvaluationNotify fail", e16);
        }
        q0Var.f76779f = jSONObject.toString();
        this.f316602c.j(q0Var, null);
    }
}
