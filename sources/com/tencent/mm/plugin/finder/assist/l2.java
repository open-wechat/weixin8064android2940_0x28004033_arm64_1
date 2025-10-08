package com.tencent.mm.plugin.finder.assist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l2 {

    /* renamed from: e, reason: collision with root package name */
    public static final l2 f96858e;

    /* renamed from: f, reason: collision with root package name */
    public static final l2 f96859f;

    /* renamed from: g, reason: collision with root package name */
    public static final l2 f96860g;

    /* renamed from: h, reason: collision with root package name */
    public static final l2 f96861h;

    /* renamed from: i, reason: collision with root package name */
    public static final l2 f96862i;

    /* renamed from: m, reason: collision with root package name */
    public static final l2 f96863m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ l2[] f96864n;

    /* renamed from: d, reason: collision with root package name */
    public final int f96865d;

    static {
        l2 l2Var = new l2("None", 0, 0);
        f96858e = l2Var;
        l2 l2Var2 = new l2("Member", 1, 1);
        f96859f = l2Var2;
        l2 l2Var3 = new l2("Follow", 2, 2);
        f96860g = l2Var3;
        l2 l2Var4 = new l2("OrderCount", 3, 3);
        f96861h = l2Var4;
        l2 l2Var5 = new l2("InteractionCount", 4, 4);
        f96862i = l2Var5;
        l2 l2Var6 = new l2("Author", 5, 5);
        l2 l2Var7 = new l2("PoiInteraction", 6, 6);
        f96863m = l2Var7;
        l2[] l2VarArr = {l2Var, l2Var2, l2Var3, l2Var4, l2Var5, l2Var6, l2Var7};
        f96864n = l2VarArr;
        wh5.b.a(l2VarArr);
    }

    public l2(String str, int i16, int i17) {
        this.f96865d = i17;
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f96864n.clone();
    }
}
