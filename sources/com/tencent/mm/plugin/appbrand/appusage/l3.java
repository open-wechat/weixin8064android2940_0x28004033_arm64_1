package com.tencent.mm.plugin.appbrand.appusage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l3 {

    /* renamed from: e, reason: collision with root package name */
    public static final l3 f72096e;

    /* renamed from: f, reason: collision with root package name */
    public static final l3 f72097f;

    /* renamed from: g, reason: collision with root package name */
    public static final l3 f72098g;

    /* renamed from: h, reason: collision with root package name */
    public static final l3 f72099h;

    /* renamed from: i, reason: collision with root package name */
    public static final l3 f72100i;

    /* renamed from: m, reason: collision with root package name */
    public static final l3 f72101m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ l3[] f72102n;

    /* renamed from: d, reason: collision with root package name */
    public final int f72103d;

    static {
        l3 l3Var = new l3("None", 0, 0);
        f72096e = l3Var;
        l3 l3Var2 = new l3("Timeout", 1, 1);
        f72097f = l3Var2;
        l3 l3Var3 = new l3("ClosePullDown", 2, 2);
        f72098g = l3Var3;
        l3 l3Var4 = new l3("CloseCollectionList", 3, 3);
        f72099h = l3Var4;
        l3 l3Var5 = new l3("History", 4, 4);
        f72100i = l3Var5;
        l3 l3Var6 = new l3("CommUseList", 5, 8);
        f72101m = l3Var6;
        l3[] l3VarArr = {l3Var, l3Var2, l3Var3, l3Var4, l3Var5, l3Var6};
        f72102n = l3VarArr;
        wh5.b.a(l3VarArr);
    }

    public l3(String str, int i16, int i17) {
        this.f72103d = i17;
    }

    public static l3 valueOf(String str) {
        return (l3) Enum.valueOf(l3.class, str);
    }

    public static l3[] values() {
        return (l3[]) f72102n.clone();
    }
}
