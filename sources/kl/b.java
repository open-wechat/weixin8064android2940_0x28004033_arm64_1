package kl;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.AndroidSendMsgFailStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes7.dex */
public final class b extends g {
    @Override // kl.g
    public void a(i8 msg, AndroidSendMsgFailStruct struct) throws JSONException {
        o.g(msg, "msg");
        o.g(struct, "struct");
        struct.f52412d = struct.b("LocalId", String.valueOf(msg.getMsgId()), true);
        struct.f52413e = msg.getType();
        struct.f52415g = msg.getCreateTime();
        struct.f52416h = struct.b("Username", x8.G1(msg.V0()), true);
        struct.f52419k = struct.b("Rev", z.f182620e, true);
        ss4.f fVarCa = ((mo3.h) ((ss4.e) n0.c(ss4.e.class))).Ca();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("networkTickRate", Float.valueOf(fVarCa.x()));
        jSONObject.put("fromLastNetworkMin", fVarCa.p());
        jSONObject.put("status", fVarCa.y());
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        struct.f52420l = struct.b("ProcessStatus", i0.r(string, ",", ";", false), true);
    }

    @Override // kl.g
    public boolean b(i8 msg) {
        o.g(msg, "msg");
        return true;
    }
}
