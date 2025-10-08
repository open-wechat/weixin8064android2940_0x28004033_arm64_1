package com.tencent.matrix.trace.tracer;

import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import ki.b;
import org.json.JSONObject;
import pg.d;
import ri.g0;
import si.f;
import vi.j;
import yh.d0;

/* loaded from: classes11.dex */
public class ThreadTracer extends g0 {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("trace-canary");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/matrix/trace/tracer/ThreadTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/matrix/trace/tracer/ThreadTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private static native int nativeGetPthreadKeySeq();

    private static native void nativeInitThreadHook(int i16, int i17);

    private static void onMainThreadPriorityModified(int i16, int i17) {
        try {
            b bVar = (b) d.d().a(b.class);
            if (bVar == null) {
                return;
            }
            String strA = f.a();
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, d.d().f326958b);
            jSONObject.put("detail", mi.a.PRIORITY_MODIFIED);
            jSONObject.put("threadStack", strA);
            jSONObject.put("processPriority", i17);
            d0 d0Var = new d0();
            d0Var.f436677b = "Trace_EvilMethod";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
            j.b("ThreadPriorityTracer", "happens MainThreadPriorityModified : %s ", jSONObject.toString());
        } catch (Throwable th6) {
            j.b("ThreadPriorityTracer", "onMainThreadPriorityModified error: %s", th6.getMessage());
        }
    }

    private static void onMainThreadTimerSlackModified(long j16) {
        try {
            b bVar = (b) d.d().a(b.class);
            if (bVar == null) {
                return;
            }
            String strA = f.a();
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, d.d().f326958b);
            jSONObject.put("detail", mi.a.TIMERSLACK_MODIFIED);
            jSONObject.put("threadStack", strA);
            jSONObject.put("processTimerSlack", j16);
            d0 d0Var = new d0();
            d0Var.f436677b = "Trace_EvilMethod";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
            j.b("ThreadPriorityTracer", "happens MainThreadPriorityModified : %s ", jSONObject.toString());
        } catch (Throwable th6) {
            j.b("ThreadPriorityTracer", "onMainThreadPriorityModified error: %s", th6.getMessage());
        }
    }

    private static void pthreadKeyCallback(int i16, int i17, int i18, String str, String str2) {
    }

    @Override // ri.g0
    public void d() {
        super.d();
    }

    @Override // ri.g0
    public void f() {
        super.f();
    }
}
