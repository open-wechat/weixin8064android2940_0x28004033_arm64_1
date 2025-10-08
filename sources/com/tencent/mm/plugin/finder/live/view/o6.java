package com.tencent.mm.plugin.finder.live.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o6 {

    /* renamed from: d, reason: collision with root package name */
    public static final o6 f110184d;

    /* renamed from: e, reason: collision with root package name */
    public static final o6 f110185e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o6[] f110186f;

    static {
        o6 o6Var = new o6("Bottom", 0);
        f110184d = o6Var;
        o6 o6Var2 = new o6("Top", 1);
        f110185e = o6Var2;
        o6[] o6VarArr = {o6Var, o6Var2};
        f110186f = o6VarArr;
        wh5.b.a(o6VarArr);
    }

    public o6(String str, int i16) {
    }

    public static o6 valueOf(String str) {
        return (o6) Enum.valueOf(o6.class, str);
    }

    public static o6[] values() {
        return (o6[]) f110186f.clone();
    }
}
