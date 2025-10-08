package com.tencent.mm.plugin.textstatus.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j7 {

    /* renamed from: d, reason: collision with root package name */
    public static final j7 f164083d;

    /* renamed from: e, reason: collision with root package name */
    public static final j7 f164084e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j7[] f164085f;

    static {
        j7 j7Var = new j7("NORMAL", 0);
        f164083d = j7Var;
        j7 j7Var2 = new j7("BIG_EMOJI", 1);
        f164084e = j7Var2;
        j7[] j7VarArr = {j7Var, j7Var2};
        f164085f = j7VarArr;
        wh5.b.a(j7VarArr);
    }

    public j7(String str, int i16) {
    }

    public static j7 valueOf(String str) {
        return (j7) Enum.valueOf(j7.class, str);
    }

    public static j7[] values() {
        return (j7[]) f164085f.clone();
    }
}
