package com.tencent.mm.plugin.finder.viewmodel.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class v70 {

    /* renamed from: d, reason: collision with root package name */
    public static final v70 f128074d;

    /* renamed from: e, reason: collision with root package name */
    public static final v70 f128075e;

    /* renamed from: f, reason: collision with root package name */
    public static final v70 f128076f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ v70[] f128077g;

    static {
        v70 v70Var = new v70("NONE", 0);
        f128074d = v70Var;
        v70 v70Var2 = new v70("SHOWING", 1);
        f128075e = v70Var2;
        v70 v70Var3 = new v70("SHOWN", 2);
        f128076f = v70Var3;
        v70[] v70VarArr = {v70Var, v70Var2, v70Var3};
        f128077g = v70VarArr;
        wh5.b.a(v70VarArr);
    }

    public v70(String str, int i16) {
    }

    public static v70 valueOf(String str) {
        return (v70) Enum.valueOf(v70.class, str);
    }

    public static v70[] values() {
        return (v70[]) f128077g.clone();
    }
}
