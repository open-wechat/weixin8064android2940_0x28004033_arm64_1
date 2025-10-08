package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c0 extends q0 {
    public static final int CTRL_INDEX = 521;
    public static final String NAME = "updateVoIPChatMuteConfig";

    /* renamed from: i, reason: collision with root package name */
    public boolean f267196i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f267197m = false;

    public c0() {
        ib1.e.a(NAME);
    }

    @Override // i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("muteConfig");
            boolean z16 = jSONObject2.getBoolean("muteMicrophone");
            boolean z17 = jSONObject2.getBoolean("muteEarphone");
            boolean zOptBoolean = jSONObject.optBoolean("handsFree", false);
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateVoIPChatMuteConfig", "hy: muteMicroPhone:%b, muteEarPhone:%b, handsFree:%b", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zOptBoolean));
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateVoIPChatMuteConfig", "invokeImp data:%s", jSONObject);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2 o2Var = o2.INSTANCE;
            o2Var.q(z17, new y(this, c0Var, i16));
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2Var.r(z16, new a0(this, z16, c0Var, i16));
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2Var.p(zOptBoolean, new b0(this));
        } catch (JSONException e16) {
            m2.n("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateVoIPChatMuteConfig", e16, "", new Object[0]);
        }
    }
}
