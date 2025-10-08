package com.tencent.mm.ui.chatting.gallery;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e8 {

    /* renamed from: d, reason: collision with root package name */
    public static final e8 f188886d;

    /* renamed from: e, reason: collision with root package name */
    public static final e8 f188887e;

    /* renamed from: f, reason: collision with root package name */
    public static final e8 f188888f;

    /* renamed from: g, reason: collision with root package name */
    public static final e8 f188889g;

    /* renamed from: h, reason: collision with root package name */
    public static final e8 f188890h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e8[] f188891i;

    static {
        e8 e8Var = new e8("Online_Play", 0);
        f188886d = e8Var;
        e8 e8Var2 = new e8("Local_Play", 1);
        f188887e = e8Var2;
        e8 e8Var3 = new e8("Local_UnComplete_play", 2);
        f188888f = e8Var3;
        e8 e8Var4 = new e8("WaitDownload_Play", 3);
        f188889g = e8Var4;
        e8 e8Var5 = new e8("UNKNOWN", 4);
        f188890h = e8Var5;
        e8[] e8VarArr = {e8Var, e8Var2, e8Var3, e8Var4, e8Var5};
        f188891i = e8VarArr;
        wh5.b.a(e8VarArr);
    }

    public e8(String str, int i16) {
    }

    public static e8 valueOf(String str) {
        return (e8) Enum.valueOf(e8.class, str);
    }

    public static e8[] values() {
        return (e8[]) f188891i.clone();
    }
}
