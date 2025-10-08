package com.tencent.mm.plugin.appbrand.jsapi.media;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class g7 implements h7 {

    /* renamed from: e, reason: collision with root package name */
    public static final f7 f76976e;

    /* renamed from: f, reason: collision with root package name */
    public static final g7 f76977f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g7[] f76978g;

    /* renamed from: d, reason: collision with root package name */
    public final int f76979d;

    static {
        g7 g7Var = new g7("FRONT", 0, 1);
        f76977f = g7Var;
        g7[] g7VarArr = {g7Var, new g7("BACK", 1, 2)};
        f76978g = g7VarArr;
        wh5.b.a(g7VarArr);
        f76976e = new f7(null);
    }

    public g7(String str, int i16, int i17) {
        this.f76979d = i17;
    }

    public static g7 valueOf(String str) {
        return (g7) Enum.valueOf(g7.class, str);
    }

    public static g7[] values() {
        return (g7[]) f76978g.clone();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.h7
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.h7
    public int h() {
        return this.f76979d;
    }
}
