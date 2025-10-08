package i61;

import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a1 extends com.tencent.mm.plugin.appbrand.jsapi.n0 {
    public static final int CTRL_INDEX = 1444;
    public static final String NAME = "onVoIPChatCmdMsg";

    public a1() {
        ib1.e.a(NAME);
    }

    public void x(com.tencent.mm.plugin.appbrand.service.c0 c0Var, Map map) {
        m2.j("MicroMsg.OpenVoice.OnVoIPChatCmdMsgEvent", "dispatch onVoipChatCmdMsgEvent", null);
        t3 t3VarD = u3.d(c0Var.getF139120e(), map, (s3) c0Var.b(s3.class));
        m2.j("MicroMsg.OpenVoice.OnVoIPChatCmdMsgEvent", "get native buffer ret: %s", t3VarD.toString());
        if (t3VarD != t3.OK) {
            if (t3VarD == t3.FAIL_SIZE_EXCEED_LIMIT) {
                u3.b(c0Var, u51.p.NAME);
            }
        } else {
            String string = new JSONObject(map).toString();
            u(c0Var);
            this.f76779f = string;
            m();
        }
    }
}
