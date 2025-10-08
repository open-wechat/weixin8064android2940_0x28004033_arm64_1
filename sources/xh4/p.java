package xh4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p implements i7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f423919d;

    public p(q qVar) {
        this.f423919d = qVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiRegisterNativeEventMonitor", "onScreenShot\uff0c path = " + str + "\uff0c dateAdded = " + j16, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("retCode", "0");
        long j17 = this.f423919d.f134946e.f335423a;
        m2.j("MicroMsg.LiteAppJsApiRegisterNativeEventMonitor", "notifyJSEvent, liteAppUuid: " + j17 + ", funcName: onUserCaptureScreen, paramsJson: " + jSONObject, null);
        try {
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ad(j17, "onUserCaptureScreen", jSONObject);
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiRegisterNativeEventMonitor", e16, "notifyJSEvent", new Object[0]);
        }
    }
}
