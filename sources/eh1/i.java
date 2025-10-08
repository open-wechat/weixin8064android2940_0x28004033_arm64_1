package eh1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import t51.s;
import yr.b4;

/* loaded from: classes7.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f221325a = new i();

    public final void a(boolean z16) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("result", z16);
        o.f(jSONObjectPut, "put(...)");
        c("remarkResult", jSONObjectPut);
    }

    public final void b(String deviceId, boolean z16) throws JSONException {
        o.g(deviceId, "deviceId");
        JSONObject jSONObjectPut = new JSONObject().put("deviceId", deviceId).put("isConnected", z16);
        o.f(jSONObjectPut, "put(...)");
        c("connectState", jSONObjectPut);
    }

    public final void c(String str, JSONObject jSONObject) throws JSONException {
        m2.j("MicroMsg.RoamBackup.RoamJsApiEvent", "post event:" + str + ", data:" + jSONObject, null);
        jSONObject.put("notify_type", str);
        ((s) ((b4) n0.c(b4.class))).da("wxd930c3b7cf7c92e6", jSONObject.toString());
    }
}
