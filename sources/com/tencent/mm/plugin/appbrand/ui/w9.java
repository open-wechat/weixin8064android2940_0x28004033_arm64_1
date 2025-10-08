package com.tencent.mm.plugin.appbrand.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class w9 {

    /* renamed from: d, reason: collision with root package name */
    public static final w9 f85079d;

    /* renamed from: e, reason: collision with root package name */
    public static final w9 f85080e;

    /* renamed from: f, reason: collision with root package name */
    public static final w9 f85081f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ w9[] f85082g;

    static {
        w9 w9Var = new w9("Undefined", 0);
        f85079d = w9Var;
        w9 w9Var2 = new w9("MoveTaskToBack", 1);
        f85080e = w9Var2;
        w9 w9Var3 = new w9("Finish", 2);
        f85081f = w9Var3;
        w9[] w9VarArr = {w9Var, w9Var2, w9Var3};
        f85082g = w9VarArr;
        wh5.b.a(w9VarArr);
    }

    public w9(String str, int i16) {
    }

    public static w9 valueOf(String str) {
        return (w9) Enum.valueOf(w9.class, str);
    }

    public static w9[] values() {
        return (w9[]) f85082g.clone();
    }
}
