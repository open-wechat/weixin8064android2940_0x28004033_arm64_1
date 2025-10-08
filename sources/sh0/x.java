package sh0;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.live2.V2TXLivePremier;
import com.tencent.mm.live.core.core.trtc.sdkadapter.feature.Vcodec2Decoder;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a */
    public static final x f356157a = new x();

    public final boolean a(String playerName) throws JSONException {
        kotlin.jvm.internal.o.g(playerName, "playerName");
        m2.j("MicroMsg.Live.Vcodec2DecoderInjector", "doInject", null);
        int iA = vn.r.a();
        boolean z16 = (iA & 255) > 60;
        m2.j("MicroMsg.Live.Vcodec2DecoderInjector", playerName + " set HEVC soft dec, cpuFlag:" + iA + ", svrEnable:true, cpuEnable:" + z16, null);
        if (!z16) {
            return false;
        }
        try {
            long jA = Vcodec2Decoder.a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, "setExternalDecoderFactoryInterface");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("factoryInterface", jA);
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m2.j("MicroMsg.Live.Vcodec2DecoderInjector", playerName + " opens the vcodec2 decoder:" + string + ", ret:" + V2TXLivePremier.callExperimentalAPI(string), null);
        } catch (JSONException unused) {
        }
        return true;
    }
}
