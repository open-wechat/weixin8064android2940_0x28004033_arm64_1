package o51;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 implements ITXLivePushListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f316587b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316588c;

    public m0(x0 x0Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316587b = i16;
        this.f316588c = tVar;
    }

    @Override // com.tencent.rtmp.ITXLivePushListener
    public void onNetStatus(Bundle bundle) throws JSONException {
        v0 v0Var = new v0(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("livePusherId", this.f316587b);
            JSONObject jSONObject2 = new JSONObject();
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    jSONObject2.put(str, bundle.get(str));
                }
            }
            jSONObject.put("info", jSONObject2);
        } catch (JSONException unused) {
        }
        v0Var.f76779f = jSONObject.toString();
        this.f316588c.j(v0Var, null);
    }

    @Override // com.tencent.rtmp.ITXLivePushListener
    public void onPushEvent(int i16, Bundle bundle) throws JSONException {
        m2.j("MicroMsg.JsApiInsertLivePusher", "onPushEvent errCode:%d", Integer.valueOf(i16));
        w0 w0Var = new w0(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", i16);
            jSONObject.put("errMsg", bundle.getString(TXLiveConstants.EVT_DESCRIPTION));
            jSONObject.put("livePusherId", this.f316587b);
        } catch (JSONException unused) {
        }
        w0Var.f76779f = jSONObject.toString();
        this.f316588c.j(w0Var, null);
    }
}
