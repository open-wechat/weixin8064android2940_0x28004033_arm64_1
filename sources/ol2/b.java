package ol2;

import bv4.n0;
import c70.h3;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.Map;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class b implements ac5.d {

    /* renamed from: a */
    public final ac5.a f320450a;

    /* renamed from: b */
    public boolean f320451b;

    /* renamed from: c */
    public boolean f320452c;

    /* renamed from: d */
    public final bc5.b f320453d;

    /* renamed from: e */
    public long f320454e;

    /* renamed from: f */
    public final x0 f320455f;

    /* renamed from: g */
    public q2 f320456g;

    /* renamed from: h */
    public float f320457h;

    /* renamed from: i */
    public final int f320458i;

    public b(ac5.a collectWhat) {
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        this.f320450a = collectWhat;
        this.f320453d = new bc5.b("memory");
        this.f320455f = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f320458i = 10;
    }

    @Override // ac5.d
    public void a(Map map) throws JSONException {
        if (this.f320451b && !this.f320452c) {
            this.f320452c = true;
            this.f320451b = false;
            q2 q2Var = this.f320456g;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            c();
            ((c2) ((h3) n0.c(h3.class))).getClass();
            float f16 = b0.A.g().f19904y / 1024.0f;
            Long lValueOf = Long.valueOf((System.currentTimeMillis() - this.f320454e) / 1000);
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 1L;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("start_memory", Float.valueOf(this.f320457h));
            jSONObject.put("stop_memory", Float.valueOf(f16));
            jSONObject.put("record_time", jLongValue);
            bc5.b bVar = this.f320453d;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(bVar.f14183c - this.f320457h)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            jSONObject.put("avg_offest_memory", Float.valueOf(Float.parseFloat(str)));
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(bVar.f14183c)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            jSONObject.put("avg_memory", Float.valueOf(Float.parseFloat(str2)));
            b(jSONObject, map);
            m2.j("AvgMemoryConsumeCollector", "#compositor done. json=" + jSONObject, null);
            ((ll2.i) ((ac5.n) n0.c(ac5.n.class))).da(this.f320450a, jSONObject);
        }
    }

    public final void c() {
        ((c2) ((h3) n0.c(h3.class))).getClass();
        this.f320453d.a(b0.A.g().f19904y / 1024.0f);
    }

    @Override // ac5.d
    public void cancel() {
        this.f320452c = true;
        this.f320451b = false;
    }

    @Override // ac5.d
    public void start() {
        if (this.f320451b) {
            return;
        }
        bc5.b bVar = this.f320453d;
        bVar.f14182b = 0;
        bVar.f14183c = 0.0d;
        this.f320451b = true;
        this.f320452c = false;
        this.f320454e = System.currentTimeMillis();
        q2 q2Var = this.f320456g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        ((c2) ((h3) n0.c(h3.class))).getClass();
        this.f320457h = b0.A.g().f19904y / 1024.0f;
        x0 x0Var = this.f320455f;
        this.f320456g = x0Var != null ? kotlinx.coroutines.l.d(x0Var, p1.f293216c, null, new a(this, null), 2, null) : null;
    }
}
