package ri;

import android.os.Build;
import com.tencent.matrix.trace.tracer.StackTracer;

/* loaded from: classes11.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StackTracer f346007d;

    public b0(StackTracer stackTracer) {
        this.f346007d = stackTracer;
    }

    @Override // java.lang.Runnable
    public void run() {
        StackTracer stackTracer = this.f346007d;
        Thread threadCurrentThread = Thread.currentThread();
        StackTracer stackTracer2 = this.f346007d;
        if (!stackTracer.nativeInit(threadCurrentThread, stackTracer2.f34435f, stackTracer2.f34436g, Build.VERSION.SDK_INT)) {
            vi.j.c("StackTracer", "native init failed!", new Object[0]);
            this.f346007d.f();
            return;
        }
        vi.j.c("StackTracer", "native init complete!", new Object[0]);
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34152u) {
            this.f346007d.onProcessForeground();
        } else {
            this.f346007d.onProcessBackground();
        }
    }
}
