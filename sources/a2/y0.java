package a2;

import android.graphics.Paint;
import android.graphics.Shader;

/* loaded from: classes12.dex */
public abstract class y0 extends r {

    /* renamed from: b, reason: collision with root package name */
    public Shader f780b;

    /* renamed from: c, reason: collision with root package name */
    public long f781c;

    public y0() {
        super(null);
        int i16 = z1.k.f441027d;
        this.f781c = z1.k.f441026c;
    }

    @Override // a2.r
    public final void a(long j16, n0 p16, float f16) {
        kotlin.jvm.internal.o.g(p16, "p");
        Shader shaderB = this.f780b;
        if (shaderB == null || !z1.k.a(this.f781c, j16)) {
            shaderB = b(j16);
            this.f780b = shaderB;
            this.f781c = j16;
        }
        g gVar = (g) p16;
        Paint paint = gVar.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        long jB = a0.b(paint.getColor());
        long j17 = y.f769b;
        if (!y.c(jB, j17)) {
            gVar.e(j17);
        }
        if (!kotlin.jvm.internal.o.b(gVar.f715c, shaderB)) {
            gVar.h(shaderB);
        }
        Paint paint2 = gVar.f713a;
        kotlin.jvm.internal.o.g(paint2, "<this>");
        if (((float) paint2.getAlpha()) / 255.0f == f16) {
            return;
        }
        gVar.c(f16);
    }

    public abstract Shader b(long j16);
}
