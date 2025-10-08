package h9;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;

/* loaded from: classes15.dex */
public final class d0 extends Handler implements Runnable {

    /* renamed from: d */
    public final e0 f259955d;

    /* renamed from: e */
    public final c0 f259956e;

    /* renamed from: f */
    public final int f259957f;

    /* renamed from: g */
    public final long f259958g;

    /* renamed from: h */
    public IOException f259959h;

    /* renamed from: i */
    public int f259960i;

    /* renamed from: m */
    public volatile Thread f259961m;

    /* renamed from: n */
    public volatile boolean f259962n;

    /* renamed from: o */
    public final /* synthetic */ i0 f259963o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i0 i0Var, Looper looper, e0 e0Var, c0 c0Var, int i16, long j16) {
        super(looper);
        this.f259963o = i0Var;
        this.f259955d = e0Var;
        this.f259956e = c0Var;
        this.f259957f = i16;
        this.f259958g = j16;
    }

    public void b(boolean z16) {
        this.f259962n = z16;
        this.f259959h = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z16) {
                sendEmptyMessage(1);
            }
        } else {
            this.f259955d.c();
            if (this.f259961m != null) {
                this.f259961m.interrupt();
            }
        }
        if (z16) {
            this.f259963o.f259973b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f259956e.d(this.f259955d, jElapsedRealtime, jElapsedRealtime - this.f259958g, true);
        }
    }

    public void c(long j16) {
        i0 i0Var = this.f259963o;
        j9.a.d(i0Var.f259973b == null);
        i0Var.f259973b = this;
        if (j16 > 0) {
            sendEmptyMessageDelayed(0, j16);
        } else {
            this.f259959h = null;
            i0Var.f259972a.execute(i0Var.f259973b);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.f259962n) {
            return;
        }
        int i16 = message.what;
        if (i16 == 0) {
            this.f259959h = null;
            i0 i0Var = this.f259963o;
            i0Var.f259972a.execute(i0Var.f259973b);
            return;
        }
        if (i16 == 4) {
            throw ((Error) message.obj);
        }
        this.f259963o.f259973b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = jElapsedRealtime - this.f259958g;
        if (this.f259955d.b()) {
            this.f259956e.d(this.f259955d, jElapsedRealtime, j16, false);
            return;
        }
        int i17 = message.what;
        if (i17 == 1) {
            this.f259956e.d(this.f259955d, jElapsedRealtime, j16, false);
            return;
        }
        if (i17 == 2) {
            this.f259956e.o(this.f259955d, jElapsedRealtime, j16);
            return;
        }
        if (i17 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f259959h = iOException;
        int iA = this.f259956e.a(this.f259955d, jElapsedRealtime, j16, iOException);
        if (iA == 3) {
            this.f259963o.f259974c = this.f259959h;
        } else if (iA != 2) {
            this.f259960i = iA != 1 ? 1 + this.f259960i : 1;
            c(Math.min((r1 - 1) * 1000, 5000));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f259961m = Thread.currentThread();
            if (!this.f259955d.b()) {
                this.f259955d.getClass();
                int i16 = j9.d0.f278579a;
                try {
                    this.f259955d.a();
                } catch (Throwable th6) {
                    int i17 = j9.d0.f278579a;
                    throw th6;
                }
            }
            if (this.f259962n) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e16) {
            if (this.f259962n) {
                return;
            }
            obtainMessage(3, e16).sendToTarget();
        } catch (Error e17) {
            if (!this.f259962n) {
                obtainMessage(4, e17).sendToTarget();
            }
            throw e17;
        } catch (InterruptedException unused) {
            j9.a.d(this.f259955d.b());
            if (this.f259962n) {
                return;
            }
            sendEmptyMessage(2);
        } catch (Exception e18) {
            if (this.f259962n) {
                return;
            }
            obtainMessage(3, new h0(e18)).sendToTarget();
        } catch (OutOfMemoryError e19) {
            if (this.f259962n) {
                return;
            }
            obtainMessage(3, new h0(e19)).sendToTarget();
        }
    }
}
