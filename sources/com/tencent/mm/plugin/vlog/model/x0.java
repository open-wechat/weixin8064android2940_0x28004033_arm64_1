package com.tencent.mm.plugin.vlog.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class x0 {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f165709d;

    /* renamed from: e, reason: collision with root package name */
    public static final x0 f165710e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x0[] f165711f;

    static {
        x0 x0Var = new x0("CENTER_CROP", 0);
        f165709d = x0Var;
        x0 x0Var2 = new x0("CENTER_INSIDE", 1);
        f165710e = x0Var2;
        x0[] x0VarArr = {x0Var, x0Var2, new x0("VERTICAL_DISPLAY", 2), new x0("NOT_SCALE", 3)};
        f165711f = x0VarArr;
        wh5.b.a(x0VarArr);
    }

    public x0(String str, int i16) {
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) f165711f.clone();
    }
}
