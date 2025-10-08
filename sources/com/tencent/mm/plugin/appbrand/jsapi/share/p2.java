package com.tencent.mm.plugin.appbrand.jsapi.share;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class p2 {

    /* renamed from: e, reason: collision with root package name */
    public static final o2 f78312e;

    /* renamed from: f, reason: collision with root package name */
    public static final p2 f78313f;

    /* renamed from: g, reason: collision with root package name */
    public static final p2 f78314g;

    /* renamed from: h, reason: collision with root package name */
    public static final p2 f78315h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ p2[] f78316i;

    /* renamed from: d, reason: collision with root package name */
    public final int f78317d;

    static {
        p2 p2Var = new p2("SUCCESS", 0, 0);
        f78313f = p2Var;
        p2 p2Var2 = new p2("CANCEL", 1, 1);
        f78314g = p2Var2;
        p2 p2Var3 = new p2("FAIL", 2, 2);
        f78315h = p2Var3;
        p2[] p2VarArr = {p2Var, p2Var2, p2Var3};
        f78316i = p2VarArr;
        wh5.b.a(p2VarArr);
        f78312e = new o2(null);
    }

    public p2(String str, int i16, int i17) {
        this.f78317d = i17;
    }

    public static p2 valueOf(String str) {
        return (p2) Enum.valueOf(p2.class, str);
    }

    public static p2[] values() {
        return (p2[]) f78316i.clone();
    }
}
