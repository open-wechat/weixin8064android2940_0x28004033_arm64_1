package h9;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes15.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f259972a;

    /* renamed from: b, reason: collision with root package name */
    public d0 f259973b;

    /* renamed from: c, reason: collision with root package name */
    public IOException f259974c;

    public i0(String str) {
        int i16 = j9.d0.f278579a;
        this.f259972a = Executors.newSingleThreadExecutor(new j9.c0(str));
    }

    public boolean a() {
        return this.f259973b != null;
    }

    public void b() throws IOException {
        IOException iOException;
        IOException iOException2 = this.f259974c;
        if (iOException2 != null) {
            throw iOException2;
        }
        d0 d0Var = this.f259973b;
        if (d0Var != null && (iOException = d0Var.f259959h) != null && d0Var.f259960i > d0Var.f259957f) {
            throw iOException;
        }
    }

    public boolean c(f0 f0Var) {
        d0 d0Var = this.f259973b;
        ExecutorService executorService = this.f259972a;
        boolean z16 = true;
        if (d0Var == null) {
            if (f0Var != null) {
                f0Var.g();
            }
            executorService.shutdown();
            return z16;
        }
        d0Var.b(true);
        if (f0Var != null) {
            executorService.execute(new g0(f0Var));
        }
        z16 = false;
        executorService.shutdown();
        return z16;
    }

    public long d(e0 e0Var, c0 c0Var, int i16) {
        Looper looperMyLooper = Looper.myLooper();
        j9.a.d(looperMyLooper != null);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d0(this, looperMyLooper, e0Var, c0Var, i16, jElapsedRealtime).c(0L);
        return jElapsedRealtime;
    }
}
