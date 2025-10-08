package com.tencent.mm.plugin.websearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class g1 {

    /* renamed from: d, reason: collision with root package name */
    public static final g1 f171527d;

    /* renamed from: e, reason: collision with root package name */
    public static final g1 f171528e;

    /* renamed from: f, reason: collision with root package name */
    public static final g1 f171529f;

    /* renamed from: g, reason: collision with root package name */
    public static final g1 f171530g;

    /* renamed from: h, reason: collision with root package name */
    public static final g1 f171531h;

    /* renamed from: i, reason: collision with root package name */
    public static final g1 f171532i;

    /* renamed from: m, reason: collision with root package name */
    public static final g1 f171533m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ g1[] f171534n;

    static {
        g1 g1Var = new g1("WSStreamVoiceInputStatus_Default", 0, 0);
        f171527d = g1Var;
        g1 g1Var2 = new g1("WSStreamVoiceInputStatus_Starting", 1, 1);
        f171528e = g1Var2;
        g1 g1Var3 = new g1("WSStreamVoiceInputStatus_Started", 2, 2);
        f171529f = g1Var3;
        g1 g1Var4 = new g1("WSStreamVoiceInputStatus_Stoping", 3, 3);
        f171530g = g1Var4;
        g1 g1Var5 = new g1("WSStreamVoiceInputStatus_Stoped", 4, 4);
        f171531h = g1Var5;
        g1 g1Var6 = new g1("WSStreamVoiceInputStatus_Canceling", 5, 5);
        f171532i = g1Var6;
        g1 g1Var7 = new g1("WSStreamVoiceInputStatus_Canceled", 6, 6);
        f171533m = g1Var7;
        g1[] g1VarArr = {g1Var, g1Var2, g1Var3, g1Var4, g1Var5, g1Var6, g1Var7};
        f171534n = g1VarArr;
        wh5.b.a(g1VarArr);
    }

    public g1(String str, int i16, int i17) {
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) f171534n.clone();
    }
}
