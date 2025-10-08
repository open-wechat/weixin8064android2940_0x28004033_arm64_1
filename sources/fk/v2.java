package fk;

import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;

/* loaded from: classes8.dex */
public class v2 extends u2 implements Runnable {

    /* renamed from: h */
    public final long f230150h;

    /* renamed from: i */
    public final boolean f230151i;

    /* renamed from: m */
    public final V8Array f230152m;

    public v2(w2 w2Var, q0 q0Var, int i16, V8Function v8Function, V8Array v8Array, boolean z16, long j16) {
        super(w2Var, q0Var, i16, v8Function);
        this.f230150h = j16;
        this.f230151i = z16;
        this.f230152m = v8Array;
    }

    @Override // fk.u2
    public void b() {
        this.f230124g.f230161c.remove(this.f230123f);
        this.f230122e.release();
        this.f230152m.release();
    }

    public void e() throws InterruptedException {
        a aVar = (a) this.f230121d.f230072b;
        aVar.c();
        aVar.f229917b.g(this, this.f230150h, false);
    }

    public void run() throws InterruptedException {
        if (d()) {
            c(this.f230152m);
            if (d()) {
                if (this.f230151i) {
                    e();
                } else {
                    b();
                }
            }
        }
    }
}
