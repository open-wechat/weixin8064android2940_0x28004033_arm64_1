package ri;

import com.tencent.matrix.trace.tracer.SignalAnrTracer;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f346095d;

    public w(CountDownLatch countDownLatch) {
        this.f346095d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchFieldException, SecurityException {
        SignalAnrTracer.f34432v = System.currentTimeMillis();
        vi.j.c("SignalAnrTracer", "onANRDumped", new Object[0]);
        String strA = si.f.a();
        SignalAnrTracer.f34429s = strA;
        vi.j.c("SignalAnrTracer", "onANRDumped, stackTrace = %s, duration = %d", strA, Long.valueOf(System.currentTimeMillis() - SignalAnrTracer.f34432v));
        StringBuilder sb6 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/cgroup")));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb6.append(line);
                    sb6.append("\n");
                } finally {
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        SignalAnrTracer.f34428r = sb6.toString();
        vi.j.c("SignalAnrTracer", "onANRDumped, read cgroup duration = %d", Long.valueOf(System.currentTimeMillis() - SignalAnrTracer.f34432v));
        SignalAnrTracer.f34419f = si.a.h();
        vi.j.c("SignalAnrTracer", "onANRDumped, isInterestingToUser duration = %d", Long.valueOf(System.currentTimeMillis() - SignalAnrTracer.f34432v));
        SignalAnrTracer.i(true);
        this.f346095d.countDown();
    }
}
