package cj5;

/* loaded from: classes14.dex */
public final /* synthetic */ class j0 extends kotlin.jvm.internal.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f24304d = new j0();

    public j0() {
        super(1);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.b(h0.class, "compiler.common.jvm");
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.c p06 = (sj5.c) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        sj5.c cVar = h0.f24294a;
        s0.f24360a.getClass();
        s0 configuredReportLevels = r0.f24359b;
        oh5.f fVar = new oh5.f(1, 7, 20);
        kotlin.jvm.internal.o.g(configuredReportLevels, "configuredReportLevels");
        w0 w0Var = (w0) ((jk5.q) ((u0) configuredReportLevels).f24365c).invoke(p06);
        if (w0Var != null) {
            return w0Var;
        }
        u0 u0Var = (u0) h0.f24296c;
        u0Var.getClass();
        i0 i0Var = (i0) ((jk5.q) u0Var.f24365c).invoke(p06);
        if (i0Var == null) {
            return w0.f24369e;
        }
        oh5.f fVar2 = i0Var.f24301b;
        return (fVar2 == null || fVar2.f319899g - fVar.f319899g > 0) ? i0Var.f24300a : i0Var.f24302c;
    }
}
