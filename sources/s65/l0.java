package s65;

import android.util.Printer;

/* loaded from: classes14.dex */
public final class l0 implements Printer {

    /* renamed from: d */
    public final Printer f352550d;

    public l0(Printer printer) {
        this.f352550d = printer;
    }

    @Override // android.util.Printer
    public void println(String x16) {
        kotlin.jvm.internal.o.g(x16, "x");
        r0.f352612g = true;
        r0 r0Var = r0.f352606a;
        if (r0.f352609d > 0 && System.nanoTime() - r0.f352607b >= 260000000) {
            ((p0) r0.f352614i).invoke();
        }
        if (r0.f352610e > 0 && System.nanoTime() - r0.f352608c >= 50000000) {
            ((q0) r0.f352613h).invoke();
        }
        Printer printer = this.f352550d;
        if (printer != null) {
            printer.println(x16);
        }
    }
}
