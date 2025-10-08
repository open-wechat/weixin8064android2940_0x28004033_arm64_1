package df;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k implements TXLivePlayer.ITXAudioVolumeEvaluationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210885a;

    public k(b bVar) {
        this.f210885a = bVar;
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXAudioVolumeEvaluationListener
    public void onAudioVolumeEvaluationNotify(int i16) throws JSONException {
        b bVar = this.f210885a;
        ef.b bVar2 = bVar.f210835n;
        if (bVar2 != null) {
            int i17 = bVar.f298014d;
            m81.k kVar = (m81.k) bVar2;
            kVar.getClass();
            m81.g gVar = new m81.g(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i17);
                jSONObject.put("volume", i16);
                kVar.a(gVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerEventHandler", "onXWebLivePlayerAudioVolume fail", e16);
            }
        }
    }
}
