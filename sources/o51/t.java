package o51;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t implements ITXLivePlayListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f316623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316624e;

    public t(z zVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316623d = i16;
        this.f316624e = tVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) throws JSONException {
        x xVar = new x(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("livePlayerId", this.f316623d);
            JSONObject jSONObject2 = new JSONObject();
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    jSONObject2.put(str, bundle.get(str));
                }
            }
            jSONObject.put("info", jSONObject2);
        } catch (JSONException unused) {
        }
        xVar.f76779f = jSONObject.toString();
        this.f316624e.j(xVar, null);
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) throws JSONException {
        m2.j("MicroMsg.JsApiInsertLivePlayer", "onPlayEvent errCode:%d", Integer.valueOf(i16));
        y yVar = new y(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", i16);
            jSONObject.put("errMsg", bundle.getString(TXLiveConstants.EVT_DESCRIPTION));
            jSONObject.put("livePlayerId", this.f316623d);
        } catch (JSONException unused) {
        }
        yVar.f76779f = jSONObject.toString();
        this.f316624e.j(yVar, null);
    }
}
