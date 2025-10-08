package com.tencent.matrix.trace.tracer;

import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import li.c;
import ri.f0;
import ri.g0;
import si.f;
import vi.g;
import vi.j;

/* loaded from: classes11.dex */
public class TouchEventLagTracer extends g0 {

    /* renamed from: e */
    public static c f34438e;

    /* renamed from: f */
    public static long f34439f;

    /* renamed from: g */
    public static String f34440g;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("trace-canary");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/matrix/trace/tracer/TouchEventLagTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/matrix/trace/tracer/TouchEventLagTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public TouchEventLagTracer(c cVar) {
        f34438e = cVar;
    }

    public static native void nativeInitTouchEventLagDetective(int i16);

    private static void onTouchEventLag(int i16) {
        j.b("Matrix.TouchEventLagTracer", "onTouchEventLag, fd = " + i16, new Object[0]);
        g.a().post(new f0());
    }

    private static void onTouchEventLagDumpTrace(int i16) {
        j.b("Matrix.TouchEventLagTracer", "onTouchEventLagDumpTrace, fd = " + i16, new Object[0]);
        f34440g = f.a();
    }

    @Override // ri.g0
    public synchronized void d() {
        super.d();
        c cVar = f34438e;
        if (cVar.f298249f) {
            cVar.getClass();
            nativeInitTouchEventLagDetective(2000);
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
    }
}
