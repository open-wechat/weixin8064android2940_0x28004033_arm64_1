package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class l2 {

    /* renamed from: d, reason: collision with root package name */
    public static final l2 f99903d;

    /* renamed from: e, reason: collision with root package name */
    public static final l2 f99904e;

    /* renamed from: f, reason: collision with root package name */
    public static final l2 f99905f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l2[] f99906g;

    static {
        l2 l2Var = new l2("Default", 0);
        f99903d = l2Var;
        l2 l2Var2 = new l2("NewLife", 1);
        l2 l2Var3 = new l2("LongVideo", 2);
        f99904e = l2Var3;
        l2 l2Var4 = new l2("K1k", 3);
        f99905f = l2Var4;
        l2[] l2VarArr = {l2Var, l2Var2, l2Var3, l2Var4};
        f99906g = l2VarArr;
        wh5.b.a(l2VarArr);
    }

    public l2(String str, int i16) {
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f99906g.clone();
    }
}
