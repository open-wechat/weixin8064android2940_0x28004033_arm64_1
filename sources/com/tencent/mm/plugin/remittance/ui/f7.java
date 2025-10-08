package com.tencent.mm.plugin.remittance.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f7 {

    /* renamed from: d, reason: collision with root package name */
    public static final f7 f148410d;

    /* renamed from: e, reason: collision with root package name */
    public static final f7 f148411e;

    /* renamed from: f, reason: collision with root package name */
    public static final f7 f148412f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f7[] f148413g;

    static {
        f7 f7Var = new f7("Remittance", 0);
        f148410d = f7Var;
        f7 f7Var2 = new f7("BankRemit", 1);
        f148411e = f7Var2;
        f7 f7Var3 = new f7("RemittanceBusi", 2);
        f148412f = f7Var3;
        f7[] f7VarArr = {f7Var, f7Var2, f7Var3};
        f148413g = f7VarArr;
        wh5.b.a(f7VarArr);
    }

    public f7(String str, int i16) {
    }

    public static f7 valueOf(String str) {
        return (f7) Enum.valueOf(f7.class, str);
    }

    public static f7[] values() {
        return (f7[]) f148413g.clone();
    }
}
