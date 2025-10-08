package fk;

import android.util.Log;
import com.eclipsesource.mmv8.V8Context;
import com.eclipsesource.mmv8.V8Object;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class q0 {

    /* renamed from: j */
    public static boolean f230069j;

    /* renamed from: k */
    public static volatile com.tencent.mm.sdk.platformtools.o2 f230070k;

    /* renamed from: b */
    public final p f230072b;

    /* renamed from: c */
    public final u f230073c;

    /* renamed from: d */
    public final t f230074d;

    /* renamed from: e */
    public final s f230075e;

    /* renamed from: g */
    public final FutureTask f230077g;

    /* renamed from: a */
    public final String f230071a = "MicroMsg.J2V8.V8ContextEngine#" + hashCode();

    /* renamed from: f */
    public final LinkedList f230076f = new LinkedList();

    /* renamed from: h */
    public V8Object f230078h = null;

    /* renamed from: i */
    public boolean f230079i = true;

    public q0(p pVar, u uVar, i1 i1Var) {
        new HashMap();
        this.f230072b = pVar;
        FutureTask futureTask = new FutureTask(new b1(this, i1Var));
        this.f230077g = futureTask;
        ((a) pVar).h(futureTask, false);
        this.f230073c = uVar == null ? new x2() : uVar;
        this.f230074d = new n0(this);
        this.f230075e = new j0();
        ((a) pVar).h(new c1(this), false);
    }

    public static String a(q0 q0Var, String str) {
        q0Var.getClass();
        if (!f230069j) {
            return str;
        }
        if (str == null) {
            return null;
        }
        return str.startsWith("https://") ? str.substring(8) : str;
    }

    public final void b(ArrayList arrayList, String str, j1 j1Var) {
        Objects.requireNonNull(arrayList);
        ((a) this.f230072b).h(new h1(this, j1Var, arrayList, str), false);
    }

    public void c() {
        ((a) this.f230072b).f229935t.add(new u0(this));
    }

    public void d(String str, j1 j1Var) {
        ((a) this.f230072b).h(new e1(this, j1Var, str), false);
    }

    public V8Context e() {
        try {
            return (V8Context) this.f230077g.get(10L, TimeUnit.SECONDS);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.J2V8.V8ContextEngine", e16, "getV8Context failed", new Object[0]);
            return null;
        }
    }

    public void f(int i16, com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
        a aVar = (a) this.f230072b;
        if (aVar.f229930o < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AbstractJSRuntime", "setJsExceptionHandler after destroyed, JsRuntime[%d] stack=%s", Integer.valueOf(aVar.hashCode()), Log.getStackTraceString(new Throwable()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "setJsExceptionHandler contextId[%d] JsRuntime[%d] JSThread.id[%d], currentThread.id[%d]", Integer.valueOf(i16), Integer.valueOf(aVar.hashCode()), Integer.valueOf(aVar.f229930o), Long.valueOf(Thread.currentThread().getId()));
        synchronized (aVar.f229934s) {
            aVar.f229934s.put(i16, sVar);
        }
    }
}
