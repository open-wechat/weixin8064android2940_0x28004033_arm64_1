package w0;

import android.widget.Magnifier;

/* loaded from: classes12.dex */
public final class v2 extends t2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(Magnifier magnifier) {
        super(magnifier);
        kotlin.jvm.internal.o.g(magnifier, "magnifier");
    }

    @Override // w0.t2, w0.r2
    public void a(long j16, long j17, float f16) {
        boolean zIsNaN = Float.isNaN(f16);
        Magnifier magnifier = this.f388053a;
        if (!zIsNaN) {
            magnifier.setZoom(f16);
        }
        if (z1.f.c(j17)) {
            magnifier.show(z1.e.c(j16), z1.e.d(j16), z1.e.c(j17), z1.e.d(j17));
        } else {
            magnifier.show(z1.e.c(j16), z1.e.d(j16));
        }
    }
}
