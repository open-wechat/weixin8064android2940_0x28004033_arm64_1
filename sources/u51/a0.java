package u51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ia1.p0;
import ia1.s0;
import ia1.t0;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 347;
    public static final String NAME = "operateSocketTask";

    /* renamed from: g, reason: collision with root package name */
    public boolean f369990g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f369991h = false;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f369992i = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public final p0 f369993m;

    public a0(p0 p0Var) {
        this.f369993m = p0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        p0 p0Var;
        if (!this.f369992i.getAndSet(true) && (p0Var = this.f369993m) != null) {
            this.f369990g = p0Var.a(lVar.getAppId());
            this.f369991h = p0Var.b(lVar.getAppId());
        }
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiOperateSocketTask", "data is null", null);
            return;
        }
        String strOptString = jSONObject.optString("socketTaskId");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiOperateSocketTask", "taskId is null", null);
            lVar.a(i16, o("fail:taskId is null or nil"));
            return;
        }
        String strOptString2 = jSONObject.optString("operationType");
        if (x8.K0(strOptString2)) {
            m2.e("MicroMsg.JsApiOperateSocketTask", "operationType is null", null);
            lVar.a(i16, o("fail:operationType is null or nil"));
            return;
        }
        AtomicInteger atomicInteger = t0.f268858b;
        a81.i iVarA = s0.f268855a.a(lVar.getAppId());
        if (iVarA == null) {
            lVar.a(i16, o("fail:no task"));
            m2.s("MicroMsg.JsApiOperateSocketTask", "client is null", null);
            return;
        }
        a81.k kVarA = iVarA.a(strOptString);
        if (kVarA == null) {
            lVar.a(i16, o("fail:taskID not exist"));
            m2.s("MicroMsg.JsApiOperateSocketTask", "webSocketClient is null", null);
            return;
        }
        if (strOptString2.equals("close")) {
            int iOptInt = jSONObject.optInt("code", 1000);
            if (iOptInt != 1000 && (iOptInt < 3000 || iOptInt >= 5000)) {
                lVar.a(i16, o("fail:The code must be either 1000, or between 3000 and 4999"));
                return;
            }
            String strOptString3 = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_REASON, "");
            iVarA.c(kVarA, iOptInt, strOptString3);
            lVar.a(i16, o("ok"));
            m2.j("MicroMsg.JsApiOperateSocketTask", "closeSocket taskId:%s, code %d, reason %s", strOptString, Integer.valueOf(iOptInt), strOptString3);
            return;
        }
        if (!strOptString2.equals("send")) {
            lVar.a(i16, o("fail:unknown operationType"));
            m2.s("MicroMsg.JsApiOperateSocketTask", "sendSocketMessage fail:unknown operationType", null);
            return;
        }
        if (!iVarA.f(kVarA)) {
            lVar.a(i16, o("fail:don't send before socket connected"));
            m2.s("MicroMsg.JsApiOperateSocketTask", "send fail taskId: %s", strOptString);
            return;
        }
        Object objOpt = jSONObject.opt("data");
        if (objOpt == null) {
            lVar.a(i16, o("fail:message is null or nil"));
            m2.s("MicroMsg.JsApiOperateSocketTask", "sendSocketMessage fail:%s", objOpt);
            return;
        }
        try {
            if (objOpt instanceof ByteBuffer) {
                iVarA.b(kVarA, (ByteBuffer) objOpt);
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 4L, 1L, false);
            } else if (!(objOpt instanceof String)) {
                m2.s("MicroMsg.JsApiOperateSocketTask", "sendSocketMessage error message type wrong", null);
                lVar.a(i16, o("fail:unknown data"));
                return;
            } else {
                iVarA.d(kVarA, (String) objOpt);
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 4L, 1L, false);
            }
            lVar.a(i16, o("ok"));
        } catch (Exception e16) {
            lVar.a(i16, o("fail:" + e16.getMessage()));
            if (this.f369990g || this.f369991h) {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 6L, 1L, false);
            } else {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 5L, 1L, false);
            }
        }
    }
}
