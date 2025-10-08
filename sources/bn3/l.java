package bn3;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l extends cn3.c {

    /* renamed from: e */
    public static final l f17135e = new l();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        try {
            JSONObject jSONObject = new JSONObject(msg.f247333a);
            int iOptInt = jSONObject.optInt("logid", 0);
            String strOptString = jSONObject.optString("msg", "");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            ql3.f.INSTANCE.kvStat(iOptInt, strOptString);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiReportKV", e16, "ScanJsApi-Call:reportKV exception", new Object[0]);
            return true;
        }
    }

    @Override // gj4.q2
    public String c() {
        return "reportKV";
    }
}
