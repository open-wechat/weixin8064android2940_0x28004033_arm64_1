package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class f1 {

    /* renamed from: d, reason: collision with root package name */
    public static final f1 f99689d;

    /* renamed from: e, reason: collision with root package name */
    public static final f1 f99690e;

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f99691f;

    /* renamed from: g, reason: collision with root package name */
    public static final f1 f99692g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f1[] f99693h;

    static {
        f1 f1Var = new f1("Unknown", 0);
        f99689d = f1Var;
        f1 f1Var2 = new f1("Finder", 1);
        f99690e = f1Var2;
        f1 f1Var3 = new f1("FinderLive", 2);
        f99691f = f1Var3;
        f1 f1Var4 = new f1("SocialHot", 3);
        f99692g = f1Var4;
        f1[] f1VarArr = {f1Var, f1Var2, f1Var3, f1Var4};
        f99693h = f1VarArr;
        wh5.b.a(f1VarArr);
    }

    public f1(String str, int i16) {
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f99693h.clone();
    }
}
