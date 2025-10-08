package com.tencent.mm.plugin.finder.convert;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class x7 {

    /* renamed from: d, reason: collision with root package name */
    public static final x7 f99224d;

    /* renamed from: e, reason: collision with root package name */
    public static final x7 f99225e;

    /* renamed from: f, reason: collision with root package name */
    public static final x7 f99226f;

    /* renamed from: g, reason: collision with root package name */
    public static final x7 f99227g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x7[] f99228h;

    static {
        x7 x7Var = new x7("Click", 0);
        f99224d = x7Var;
        x7 x7Var2 = new x7("NormalLongClick", 1);
        f99225e = x7Var2;
        x7 x7Var3 = new x7("DoubleClick", 2);
        f99226f = x7Var3;
        x7 x7Var4 = new x7("SpeedPlay", 3);
        f99227g = x7Var4;
        x7[] x7VarArr = {x7Var, x7Var2, x7Var3, x7Var4};
        f99228h = x7VarArr;
        wh5.b.a(x7VarArr);
    }

    public x7(String str, int i16) {
    }

    public static x7 valueOf(String str) {
        return (x7) Enum.valueOf(x7.class, str);
    }

    public static x7[] values() {
        return (x7[]) f99228h.clone();
    }
}
