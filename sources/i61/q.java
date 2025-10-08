package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class q implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f267258b;

    public q(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267258b = sVar;
        this.f267257a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String errMsg, Object obj) {
        Map map = (Map) obj;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "on event callback!", null);
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267257a;
        s sVar = this.f267258b;
        if (i16 == 0) {
            map.put("errCode", 0);
            f1 f1Var = sVar.f267267p;
            f1Var.u(c0Var);
            m2.j("MicroMsg.OpenVoice.onVoIPChatStateChangedJsEvent", "hy: event callback", null);
            f1Var.t(map);
            f1Var.m();
            return;
        }
        if (i16 == 1) {
            String str = (String) map.get("openId");
            if (str != null) {
                z0 z0Var = sVar.f267269r;
                z0Var.u(c0Var);
                y0 y0Var = y0.f267295d;
                kotlin.jvm.internal.o.g(errMsg, "errMsg");
                m2.j("MicroMsg.OpenVoice.onOperateVoIPViewErrorJsEvent", "dispatch onOperateVoIPViewError type:" + y0Var + " openId:" + str + " errCode:" + i17 + " errMsg:" + errMsg, null);
                HashMap map2 = new HashMap(4);
                map2.put("type", "record");
                map2.put("errMsg", errMsg);
                map2.put("errCode", Integer.valueOf(i17));
                map2.put("openId", str);
                z0Var.t(map2);
                z0Var.m();
                return;
            }
        } else {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "unknown event type:%s", Integer.valueOf(i16));
        }
        m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "uncaught event type:%s errCode:%s ,errMsg:%s, data:%s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg, map);
    }
}
