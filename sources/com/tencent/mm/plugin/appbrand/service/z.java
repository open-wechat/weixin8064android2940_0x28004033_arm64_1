package com.tencent.mm.plugin.appbrand.service;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z {

    /* renamed from: e, reason: collision with root package name */
    public static final z f83651e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f83652f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f83653g;

    /* renamed from: d, reason: collision with root package name */
    public final int f83654d;

    static {
        z zVar = new z("Expose", 0, 1);
        f83651e = zVar;
        z zVar2 = new z("Click", 1, 2);
        f83652f = zVar2;
        z[] zVarArr = {zVar, zVar2};
        f83653g = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16, int i17) {
        this.f83654d = i17;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f83653g.clone();
    }
}
