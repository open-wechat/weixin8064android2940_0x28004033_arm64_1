package w0;

import android.widget.Magnifier;

/* loaded from: classes12.dex */
public class t2 implements r2 {

    /* renamed from: a, reason: collision with root package name */
    public final Magnifier f388053a;

    public t2(Magnifier magnifier) {
        kotlin.jvm.internal.o.g(magnifier, "magnifier");
        this.f388053a = magnifier;
    }

    @Override // w0.r2
    public void a(long j16, long j17, float f16) {
        this.f388053a.show(z1.e.c(j16), z1.e.d(j16));
    }
}
