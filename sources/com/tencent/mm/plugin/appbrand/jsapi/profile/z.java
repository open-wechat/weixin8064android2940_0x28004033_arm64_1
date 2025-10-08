package com.tencent.mm.plugin.appbrand.jsapi.profile;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: e, reason: collision with root package name */
    public static final y f77944e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f77945f;

    /* renamed from: g, reason: collision with root package name */
    public static final z f77946g;

    /* renamed from: h, reason: collision with root package name */
    public static final z f77947h;

    /* renamed from: i, reason: collision with root package name */
    public static final z f77948i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ z[] f77949m;

    /* renamed from: d, reason: collision with root package name */
    public final int f77950d;

    static {
        z zVar = new z("Success", 0, 0);
        f77945f = zVar;
        z zVar2 = new z("Cancel", 1, 1);
        f77946g = zVar2;
        z zVar3 = new z("FailInternalError", 2, 2);
        f77947h = zVar3;
        z zVar4 = new z("FailOthers", 3, 3);
        f77948i = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        f77949m = zVarArr;
        wh5.b.a(zVarArr);
        f77944e = new y(null);
    }

    public z(String str, int i16, int i17) {
        this.f77950d = i17;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f77949m.clone();
    }
}
