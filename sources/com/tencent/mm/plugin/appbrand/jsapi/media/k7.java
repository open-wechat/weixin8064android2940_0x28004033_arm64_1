package com.tencent.mm.plugin.appbrand.jsapi.media;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class k7 implements h7 {

    /* renamed from: e, reason: collision with root package name */
    public static final j7 f77065e;

    /* renamed from: f, reason: collision with root package name */
    public static final k7 f77066f;

    /* renamed from: g, reason: collision with root package name */
    public static final k7 f77067g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k7[] f77068h;

    /* renamed from: d, reason: collision with root package name */
    public final int f77069d;

    static {
        k7 k7Var = new k7("ALBUM", 0, 1);
        f77066f = k7Var;
        k7 k7Var2 = new k7("CAMERA", 1, 2);
        f77067g = k7Var2;
        k7[] k7VarArr = {k7Var, k7Var2};
        f77068h = k7VarArr;
        wh5.b.a(k7VarArr);
        f77065e = new j7(null);
    }

    public k7(String str, int i16, int i17) {
        this.f77069d = i17;
    }

    public static k7 valueOf(String str) {
        return (k7) Enum.valueOf(k7.class, str);
    }

    public static k7[] values() {
        return (k7[]) f77068h.clone();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.h7
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.h7
    public int h() {
        return this.f77069d;
    }
}
