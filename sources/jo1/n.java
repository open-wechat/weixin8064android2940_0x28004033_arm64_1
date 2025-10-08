package jo1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import rd5.t0;

/* loaded from: classes10.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public Future f281589a;

    /* renamed from: b, reason: collision with root package name */
    public Future f281590b;

    /* renamed from: c, reason: collision with root package name */
    public CancellationSignal f281591c;

    /* renamed from: d, reason: collision with root package name */
    public long f281592d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f281593e;

    public void a(boolean z16) {
        Future future = this.f281589a;
        Future future2 = this.f281590b;
        CancellationSignal cancellationSignal = this.f281591c;
        if (future != null && (future.cancel(false) || z16)) {
            this.f281589a = null;
        }
        if (future2 != null && (future2.cancel(false) || z16)) {
            this.f281590b = null;
        }
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
            this.f281591c = null;
        }
    }

    public abstract Object b(CancellationSignal cancellationSignal, boolean z16);

    public Object c(CancellationSignal cancellationSignal) {
        Future futureE = this.f281589a;
        Future future = this.f281590b;
        if (futureE == null || futureE.isCancelled()) {
            futureE = e();
            this.f281589a = futureE;
        } else if (future != null && future.isDone() && !future.isCancelled()) {
            this.f281589a = future;
            this.f281590b = null;
            futureE = future;
        }
        try {
            if (cancellationSignal == null) {
                return futureE.get();
            }
            while (true) {
                try {
                    return futureE.get(100L, TimeUnit.MILLISECONDS);
                } catch (TimeoutException unused) {
                    cancellationSignal.throwIfCanceled();
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.PreloadTask", e16, "Cannot get list result", new Object[0]);
            return null;
        }
    }

    public void d() {
        Future future = this.f281589a;
        Future future2 = this.f281590b;
        if (future == null || future.isCancelled()) {
            this.f281589a = e();
        } else if (future.isDone()) {
            if (future2 == null || future2.isCancelled()) {
                this.f281590b = e();
            }
        }
    }

    public final Future e() {
        final CancellationSignal cancellationSignal = new CancellationSignal();
        this.f281591c = cancellationSignal;
        this.f281592d = System.currentTimeMillis();
        return ((t0) t0.f344539d).c(new Callable() { // from class: jo1.n$$a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                n nVar = this.f281594d;
                return nVar.b(cancellationSignal, nVar.f281593e);
            }
        });
    }
}
