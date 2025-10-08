package com.tencent.mm.ui.chatting.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f190372d;

    /* renamed from: e, reason: collision with root package name */
    public static final j0 f190373e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j0[] f190374f;

    static {
        j0 j0Var = new j0("ABOVE", 0);
        f190372d = j0Var;
        j0 j0Var2 = new j0("BELOW", 1);
        f190373e = j0Var2;
        j0[] j0VarArr = {j0Var, j0Var2};
        f190374f = j0VarArr;
        wh5.b.a(j0VarArr);
    }

    public j0(String str, int i16) {
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f190374f.clone();
    }
}
