package com.tencent.mm.plugin.appbrand.appusage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class p6 {

    /* renamed from: d, reason: collision with root package name */
    public static final o6 f72136d;

    /* renamed from: e, reason: collision with root package name */
    public static final p6 f72137e;

    /* renamed from: f, reason: collision with root package name */
    public static final p6 f72138f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p6[] f72139g;

    static {
        p6 p6Var = new p6("ENTRANCE_ID_NONE", 0);
        p6 p6Var2 = new p6("ENTRANCE_ID_NEARBY", 1);
        f72137e = p6Var2;
        p6 p6Var3 = new p6("ENTRANCE_ID_LIVE", 2);
        f72138f = p6Var3;
        p6[] p6VarArr = {p6Var, p6Var2, p6Var3, new p6("ENTRANCE_ID_FRIENDS_USING", 3)};
        f72139g = p6VarArr;
        wh5.b.a(p6VarArr);
        f72136d = new o6(null);
    }

    public p6(String str, int i16) {
    }

    public static p6 valueOf(String str) {
        return (p6) Enum.valueOf(p6.class, str);
    }

    public static p6[] values() {
        return (p6[]) f72139g.clone();
    }
}
