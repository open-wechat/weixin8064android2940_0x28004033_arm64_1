package kw4;

/* loaded from: classes10.dex */
public final class o extends b {
    public o(float f16, float f17, p pVar, int i16, kotlin.jvm.internal.i iVar) {
        float f18 = (i16 & 1) != 0 ? 0.0f : f16;
        float f19 = (i16 & 2) != 0 ? 0.0f : f17;
        p scaleType = (i16 & 4) != 0 ? m.f294428a : pVar;
        kotlin.jvm.internal.o.g(scaleType, "scaleType");
        this.f294418b = new k(f18, f19, null, scaleType, 4, null);
    }
}
