package org.libpag;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* loaded from: classes13.dex */
class d extends Handler {

    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final b f321651a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f321652b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f321653c = false;

        public a(b bVar) {
            this.f321651a = bVar;
        }

        public boolean a(Handler handler, long j16) {
            if (!handler.post(this)) {
                return false;
            }
            synchronized (this) {
                if (j16 > 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis() + j16;
                    while (!this.f321652b) {
                        long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                        if (jUptimeMillis2 <= 0) {
                            this.f321653c = true;
                            return false;
                        }
                        try {
                            wait(jUptimeMillis2);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else {
                    while (!this.f321652b) {
                        try {
                            wait();
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                return true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f321651a.run();
                synchronized (this) {
                    this.f321652b = true;
                    notifyAll();
                    this.f321651a.a(this.f321653c);
                }
            } catch (Throwable th6) {
                synchronized (this) {
                    this.f321652b = true;
                    notifyAll();
                    this.f321651a.a(this.f321653c);
                    throw th6;
                }
            }
        }
    }

    public interface b extends Runnable {
        void a(boolean z16);
    }

    public d(Looper looper) {
        super(looper);
    }

    public final boolean a(b bVar, long j16) {
        if (bVar == null) {
            throw new IllegalArgumentException("runnable must not be null");
        }
        if (j16 < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        }
        if (Looper.myLooper() != getLooper()) {
            return new a(bVar).a(this, j16);
        }
        bVar.run();
        return true;
    }
}
