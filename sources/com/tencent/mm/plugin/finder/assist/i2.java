package com.tencent.mm.plugin.finder.assist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class i2 {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f96752d;

    /* renamed from: e, reason: collision with root package name */
    public static final i2 f96753e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i2[] f96754f;

    static {
        i2 i2Var = new i2("Trailing", 0);
        f96752d = i2Var;
        i2 i2Var2 = new i2("Leading", 1);
        f96753e = i2Var2;
        i2[] i2VarArr = {i2Var, i2Var2};
        f96754f = i2VarArr;
        wh5.b.a(i2VarArr);
    }

    public i2(String str, int i16) {
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) f96754f.clone();
    }
}
