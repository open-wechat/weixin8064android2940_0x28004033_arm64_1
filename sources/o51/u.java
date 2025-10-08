package o51;

import com.tencent.rtmp.TXLivePlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u implements TXLivePlayer.ITXAudioVolumeEvaluationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f316625a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316626b;

    public u(z zVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316625a = i16;
        this.f316626b = tVar;
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXAudioVolumeEvaluationListener
    public void onAudioVolumeEvaluationNotify(int i16) throws JSONException {
        v vVar = new v(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("livePlayerId", this.f316625a);
            jSONObject.put("volume", i16);
        } catch (JSONException unused) {
        }
        vVar.f76779f = jSONObject.toString();
        this.f316626b.j(vVar, null);
    }
}
