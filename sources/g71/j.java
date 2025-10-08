package g71;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: classes8.dex */
public class j implements d {

    /* renamed from: a, reason: collision with root package name */
    public final e f236494a = new h0();

    /* renamed from: b, reason: collision with root package name */
    public final g0 f236495b = new g0(2000);

    /* renamed from: c, reason: collision with root package name */
    public long f236496c;

    /* renamed from: d, reason: collision with root package name */
    public long f236497d;

    /* renamed from: e, reason: collision with root package name */
    public int f236498e;

    public j(Handler handler, c cVar) {
    }

    public synchronized void a(int i16) {
        this.f236496c += i16;
    }

    public synchronized void b() {
        j71.a.a(this.f236498e > 0);
        ((h0) this.f236494a).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((int) (jElapsedRealtime - this.f236497d)) > 0) {
            this.f236495b.a((int) Math.sqrt(this.f236496c), (8000 * r4) / r0);
            Float.isNaN(this.f236495b.b(0.5f));
        }
        int i16 = this.f236498e - 1;
        this.f236498e = i16;
        if (i16 > 0) {
            this.f236497d = jElapsedRealtime;
        }
        this.f236496c = 0L;
    }

    public synchronized void c() {
        if (this.f236498e == 0) {
            ((h0) this.f236494a).getClass();
            this.f236497d = SystemClock.elapsedRealtime();
        }
        this.f236498e++;
    }
}
