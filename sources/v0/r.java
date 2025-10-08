package v0;

/* loaded from: classes12.dex */
public abstract class r {
    public static q a(float f16, float f17, long j16, long j17, boolean z16, int i16, Object obj) {
        return new q(p3.f377572a, Float.valueOf(f16), new s((i16 & 2) != 0 ? 0.0f : f17), (i16 & 4) != 0 ? Long.MIN_VALUE : j16, (i16 & 8) == 0 ? j17 : Long.MIN_VALUE, (i16 & 16) != 0 ? false : z16);
    }

    public static q b(q qVar, float f16, float f17, long j16, long j17, boolean z16, int i16, Object obj) {
        float fFloatValue = (i16 & 1) != 0 ? ((Number) qVar.getValue()).floatValue() : f16;
        float f18 = (i16 & 2) != 0 ? ((s) qVar.f377583f).f377602a : f17;
        long j18 = (i16 & 4) != 0 ? qVar.f377584g : j16;
        long j19 = (i16 & 8) != 0 ? qVar.f377585h : j17;
        boolean z17 = (i16 & 16) != 0 ? qVar.f377586i : z16;
        kotlin.jvm.internal.o.g(qVar, "<this>");
        return new q(qVar.f377581d, Float.valueOf(fFloatValue), new s(f18), j18, j19, z17);
    }

    public static final v c(v2 v2Var, Object obj) {
        kotlin.jvm.internal.o.g(v2Var, "<this>");
        v vVar = (v) ((w2) v2Var).f377644a.invoke(obj);
        kotlin.jvm.internal.o.g(vVar, "<this>");
        return vVar.c();
    }
}
