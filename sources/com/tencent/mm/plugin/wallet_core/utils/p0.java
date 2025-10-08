package com.tencent.mm.plugin.wallet_core.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class p0 {

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f170927e;

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f170928f;

    /* renamed from: g, reason: collision with root package name */
    public static final p0 f170929g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p0[] f170930h;

    /* renamed from: d, reason: collision with root package name */
    public final int f170931d;

    static {
        p0 p0Var = new p0("Unknown", 0, 0);
        f170928f = p0Var;
        p0 p0Var2 = new p0("Single", 1, 1);
        p0 p0Var3 = new p0("Chatroom", 2, 2);
        p0 p0Var4 = new p0("Timeline", 3, 3);
        f170929g = p0Var4;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3, p0Var4, new p0("Web", 4, 4), new p0("MiniApp", 5, 5)};
        f170930h = p0VarArr;
        wh5.b.a(p0VarArr);
        f170927e = new o0(null);
    }

    public p0(String str, int i16, int i17) {
        this.f170931d = i17;
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f170930h.clone();
    }
}
