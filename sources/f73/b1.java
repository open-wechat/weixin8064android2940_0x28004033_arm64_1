package f73;

import com.tencent.mm.autogen.mmdata.rpt.FinderVideoLoadMonitorStruct;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class b1 {
    public final void a(long j16, p0 p0Var, FinderVideoLoadMonitorStruct finderVideoLoadMonitorStruct) throws JSONException {
        finderVideoLoadMonitorStruct.f55159d = 2L;
        finderVideoLoadMonitorStruct.f55160e = finderVideoLoadMonitorStruct.b("contextId", p0Var.f226492b.f226468a, true);
        o0 o0Var = p0Var.f226492b;
        finderVideoLoadMonitorStruct.f55161f = o0Var.f226469b;
        finderVideoLoadMonitorStruct.f55162g = o0Var.f226470c;
        finderVideoLoadMonitorStruct.f55163h = o0Var.f226471d;
        finderVideoLoadMonitorStruct.f55164i = finderVideoLoadMonitorStruct.b("feedId", ah0.v.t(p0Var.f226491a.getItemId()), true);
        finderVideoLoadMonitorStruct.f55165j = finderVideoLoadMonitorStruct.b("mediaId", p0Var.f226493c.f226540a, true);
        finderVideoLoadMonitorStruct.f55166k = j16;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isFirstPlay", p0Var.f226493c.f226542c);
        jSONObject.put("exposeTime", p0Var.f226493c.f226543d);
        jSONObject.put("playTime", p0Var.f226493c.f226544e);
        jSONObject.put("firstLoadTime", p0Var.f226493c.f226545f);
        jSONObject.put("firstFrameTime", p0Var.f226493c.f226546g);
        jSONObject.put("userFirstFrameTime", p0Var.f226493c.f226547h);
        jSONObject.put("bufferCount", p0Var.f226493c.f226548i);
        jSONObject.put("bufferTotalTime", p0Var.f226493c.f226549j);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderVideoLoadMonitorStruct.f55167l = finderVideoLoadMonitorStruct.b("VideoPlayInfo", wk5.i0.r(string, ",", ";", false), true);
    }
}
