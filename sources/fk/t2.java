package fk;

import android.os.SystemClock;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class t2 extends v2 {

    /* renamed from: n, reason: collision with root package name */
    public final e4 f230116n;

    /* renamed from: o, reason: collision with root package name */
    public long f230117o;

    /* renamed from: p, reason: collision with root package name */
    public long f230118p;

    public t2(w2 w2Var, q0 q0Var, int i16, V8Function v8Function, V8Array v8Array, boolean z16, long j16) {
        super(w2Var, q0Var, i16, v8Function, v8Array, z16, j16);
        this.f230116n = new e4(w2Var.f230162d, (d4) new s2(this, w2Var, q0Var), false);
    }

    @Override // fk.u2
    public void a() {
        this.f230116n.d();
        b();
    }

    @Override // fk.v2
    public void e() {
        e4 e4Var = this.f230116n;
        long j16 = this.f230150h;
        e4Var.c(j16, j16);
    }

    @Override // fk.v2, java.lang.Runnable
    public void run() {
        if (d()) {
            c(this.f230152m);
            if (d()) {
                if (!this.f230151i) {
                    b();
                    return;
                }
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long j16 = this.f230117o;
                if (0 == j16) {
                    this.f230117o = jElapsedRealtimeNanos - this.f230118p;
                } else {
                    this.f230117o = ((j16 + jElapsedRealtimeNanos) - this.f230118p) / 2;
                }
                long millis = TimeUnit.NANOSECONDS.toMillis(this.f230117o);
                long j17 = this.f230150h;
                long j18 = j17 - millis;
                if (j18 > 0) {
                    j17 = j18;
                }
                this.f230116n.c(j17, j17);
            }
        }
    }
}
