package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.eclipsesource.mmv8.Platform;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a2 {

    /* renamed from: e, reason: collision with root package name */
    public static final a2 f88816e;

    /* renamed from: f, reason: collision with root package name */
    public static final a2 f88817f;

    /* renamed from: g, reason: collision with root package name */
    public static final a2 f88818g;

    /* renamed from: h, reason: collision with root package name */
    public static final a2 f88819h;

    /* renamed from: i, reason: collision with root package name */
    public static final a2 f88820i;

    /* renamed from: m, reason: collision with root package name */
    public static final a2 f88821m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a2[] f88822n;

    /* renamed from: d, reason: collision with root package name */
    public final String f88823d;

    static {
        a2 a2Var = new a2("JS", 0, "JS");
        f88816e = a2Var;
        a2 a2Var2 = new a2("CSS", 1, "CSS");
        f88817f = a2Var2;
        a2 a2Var3 = new a2("HTML", 2, "HTML");
        f88818g = a2Var3;
        a2 a2Var4 = new a2("WXA_PKG", 3, "WXA_PKG");
        f88819h = a2Var4;
        a2 a2Var5 = new a2("WX_PREFETCH_CONFIG_FILE", 4, "WX_PREFETCH_CONFIG_FILE");
        f88820i = a2Var5;
        a2 a2Var6 = new a2("UNKNOWN", 5, Platform.UNKNOWN);
        f88821m = a2Var6;
        a2[] a2VarArr = {a2Var, a2Var2, a2Var3, a2Var4, a2Var5, a2Var6};
        f88822n = a2VarArr;
        wh5.b.a(a2VarArr);
    }

    public a2(String str, int i16, String str2) {
        this.f88823d = str2;
    }

    public static a2 valueOf(String str) {
        return (a2) Enum.valueOf(a2.class, str);
    }

    public static a2[] values() {
        return (a2[]) f88822n.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f88823d;
    }
}
