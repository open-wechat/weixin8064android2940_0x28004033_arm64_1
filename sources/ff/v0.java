package ff;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePusher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v0 implements TXLivePusher.ITXAudioVolumeEvaluationListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f228612b;

    public v0(i0 i0Var) {
        this.f228612b = i0Var;
    }

    @Override // com.tencent.rtmp.TXLivePusher.ITXAudioVolumeEvaluationListener
    public void onAudioVolumeEvaluationNotify(int i16) throws JSONException {
        i0 i0Var = this.f228612b;
        if (i0Var.H()) {
            gf.d dVar = i0Var.f228511n;
            int i17 = i0Var.f298014d;
            p81.q qVar = (p81.q) dVar;
            qVar.getClass();
            p81.j jVar = new p81.j(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i17);
                jSONObject.put("volume", i16);
                qVar.a(jVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherAudioVolume fail", e16);
            }
        }
    }
}
