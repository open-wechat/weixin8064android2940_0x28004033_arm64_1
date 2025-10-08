package com.tencent.matrix.trace.tracer;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.tencent.matrix.lifecycle.owners.f0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import li.c;
import ri.b0;
import ri.g0;
import vi.j;

/* loaded from: classes11.dex */
public class StackTracer extends g0 {

    /* renamed from: i, reason: collision with root package name */
    public static final long f34433i = TimeUnit.MILLISECONDS.toMicros(2);

    /* renamed from: e, reason: collision with root package name */
    public final boolean f34434e;

    /* renamed from: f, reason: collision with root package name */
    public final long f34435f;

    /* renamed from: g, reason: collision with root package name */
    public final int f34436g;

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f34437h;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("matrix-stack-tracer");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/matrix/trace/tracer/StackTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/matrix/trace/tracer/StackTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackTracer(c cVar) {
        this(1048576, 6000L);
        cVar.getClass();
        boolean z16 = this.f34434e;
        this.f34434e = false;
    }

    private native boolean nativeDump(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeInit(Thread thread, long j16, int i16, int i17);

    /* JADX INFO: Access modifiers changed from: private */
    public native void onProcessBackground();

    /* JADX INFO: Access modifiers changed from: private */
    public native void onProcessForeground();

    private void onStop() {
        j.c("StackTracer", "StackTracer has exited.", new Object[0]);
    }

    @Override // ri.g0, lh.a
    public void a(boolean z16) {
        if (z16) {
            onProcessForeground();
        } else {
            onProcessBackground();
        }
    }

    @Override // ri.g0
    public synchronized void d() {
        super.d();
        if (this.f34434e) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                ((b0) this.f34437h).run();
            } else {
                new Handler(Looper.getMainLooper()).post(this.f34437h);
            }
            f0.f34155x.a(this);
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
        stop();
        String str = f0.f34132a;
        HashSet hashSet = f0.f34151t;
        synchronized (hashSet) {
            hashSet.remove(this);
        }
    }

    public boolean k(String str) {
        return nativeDump(str);
    }

    public native void stop();

    public StackTracer(int i16, long j16) {
        this.f34437h = new b0(this);
        String property = System.getProperty("java.vm.version");
        this.f34434e = Build.VERSION.SDK_INT <= 33 && (property != null && property.startsWith("2"));
        long j17 = f34433i;
        if (j16 < j17) {
            j.f("StackTracer", "IntervalUs(%d) should not less than %d", Long.valueOf(j16), Long.valueOf(j17));
            this.f34435f = j17;
        } else {
            this.f34435f = j16;
        }
        this.f34436g = i16;
    }
}
