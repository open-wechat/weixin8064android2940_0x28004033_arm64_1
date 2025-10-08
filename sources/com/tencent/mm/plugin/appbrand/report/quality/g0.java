package com.tencent.mm.plugin.appbrand.report.quality;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class g0 {

    /* renamed from: f, reason: collision with root package name */
    public static final f0 f83110f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g0[] f83111g;

    /* renamed from: d, reason: collision with root package name */
    public final int f83112d;

    /* renamed from: e, reason: collision with root package name */
    public final z f83113e;

    static {
        final b0 b0Var = b0.f83066a;
        g0 g0Var = new g0("AppServiceV8Lite", 0, 1, new z(b0Var) { // from class: com.tencent.mm.plugin.appbrand.report.quality.w

            /* renamed from: a, reason: collision with root package name */
            public final oh5.g f83287a;

            {
                kotlin.jvm.internal.o.g(b0Var, "enableResolver");
                this.f83287a = oh5.h.a(new v(b0Var));
            }

            @Override // com.tencent.mm.plugin.appbrand.report.quality.z
            public boolean isEnable() {
                return ((Boolean) ((oh5.n) this.f83287a).getValue()).booleanValue();
            }
        });
        final c0 c0Var = c0.f83084a;
        g0[] g0VarArr = {g0Var, new g0("XWebV8Lite", 1, 2, new z(c0Var) { // from class: com.tencent.mm.plugin.appbrand.report.quality.w

            /* renamed from: a, reason: collision with root package name */
            public final oh5.g f83287a;

            {
                kotlin.jvm.internal.o.g(c0Var, "enableResolver");
                this.f83287a = oh5.h.a(new v(c0Var));
            }

            @Override // com.tencent.mm.plugin.appbrand.report.quality.z
            public boolean isEnable() {
                return ((Boolean) ((oh5.n) this.f83287a).getValue()).booleanValue();
            }
        }), new g0("VideoUseSysPlayer", 2, 4, d0.f83087a), new g0("AppServiceV8SnapshotMarkNotNeed", 3, 8, e0.f83096a)};
        f83111g = g0VarArr;
        wh5.b.a(g0VarArr);
        f83110f = new f0(null);
    }

    public g0(String str, int i16, int i17, z zVar) {
        this.f83112d = i17;
        this.f83113e = zVar;
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) f83111g.clone();
    }
}
