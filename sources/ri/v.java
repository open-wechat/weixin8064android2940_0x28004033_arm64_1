package ri;

import com.tencent.matrix.trace.tracer.SignalAnrTracer;

/* loaded from: classes11.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f346094d;

    public v(boolean z16) {
        this.f346094d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f346094d;
        boolean z17 = SignalAnrTracer.f34419f;
        int i16 = 0;
        while (i16 < 40) {
            i16++;
            try {
                if (SignalAnrTracer.h()) {
                    SignalAnrTracer.k(true, z16);
                    return;
                }
                Thread.sleep(500L);
            } catch (Throwable th6) {
                vi.j.b("SignalAnrTracer", "checkErrorStateCycle error, e : " + th6.getMessage(), new Object[0]);
                return;
            }
        }
    }
}
