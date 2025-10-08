package vl5;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes14.dex */
public class f0 extends bm5.g {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g0 f384470l;

    public f0(g0 g0Var) {
        this.f384470l = g0Var;
    }

    @Override // bm5.g
    public IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // bm5.g
    public void l() {
        g0 g0Var = this.f384470l;
        b bVar = b.CANCEL;
        if (g0Var.d(bVar)) {
            g0Var.f384478d.q(g0Var.f384477c, bVar);
        }
        z zVar = this.f384470l.f384478d;
        synchronized (zVar) {
            long j16 = zVar.f384564t;
            long j17 = zVar.f384563s;
            if (j16 < j17) {
                return;
            }
            zVar.f384563s = j17 + 1;
            zVar.f384565u = System.nanoTime() + 1000000000;
            try {
                ((ScheduledThreadPoolExecutor) zVar.f384558n).execute(new l(zVar, "OkHttp %s ping", zVar.f384554g));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public void m() throws IOException {
        if (j()) {
            throw k(null);
        }
    }
}
