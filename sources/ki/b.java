package ki;

import android.app.Application;
import android.os.Looper;
import com.tencent.matrix.trace.tracer.StackTracer;
import li.c;
import ri.e0;
import ri.m;
import ri.u;
import vi.g;
import vi.j;

/* loaded from: classes11.dex */
public class b extends xh.b {

    /* renamed from: h */
    public final c f289568h;

    /* renamed from: i */
    public ri.c f289569i;

    /* renamed from: m */
    public e0 f289570m;

    /* renamed from: n */
    public m f289571n;

    /* renamed from: o */
    public u f289572o;

    public b(c cVar) {
        this.f289568h = cVar;
    }

    @Override // xh.b, lh.a
    public void a(boolean z16) {
        if (this.f423597f) {
            m mVar = this.f289571n;
            if (mVar != null) {
                mVar.getClass();
            }
            u uVar = this.f289572o;
            if (uVar != null) {
                uVar.getClass();
            }
            ri.c cVar = this.f289569i;
            if (cVar != null) {
                cVar.getClass();
            }
            e0 e0Var = this.f289570m;
            if (e0Var != null) {
                e0Var.a(z16);
            }
        }
    }

    @Override // xh.b
    public String b() {
        return "Trace";
    }

    @Override // xh.b
    public void c(Application application, xh.c cVar) {
        super.c(application, cVar);
        c cVar2 = this.f289568h;
        j.c("Matrix.TracePlugin", "trace plugin init, trace config: %s", cVar2.toString());
        this.f289572o = new u(cVar2);
        this.f289571n = new m(application, cVar2);
        this.f289569i = new ri.c(cVar2);
        this.f289570m = new e0(cVar2);
        new StackTracer(cVar2);
    }

    @Override // xh.b
    public void e() {
        super.e();
        if (!this.f423597f) {
            j.f("Matrix.TracePlugin", "[start] Plugin is unSupported!", new Object[0]);
            return;
        }
        j.f("Matrix.TracePlugin", "start!", new Object[0]);
        a aVar = new a(this);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            aVar.run();
        } else {
            j.f("Matrix.TracePlugin", "start TracePlugin in Thread[%s] but not in mainThread!", Long.valueOf(Thread.currentThread().getId()));
            g.f381928c.post(aVar);
        }
    }
}
