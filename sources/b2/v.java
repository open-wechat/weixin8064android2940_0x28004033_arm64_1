package b2;

/* loaded from: classes12.dex */
public final class v {
    public v(kotlin.jvm.internal.i iVar) {
    }

    public final float a(float[] fArr) {
        float f16 = fArr[0];
        float f17 = fArr[1];
        float f18 = fArr[2];
        float f19 = fArr[3];
        float f26 = fArr[4];
        float f27 = fArr[5];
        float f28 = ((((((f16 * f19) + (f17 * f26)) + (f18 * f27)) - (f19 * f26)) - (f17 * f18)) - (f16 * f27)) * 0.5f;
        return f28 < 0.0f ? -f28 : f28;
    }

    public final boolean b(double d16, di5.l lVar, di5.l lVar2) {
        return Math.abs(((Number) lVar.invoke(Double.valueOf(d16))).doubleValue() - ((Number) lVar2.invoke(Double.valueOf(d16))).doubleValue()) <= 0.001d;
    }
}
