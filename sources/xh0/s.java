package xh0;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.live2.impl.V2TXLiveDefInner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f423673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(0);
        this.f423673d = tVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        t tVar = this.f423673d;
        TXLivePlayer tXLivePlayerC = tVar.c(tVar.f423675d);
        tXLivePlayerC.enableHardwareDecode(true);
        sh0.x.f356157a.a("BaseLiveTXPlayer");
        vi0.g0 g0Var = vi0.g0.f381988a;
        oh5.g gVar = vi0.g0.f381989b;
        if (((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, V2TXLiveDefInner.TXLivePropertyKey.kV2SetAudioCodecType);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 1);
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            tXLivePlayerC.callExperimentalAPI(string);
        }
        m2.j("BaseLiveTXPlayer", "create txLivePlayer enableAudioCodec:" + ((Boolean) ((oh5.n) gVar).getValue()).booleanValue(), null);
        return tXLivePlayerC;
    }
}
