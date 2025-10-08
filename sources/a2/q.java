package a2;

import java.util.List;

/* loaded from: classes12.dex */
public final class q {
    public q(kotlin.jvm.internal.i iVar) {
    }

    public static r a(q qVar, List colors, float f16, float f17, int i16, int i17, Object obj) {
        float f18 = (i17 & 2) != 0 ? 0.0f : f16;
        float f19 = (i17 & 4) != 0 ? Float.POSITIVE_INFINITY : f17;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        qVar.getClass();
        kotlin.jvm.internal.o.g(colors, "colors");
        return new i0(colors, null, z1.f.a(0.0f, f18), z1.f.a(0.0f, f19), i18, null);
    }
}
