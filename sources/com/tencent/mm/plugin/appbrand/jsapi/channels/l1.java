package com.tencent.mm.plugin.appbrand.jsapi.channels;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l1 {

    /* renamed from: e, reason: collision with root package name */
    public static final k1 f75718e;

    /* renamed from: f, reason: collision with root package name */
    public static final l1 f75719f;

    /* renamed from: g, reason: collision with root package name */
    public static final l1 f75720g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l1[] f75721h;

    /* renamed from: d, reason: collision with root package name */
    public final int f75722d;

    static {
        l1 l1Var = new l1("OpenResult", 0, 0);
        f75719f = l1Var;
        l1 l1Var2 = new l1("NavigateBackResult", 1, 1);
        f75720g = l1Var2;
        l1[] l1VarArr = {l1Var, l1Var2};
        f75721h = l1VarArr;
        wh5.b.a(l1VarArr);
        f75718e = new k1(null);
    }

    public l1(String str, int i16, int i17) {
        this.f75722d = i17;
    }

    public static l1 valueOf(String str) {
        return (l1) Enum.valueOf(l1.class, str);
    }

    public static l1[] values() {
        return (l1[]) f75721h.clone();
    }
}
