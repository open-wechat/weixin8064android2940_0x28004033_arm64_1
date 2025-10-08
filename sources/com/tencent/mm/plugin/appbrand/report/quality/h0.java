package com.tencent.mm.plugin.appbrand.report.quality;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f83114d;

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f83115e;

    /* renamed from: f, reason: collision with root package name */
    public static final h0 f83116f;

    /* renamed from: g, reason: collision with root package name */
    public static final h0 f83117g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ h0[] f83118h;

    static {
        h0 h0Var = new h0("kAppRoute", 0);
        f83114d = h0Var;
        h0 h0Var2 = new h0("kInitReady", 1);
        f83115e = h0Var2;
        h0 h0Var3 = new h0("kInitReadyDoubleCheck", 2);
        f83116f = h0Var3;
        h0 h0Var4 = new h0("kPageLeave", 3);
        f83117g = h0Var4;
        h0[] h0VarArr = {h0Var, h0Var2, h0Var3, h0Var4};
        f83118h = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16) {
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f83118h.clone();
    }
}
