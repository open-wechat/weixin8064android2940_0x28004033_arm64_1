package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public abstract class a4 {
    public static final boolean a(float f16, float f17, long j16, float f18, float f19) {
        float f26 = f16 - f18;
        float f27 = f17 - f19;
        float fB = z1.a.b(j16);
        float fC = z1.a.c(j16);
        return ((f26 * f26) / (fB * fB)) + ((f27 * f27) / (fC * fC)) <= 1.0f;
    }
}
