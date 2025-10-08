package xh0;

import android.media.AudioManager;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;
import wq4.b02;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f423667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f423668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f423669f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f423670g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z16, t tVar, boolean z17, boolean z18) {
        super(0);
        this.f423667d = z16;
        this.f423668e = tVar;
        this.f423669f = z17;
        this.f423670g = z18;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        String string;
        yh0.o oVar;
        boolean z16 = this.f423667d;
        t tVar = this.f423668e;
        if (z16) {
            TXLivePlayer tXLivePlayerM = tVar.m();
            yh0.i iVar = tXLivePlayerM instanceof yh0.i ? (yh0.i) tXLivePlayerM : null;
            if (iVar != null && (oVar = iVar.f436889b) != null) {
                oVar.s(true);
            }
        }
        if (tVar.f423690v % 10 == 1) {
            if (tVar.h() > 0) {
                tVar.f423694z = (((AudioManager) ((oh5.n) tVar.f423691w).getValue()).getStreamVolume(3) * 100) / tVar.h();
            }
            StringBuilder sb6 = tVar.A;
            try {
                String string2 = sb6.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                if (!n0.y(string2, "waveAdaptiveVEqConfig", false)) {
                    sb6.append("waveAdaptiveVEqConfig=" + tVar.f423690v + ';');
                    sb6.append("startPlayVolume=" + tVar.f423693y + ';');
                    sb6.append("stopPlayVolume=" + tVar.f423694z + ';');
                    StringBuilder sb7 = new StringBuilder("AudioVolumeEqualizer, session_id:");
                    b02 b02Var = tVar.K;
                    if (b02Var == null || (string = b02Var.getString(1)) == null) {
                        string = "";
                    }
                    sb7.append(string);
                    sb7.append(", reportEndStr:");
                    sb7.append((Object) sb6);
                    m2.j("BaseLiveTXPlayer", sb7.toString(), null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ProviderConstants.API_PATH, "reportExternalBusinessData");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("endReportData", sb6.toString());
                    jSONObject.put("params", jSONObject2);
                    String string3 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string3, "toString(...)");
                    tVar.callExperimentalAPI(string3);
                }
            } catch (JSONException unused) {
            }
        }
        StringBuilder sb8 = new StringBuilder("txLivePlayer stopPlay isNeedClearLastImg=");
        boolean z17 = this.f423669f;
        sb8.append(z17);
        m2.j("BaseLiveTXPlayer", sb8.toString(), null);
        if (tVar.m() instanceof yh0.i) {
            TXLivePlayer tXLivePlayerM2 = tVar.m();
            kotlin.jvm.internal.o.e(tXLivePlayerM2, "null cannot be cast to non-null type com.tencent.mm.live.core.core.postprocessor.customrender.CustomTXLivePlayer<*>");
            ((yh0.i) tXLivePlayerM2).c(z17, this.f423670g);
        } else {
            tVar.m().stopPlay(z17);
        }
        tVar.M = kc.c();
        return oh5.f0.f319900a;
    }
}
