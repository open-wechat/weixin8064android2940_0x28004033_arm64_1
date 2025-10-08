package w61;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        if (xVar == null) {
            return;
        }
        if (jSONObject != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new f(this, xVar, jSONObject, i16), "SmCryptoInvoker");
            return;
        }
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        xVar.a(i16, u(str, jSONObject2));
    }

    public abstract r1 C();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public ByteBuffer y(String str, com.tencent.mm.plugin.appbrand.jsruntime.v vVar, int i16) {
        ByteBuffer byteBufferT0 = vVar.t0(i16, false);
        return byteBufferT0 == null ? ByteBuffer.allocate(0) : byteBufferT0;
    }
}
