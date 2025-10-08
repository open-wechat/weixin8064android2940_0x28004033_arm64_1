package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f3871d;

    public c0(h0 h0Var) {
        this.f3871d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f3871d;
        m2.e("MicroMsg.exdevice.BluetoothLESimpleSession", "Write data timeout, mac=%s, name=%s", ew1.i.f(h0Var.f3883a), ej1.a.c(h0Var.f3884b));
        f0 f0Var = h0Var.f3887e;
        if (f0Var != null) {
            f0Var.b(h0Var.f3883a, false);
        }
        h0Var.f();
    }
}
