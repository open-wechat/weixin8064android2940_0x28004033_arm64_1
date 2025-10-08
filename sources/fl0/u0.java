package fl0;

import android.os.SystemClock;
import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f231188a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f231189b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f231190c;

    public u0() {
        oh5.i iVar = oh5.i.f319903d;
        this.f231189b = oh5.h.b(iVar, l0.f231105d);
        this.f231190c = oh5.h.b(iVar, t0.f231181d);
    }

    public static final void a(u0 u0Var, d1 d1Var) {
        d1 d1Var2;
        Map map = (Map) ((ThreadLocal) u0Var.f231190c.getValue()).get();
        if (map == null || (d1Var2 = (d1) map.remove(Integer.valueOf(d1Var.f231042d))) == null) {
            return;
        }
        String str = d1Var2.f231039a;
        String str2 = d1Var2.f231040b;
        long j16 = d1Var2.f231041c;
        long jUptimeMillis = SystemClock.uptimeMillis();
        oh5.g gVar = d1.f231037e;
        wi.g gVar2 = (wi.g) d1.f231038f.getValue();
        di5.l lVar = gVar2.f392169c;
        if (lVar != null) {
            lVar.invoke(d1Var2);
        }
        synchronized (gVar2.a()) {
            if (gVar2.a().size() < gVar2.f392167a) {
                gVar2.a().add(d1Var2);
            }
        }
        ((rd5.t0) rd5.t0.f344539d).g(new s0(u0Var, str, str2, jUptimeMillis, j16));
    }

    public static final d1 b(u0 u0Var, String binderName, String code) {
        u0Var.getClass();
        oh5.g gVar = d1.f231037e;
        long jUptimeMillis = SystemClock.uptimeMillis();
        kotlin.jvm.internal.o.g(binderName, "binderName");
        kotlin.jvm.internal.o.g(code, "code");
        d1 d1Var = (d1) ((wi.g) d1.f231038f.getValue()).b();
        d1Var.f231042d = ((AtomicInteger) d1.f231037e.getValue()).getAndIncrement();
        d1Var.f231039a = binderName;
        d1Var.f231040b = code;
        d1Var.f231041c = jUptimeMillis;
        ThreadLocal threadLocal = (ThreadLocal) u0Var.f231190c.getValue();
        Object linkedHashMap = threadLocal.get();
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            threadLocal.set(linkedHashMap);
        }
        ((Map) linkedHashMap).put(Integer.valueOf(d1Var.f231042d), d1Var);
        return d1Var;
    }

    public final AccBinderCallsStats c() {
        return (AccBinderCallsStats) this.f231189b.getValue();
    }
}
