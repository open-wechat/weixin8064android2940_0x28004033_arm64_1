package rg;

import android.os.Process;
import android.os.SystemClock;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class m2 implements e2 {

    /* renamed from: a */
    public final String f345344a;

    /* renamed from: b */
    public final int f345345b;

    /* renamed from: c */
    public final Map f345346c;

    /* renamed from: d */
    public final oh5.g f345347d;

    /* renamed from: e */
    public final oh5.g f345348e;

    public m2(String trackerName, int i16) {
        kotlin.jvm.internal.o.g(trackerName, "trackerName");
        this.f345344a = trackerName;
        this.f345345b = i16;
        this.f345346c = new ConcurrentHashMap();
        oh5.i iVar = oh5.i.f319903d;
        this.f345347d = oh5.h.b(iVar, i2.f345313d);
        this.f345348e = oh5.h.b(iVar, new k2(this));
    }

    public final f2 a(String name, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        h2 h2Var = new h2();
        h2Var.f345275d = i16;
        h2Var.f345276e = name;
        oh5.g gVar = this.f345347d;
        if (((Boolean) gVar.getValue()).booleanValue() && i16 == Process.myTid()) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            h2Var.f345278g = yg.x2.b(Long.valueOf(jCurrentThreadTimeMillis / 10));
            h2Var.f345279h = yg.x2.b(Long.valueOf(jCurrentThreadTimeMillis));
            return h2Var;
        }
        dh.t1 t1VarE = dh.u1.e(Process.myPid(), i16);
        if (t1VarE != null) {
            long jA = ((Boolean) gVar.getValue()).booleanValue() ? t1VarE.f211449d + t1VarE.f211448c : t1VarE.a();
            h2Var.f345278g = yg.x2.b(Long.valueOf(jA));
            h2Var.f345279h = yg.x2.b(Long.valueOf(jA * 10));
            return h2Var;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TaskTracker", "parse task procStat fail, name = " + name + ", tid = " + i16, null);
        return null;
    }

    public final long b(f2 snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        yg.x2 x2Var = this.f345345b == 1 ? snapshot.f345279h : snapshot.f345278g;
        kotlin.jvm.internal.o.d(x2Var);
        Number number = x2Var.f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        return number.longValue();
    }

    public boolean c() {
        p2 p2Var = p2.f345366a;
        return ((List) p2.f345368c.getValue()).contains(this);
    }

    @Override // rg.e2
    public void d() {
    }

    public void e(String key, int i16) {
        f2 f2VarA;
        kotlin.jvm.internal.o.g(key, "key");
        f2 f2Var = (f2) ((ConcurrentHashMap) this.f345346c).remove(Integer.valueOf(i16));
        if (f2Var == null || (f2VarA = a(key, Process.myTid())) == null) {
            return;
        }
        if (f2VarA.f345275d != f2Var.f345275d) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TaskTracker", "task tid mismatch: " + f2Var + " vs " + f2VarA, null);
            return;
        }
        yg.o2 o2VarA = f2VarA.a(f2Var);
        d2 d2Var = (d2) this.f345348e.getValue();
        yg.d3 dlt = o2VarA.f436476c;
        String str = ((f2) dlt).f345276e;
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.f(dlt, "dlt");
        long jB = b((f2) dlt);
        d2Var.getClass();
        if (d2.f345259c.a()) {
            d2Var.b().lock(new b2(d2Var, str, jB));
        }
    }

    @Override // rg.e2
    public void f() {
        ((d2) this.f345348e.getValue()).a();
    }

    public void g(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        f2 f2VarA = a(key, Process.myTid());
        if (f2VarA != null) {
            ((ConcurrentHashMap) this.f345346c).put(Integer.valueOf(i16), f2VarA);
        }
    }

    public final Object h(String str, int i16, di5.a taskBlock) {
        kotlin.jvm.internal.o.g(taskBlock, "taskBlock");
        boolean z16 = str != null;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        wi.e eVar = wi.e.f392165a;
        if (z16) {
            try {
                kotlin.jvm.internal.o.d(str);
                g(str, i16);
            } catch (Throwable th6) {
                if (z16) {
                    kotlin.jvm.internal.o.d(str);
                    e(str, i16);
                }
                if (eVar.g("MicroMsg.TaskTracker", 100, new l2(this, str, i16, jCurrentThreadTimeMillis)) && eVar.j(10)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskTracker", "#tracking from:", null);
                    StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                    kotlin.jvm.internal.o.f(stackTrace, "getStackTrace(...)");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskTracker", " - " + stackTraceElement, null);
                    }
                }
                throw th6;
            }
        }
        Object objInvoke = taskBlock.invoke();
        if (z16) {
            kotlin.jvm.internal.o.d(str);
            e(str, i16);
        }
        if (eVar.g("MicroMsg.TaskTracker", 100, new l2(this, str, i16, jCurrentThreadTimeMillis)) && eVar.j(10)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskTracker", "#tracking from:", null);
            StackTraceElement[] stackTrace2 = new Throwable().getStackTrace();
            kotlin.jvm.internal.o.f(stackTrace2, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskTracker", " - " + stackTraceElement2, null);
            }
        }
        return objInvoke;
    }
}
