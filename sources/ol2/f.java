package ol2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public final class f implements ac5.d {

    /* renamed from: a */
    public final ac5.a f320467a;

    /* renamed from: b */
    public boolean f320468b;

    /* renamed from: c */
    public boolean f320469c;

    /* renamed from: d */
    public ug.c f320470d;

    /* renamed from: e */
    public x0 f320471e;

    /* renamed from: f */
    public q2 f320472f;

    /* renamed from: g */
    public final bc5.b f320473g;

    /* renamed from: h */
    public final bc5.b f320474h;

    /* renamed from: i */
    public final bc5.b f320475i;

    /* renamed from: j */
    public final bc5.a f320476j;

    /* renamed from: k */
    public final bc5.a f320477k;

    /* renamed from: l */
    public final bc5.a f320478l;

    /* renamed from: m */
    public final bc5.a f320479m;

    /* renamed from: n */
    public long f320480n;

    /* renamed from: o */
    public final int f320481o;

    public f(ac5.a collectWhat) {
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        this.f320467a = collectWhat;
        this.f320473g = new bc5.b("charging_rate");
        this.f320474h = new bc5.b("c_un_charging_rate");
        this.f320475i = new bc5.b("c_wifi");
        this.f320476j = new bc5.a("cpu");
        this.f320477k = new bc5.a("total");
        this.f320478l = new bc5.a("system");
        this.f320479m = new bc5.a("idle");
        this.f320481o = 30;
    }

    public static final void c(f fVar, c1 c1Var, o2 o2Var) {
        fVar.getClass();
        Number number = ((bh.g) o2Var.f436476c).f15824g.f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        fVar.f320476j.a(number.doubleValue());
        bh.g gVar = (bh.g) o2Var.f436476c;
        fVar.f320477k.a(gVar.d());
        Number number2 = gVar.f15850t.f436542a;
        kotlin.jvm.internal.o.f(number2, "get(...)");
        fVar.f320479m.a(number2.doubleValue());
        Number number3 = gVar.f15848s.f436542a;
        kotlin.jvm.internal.o.f(number3, "get(...)");
        fVar.f320478l.a(number3.doubleValue());
        fVar.f320473g.a(c1Var.f436320l != null ? r0.f423241e : 0);
        fVar.f320474h.a(c1Var.f436320l != null ? r6.f423242f : 0);
        Number number4 = gVar.f15830j.f436542a;
        kotlin.jvm.internal.o.f(number4, "get(...)");
        fVar.f320475i.a(number4.doubleValue());
    }

    @Override // ac5.d
    public void a(Map map) {
        StringBuilder sb6 = new StringBuilder("stopAndReport, profiler");
        ug.c cVar = this.f320470d;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("AvgPowerConsumeCollector", sb6.toString(), null);
        if (this.f320468b && !this.f320469c) {
            this.f320469c = true;
            this.f320468b = false;
            q2 q2Var = this.f320472f;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            x0 x0Var = this.f320471e;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new e(this, map, null), 3, null);
            }
        }
    }

    @Override // ac5.d
    public void cancel() {
        StringBuilder sb6 = new StringBuilder("cancel, profiler");
        ug.c cVar = this.f320470d;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("AvgPowerConsumeCollector", sb6.toString(), null);
        this.f320469c = true;
        this.f320468b = false;
        ug.c cVar2 = this.f320470d;
        if (cVar2 != null) {
            cVar2.c();
        }
        x0 x0Var = this.f320471e;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
    }

    @Override // ac5.d
    public void start() {
        if (this.f320468b) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("start, profiler");
        ug.c cVar = this.f320470d;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("AvgPowerConsumeCollector", sb6.toString(), null);
        bc5.a aVar = this.f320476j;
        aVar.f14179b = 0;
        aVar.f14180c = 0.0d;
        bc5.b bVar = this.f320473g;
        bVar.f14182b = 0;
        bVar.f14183c = 0.0d;
        bc5.b bVar2 = this.f320474h;
        bVar2.f14182b = 0;
        bVar2.f14183c = 0.0d;
        bc5.b bVar3 = this.f320475i;
        bVar3.f14182b = 0;
        bVar3.f14183c = 0.0d;
        bc5.a aVar2 = this.f320477k;
        aVar2.f14179b = 0;
        aVar2.f14180c = 0.0d;
        bc5.a aVar3 = this.f320478l;
        aVar3.f14179b = 0;
        aVar3.f14180c = 0.0d;
        bc5.a aVar4 = this.f320479m;
        aVar4.f14179b = 0;
        aVar4.f14180c = 0.0d;
        this.f320480n = System.currentTimeMillis();
        x0 x0Var = this.f320471e;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293216c;
        x0 x0VarA = y0.a(((b3) objA).plus(o0Var));
        this.f320471e = x0VarA;
        this.f320468b = true;
        this.f320469c = false;
        this.f320472f = kotlinx.coroutines.l.d(x0VarA, o0Var, null, new c(this, null), 2, null);
    }
}
