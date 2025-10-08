package b44;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public enum d implements Choreographer.FrameCallback {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public Choreographer f11947d;

    /* renamed from: e, reason: collision with root package name */
    public long f11948e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f11949f = 0;

    /* renamed from: g, reason: collision with root package name */
    public double f11950g = 0.0d;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11951h = false;

    /* renamed from: i, reason: collision with root package name */
    public final Object f11952i = new Object();

    d() {
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        long millis = TimeUnit.NANOSECONDS.toMillis(j16);
        long j17 = this.f11948e;
        if (j17 > 0) {
            long j18 = millis - j17;
            this.f11949f = this.f11949f + 1;
            if (j18 > 500) {
                this.f11950g = (r2 * 1000) / j18;
                this.f11948e = millis;
                this.f11949f = 0;
            }
        } else {
            this.f11948e = millis;
        }
        if (this.f11951h) {
            h().postFrameCallback(this);
        }
    }

    public final Choreographer h() {
        if (this.f11947d == null) {
            synchronized (this) {
                if (this.f11947d == null) {
                    if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                        new Handler(Looper.getMainLooper()).post(new c(this));
                        try {
                            synchronized (this.f11952i) {
                                this.f11952i.wait();
                            }
                        } catch (InterruptedException unused) {
                        }
                    } else {
                        this.f11947d = Choreographer.getInstance();
                    }
                }
            }
        }
        return this.f11947d;
    }
}
