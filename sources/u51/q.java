package u51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.n0;
import ia1.p0;
import ia1.s0;
import ia1.t0;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q extends b {
    public static final int CTRL_INDEX = 346;
    public static final String NAME = "createSocketTask";

    /* renamed from: p, reason: collision with root package name */
    public static n0 f370034p;

    /* renamed from: h, reason: collision with root package name */
    public final p0 f370035h;

    /* renamed from: i, reason: collision with root package name */
    public final int f370036i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f370037m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f370038n = false;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f370039o = new AtomicBoolean(false);

    public q(int i16, p0 p0Var) {
        this.f370036i = 0;
        m2.j("MicroMsg.JsApiCreateSocketTask", "JsApiCreateSocketTask, programType:%d", Integer.valueOf(i16));
        this.f370036i = i16;
        this.f370035h = p0Var;
    }

    public static JSONObject C(q qVar, od1.e eVar) throws JSONException {
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        od1.f fVar = (od1.f) eVar;
        for (String str : Collections.unmodifiableSet(fVar.f317965a.keySet())) {
            try {
                jSONObject.put(str, fVar.a(str));
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiCreateSocketTask", e16, "JSONExceptions ", new Object[0]);
            }
        }
        return jSONObject;
    }

    public final void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, String str2) {
        String str3;
        if (x8.K0(str2)) {
            str3 = "fail";
        } else {
            str3 = "fail:" + str2;
        }
        HashMap map = new HashMap();
        map.put("socketTaskId", str);
        map.put("state", "error");
        map.put("errMsg", str3);
        String string = new JSONObject(map).toString();
        p pVar = new p();
        pVar.p(lVar);
        pVar.r(string);
        pVar.n(this.f369994g.a(str));
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 3L, 1L, false);
    }

    @Override // c41.m
    public String a() {
        return "socketTaskId";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    @Override // c41.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.tencent.mm.plugin.appbrand.jsapi.l r15, org.json.JSONObject r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u51.q.d(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, java.lang.String):void");
    }

    @Override // c41.m
    public String getTaskId() {
        StringBuilder sb6 = new StringBuilder();
        AtomicInteger atomicInteger = t0.f268858b;
        s0.f268855a.getClass();
        sb6.append(t0.f268858b.incrementAndGet());
        sb6.append("");
        return sb6.toString();
    }
}
