package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class i2 {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f99788d;

    /* renamed from: e, reason: collision with root package name */
    public static final i2 f99789e;

    /* renamed from: f, reason: collision with root package name */
    public static final i2 f99790f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ i2[] f99791g;

    static {
        i2 i2Var = new i2("PageSelect", 0);
        f99788d = i2Var;
        i2 i2Var2 = new i2("LifeCycle", 1);
        f99789e = i2Var2;
        i2 i2Var3 = new i2("VASActivity", 2);
        f99790f = i2Var3;
        i2[] i2VarArr = {i2Var, i2Var2, i2Var3};
        f99791g = i2VarArr;
        wh5.b.a(i2VarArr);
    }

    public i2(String str, int i16) {
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) f99791g.clone();
    }
}
