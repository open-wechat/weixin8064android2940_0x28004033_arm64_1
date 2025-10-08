package cj5;

/* loaded from: classes14.dex */
public final class k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f24309d;

    /* renamed from: a, reason: collision with root package name */
    public final n0 f24310a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f24311b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24312c;

    static {
        sj5.c cVar = h0.f24294a;
        oh5.f configuredKotlinVersion = oh5.f.f319895h;
        kotlin.jvm.internal.o.g(configuredKotlinVersion, "configuredKotlinVersion");
        i0 i0Var = h0.f24297d;
        oh5.f fVar = i0Var.f24301b;
        w0 globalReportLevel = (fVar == null || fVar.f319899g - configuredKotlinVersion.f319899g > 0) ? i0Var.f24300a : i0Var.f24302c;
        kotlin.jvm.internal.o.g(globalReportLevel, "globalReportLevel");
        f24309d = new k0(new n0(globalReportLevel, globalReportLevel == w0.f24370f ? null : globalReportLevel, null, 4, null), j0.f24304d);
    }

    public k0(n0 jsr305, di5.l getReportLevelForAnnotation) {
        kotlin.jvm.internal.o.g(jsr305, "jsr305");
        kotlin.jvm.internal.o.g(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f24310a = jsr305;
        this.f24311b = getReportLevelForAnnotation;
        this.f24312c = jsr305.f24320d || getReportLevelForAnnotation.invoke(h0.f24294a) == w0.f24369e;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f24310a + ", getReportLevelForAnnotation=" + this.f24311b + ')';
    }
}
