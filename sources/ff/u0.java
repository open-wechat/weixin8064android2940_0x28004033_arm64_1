package ff;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePusher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u0 implements TXLivePusher.OnBGMNotify {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f228610b;

    public u0(i0 i0Var) {
        this.f228610b = i0Var;
    }

    @Override // com.tencent.rtmp.TXLivePusher.OnBGMNotify
    public void onBGMComplete(int i16) throws JSONException {
        i0 i0Var = this.f228610b;
        if (i0Var.H()) {
            gf.d dVar = i0Var.f228511n;
            int i17 = i0Var.f298014d;
            p81.q qVar = (p81.q) dVar;
            qVar.getClass();
            p81.k kVar = new p81.k(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i17);
                jSONObject.put("errCode", i16);
                qVar.a(kVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherBGMComplete fail", e16);
            }
        }
    }

    @Override // com.tencent.rtmp.TXLivePusher.OnBGMNotify
    public void onBGMProgress(long j16, long j17) throws JSONException {
        i0 i0Var = this.f228610b;
        if (i0Var.H()) {
            gf.d dVar = i0Var.f228511n;
            int i16 = i0Var.f298014d;
            p81.q qVar = (p81.q) dVar;
            qVar.getClass();
            p81.l lVar = new p81.l(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i16);
                jSONObject.put("progress", j16);
                jSONObject.put("duration", j17);
                qVar.a(lVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherBGMProgress fail", e16);
            }
        }
    }

    @Override // com.tencent.rtmp.TXLivePusher.OnBGMNotify
    public void onBGMStart() throws JSONException {
        i0 i0Var = this.f228610b;
        if (i0Var.H()) {
            gf.d dVar = i0Var.f228511n;
            int i16 = i0Var.f298014d;
            p81.q qVar = (p81.q) dVar;
            qVar.getClass();
            p81.m mVar = new p81.m(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i16);
                qVar.a(mVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherBGMStart fail", e16);
            }
        }
    }
}
