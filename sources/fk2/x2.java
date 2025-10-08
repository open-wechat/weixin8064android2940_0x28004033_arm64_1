package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderUserFlowActionStruct;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class x2 {

    /* renamed from: a, reason: collision with root package name */
    public static final x2 f230686a = new x2();

    /* renamed from: b, reason: collision with root package name */
    public static String f230687b = "1";

    public final void a(String eventId, String finderUin, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(finderUin, "finderUin");
        FinderUserFlowActionStruct finderUserFlowActionStruct = new FinderUserFlowActionStruct();
        if (kotlin.jvm.internal.o.b(eventId, "1")) {
            f230687b = "1-" + kc.c();
        }
        finderUserFlowActionStruct.f55126d = finderUserFlowActionStruct.b("biz_id", "4", true);
        finderUserFlowActionStruct.f55127e = finderUserFlowActionStruct.b("flow_id", f230687b, true);
        finderUserFlowActionStruct.f55128f = finderUserFlowActionStruct.b("event_id", eventId, true);
        finderUserFlowActionStruct.f55129g = finderUserFlowActionStruct.b("event_time", String.valueOf(kc.c()), true);
        finderUserFlowActionStruct.f55130h = finderUserFlowActionStruct.b("finderuin", finderUin, true);
        if (jSONObject != null) {
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderUserFlowActionStruct.f55131i = finderUserFlowActionStruct.b("udf_kv", wk5.i0.r(string, ",", ";", false), true);
        }
        finderUserFlowActionStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderUserFlowActionStruct);
    }
}
