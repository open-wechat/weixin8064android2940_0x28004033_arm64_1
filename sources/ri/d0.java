package ri;

import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long[] f346011d;

    /* renamed from: e, reason: collision with root package name */
    public final long f346012e;

    /* renamed from: f, reason: collision with root package name */
    public final long f346013f;

    /* renamed from: g, reason: collision with root package name */
    public final long f346014g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f346015h;

    /* renamed from: i, reason: collision with root package name */
    public final int f346016i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e0 f346017m;

    public d0(e0 e0Var, long[] jArr, long j16, long j17, long j18, boolean z16, int i16) {
        this.f346017m = e0Var;
        this.f346011d = jArr;
        this.f346016i = i16;
        this.f346012e = j16;
        this.f346013f = j17;
        this.f346014g = j18;
        this.f346015h = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        LinkedList linkedList = new LinkedList();
        long[] jArr = this.f346011d;
        if (jArr.length > 0) {
            si.e.d(jArr, linkedList, false, -1L);
            si.e.f(linkedList, 30, new c0(this));
        }
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        long jC = si.e.c(linkedList, sb6, sb7);
        long j16 = this.f346014g;
        long jMax = Math.max(j16, jC);
        String strB = si.e.b(linkedList, jMax);
        e0 e0Var = this.f346017m;
        long j17 = e0Var.f346025o;
        boolean z16 = this.f346015h;
        if ((j16 > j17 && !z16) || (j16 > e0Var.f346026p && z16)) {
            vi.j.f("Matrix.StartupTracer", "stackKey:%s \n%s", strB, sb7.toString());
        }
        long j18 = this.f346012e;
        long j19 = this.f346013f;
        int i16 = this.f346016i;
        ki.b bVar = (ki.b) pg.d.d().a(ki.b.class);
        if (bVar == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, pg.d.d().f326958b);
            jSONObject.put("application_create", j18);
            jSONObject.put("application_create_scene", i16);
            jSONObject.put("first_activity_create", j19);
            jSONObject.put("startup_duration", jMax);
            jSONObject.put("is_warm_start_up", z16);
            yh.d0 d0Var = new yh.d0();
            d0Var.f436677b = "Trace_StartUp";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
        } catch (JSONException e16) {
            vi.j.b("Matrix.StartupTracer", "[JSONException for StartUpReportTask error: %s", e16);
        }
        if ((jMax <= e0Var.f346025o || z16) && (jMax <= e0Var.f346026p || !z16)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            vi.d.d(jSONObject2, pg.d.d().f326958b);
            jSONObject2.put("detail", mi.a.STARTUP);
            jSONObject2.put("cost", jMax);
            jSONObject2.put("stack", sb6.toString());
            jSONObject2.put("stackKey", strB);
            jSONObject2.put("subType", z16 ? 2 : 1);
            yh.d0 d0Var2 = new yh.d0();
            d0Var2.f436677b = "Trace_EvilMethod";
            d0Var2.f436679d = jSONObject2;
            bVar.d(d0Var2);
        } catch (JSONException e17) {
            vi.j.b("Matrix.StartupTracer", "[JSONException error: %s", e17);
        }
    }
}
