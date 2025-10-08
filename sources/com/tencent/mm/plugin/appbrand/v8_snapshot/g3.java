package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class g3 {

    /* renamed from: e, reason: collision with root package name */
    public static final g3 f85465e;

    /* renamed from: f, reason: collision with root package name */
    public static final g3 f85466f;

    /* renamed from: g, reason: collision with root package name */
    public static final g3 f85467g;

    /* renamed from: h, reason: collision with root package name */
    public static final g3 f85468h;

    /* renamed from: i, reason: collision with root package name */
    public static final g3 f85469i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ g3[] f85470m;

    /* renamed from: d, reason: collision with root package name */
    public final int f85471d;

    static {
        g3 g3Var = new g3("CreateIsolate", 0, 1);
        f85465e = g3Var;
        g3 g3Var2 = new g3("AllocEmptySubContext", 1, 2);
        f85466f = g3Var2;
        g3 g3Var3 = new g3("BootstrapSubContext", 2, 3);
        f85467g = g3Var3;
        g3 g3Var4 = new g3("AllocSnapshotSubContext", 3, 4);
        f85468h = g3Var4;
        g3 g3Var5 = new g3("BootstrapSnapshotSubContext", 4, 5);
        f85469i = g3Var5;
        g3[] g3VarArr = {g3Var, g3Var2, g3Var3, g3Var4, g3Var5};
        f85470m = g3VarArr;
        wh5.b.a(g3VarArr);
    }

    public g3(String str, int i16, int i17) {
        this.f85471d = i17;
    }

    public static g3 valueOf(String str) {
        return (g3) Enum.valueOf(g3.class, str);
    }

    public static g3[] values() {
        return (g3[]) f85470m.clone();
    }
}
