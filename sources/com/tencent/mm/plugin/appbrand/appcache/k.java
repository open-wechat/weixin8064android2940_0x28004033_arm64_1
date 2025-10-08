package com.tencent.mm.plugin.appbrand.appcache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final j f71232e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f71233f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f71234g;

    /* renamed from: d, reason: collision with root package name */
    public final int f71235d;

    static {
        k kVar = new k("NONE", 0, -1);
        f71233f = kVar;
        k[] kVarArr = {kVar, new k("NOT_USED", 1, 0), new k("USED", 2, 1)};
        f71234g = kVarArr;
        wh5.b.a(kVarArr);
        f71232e = new j(null);
    }

    public k(String str, int i16, int i17) {
        this.f71235d = i17;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f71234g.clone();
    }
}
