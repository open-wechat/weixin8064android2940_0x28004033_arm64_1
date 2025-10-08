package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l3 {

    /* renamed from: f, reason: collision with root package name */
    public static final k3 f85522f;

    /* renamed from: g, reason: collision with root package name */
    public static final l3 f85523g;

    /* renamed from: h, reason: collision with root package name */
    public static final l3 f85524h;

    /* renamed from: i, reason: collision with root package name */
    public static final l3 f85525i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ l3[] f85526m;

    /* renamed from: d, reason: collision with root package name */
    public final String f85527d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f85528e;

    static {
        l3 l3Var = new l3("APP", 0, "app", false, 2, null);
        f85523g = l3Var;
        l3 l3Var2 = new l3("GAME", 1, "game", false, 2, null);
        f85524h = l3Var2;
        l3 l3Var3 = new l3("NODE", 2, "node", true);
        f85525i = l3Var3;
        l3[] l3VarArr = {l3Var, l3Var2, l3Var3};
        f85526m = l3VarArr;
        wh5.b.a(l3VarArr);
        f85522f = new k3(null);
    }

    public l3(String str, int i16, String str2, boolean z16) {
        this.f85527d = str2;
        this.f85528e = z16;
    }

    public static l3 valueOf(String str) {
        return (l3) Enum.valueOf(l3.class, str);
    }

    public static l3[] values() {
        return (l3[]) f85526m.clone();
    }

    public /* synthetic */ l3(String str, int i16, String str2, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, (i17 & 2) != 0 ? false : z16);
    }
}
