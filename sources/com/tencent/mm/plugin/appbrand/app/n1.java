package com.tencent.mm.plugin.appbrand.app;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class n1 {

    /* renamed from: e, reason: collision with root package name */
    public static final n1 f70848e;

    /* renamed from: f, reason: collision with root package name */
    public static final n1 f70849f;

    /* renamed from: g, reason: collision with root package name */
    public static final n1 f70850g;

    /* renamed from: h, reason: collision with root package name */
    public static final n1 f70851h;

    /* renamed from: i, reason: collision with root package name */
    public static final n1 f70852i;

    /* renamed from: m, reason: collision with root package name */
    public static final n1 f70853m;

    /* renamed from: n, reason: collision with root package name */
    public static final n1 f70854n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ n1[] f70855o;

    /* renamed from: d, reason: collision with root package name */
    public final int f70856d;

    static {
        n1 n1Var = new n1("APP_FOREGROUND", 0, 21);
        f70848e = n1Var;
        n1 n1Var2 = new n1("FIRST_SCREEN", 1, 25);
        f70849f = n1Var2;
        n1 n1Var3 = new n1("PULLDOWN_TASK_BAR", 2, 22);
        f70850g = n1Var3;
        n1 n1Var4 = new n1("APPBRAND_LAUNCHER", 3, 23);
        f70851h = n1Var4;
        n1 n1Var5 = new n1("APPBRAND_BINDER_DIED", 4, 24);
        f70852i = n1Var5;
        n1 n1Var6 = new n1("SCAN_WEAPP_QRCODE", 5, 26);
        f70853m = n1Var6;
        n1 n1Var7 = new n1("BEFORE_START_APPBRAND_UI", 6, 27);
        f70854n = n1Var7;
        n1[] n1VarArr = {n1Var, n1Var2, n1Var3, n1Var4, n1Var5, n1Var6, n1Var7};
        f70855o = n1VarArr;
        wh5.b.a(n1VarArr);
    }

    public n1(String str, int i16, int i17) {
        this.f70856d = i17;
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) f70855o.clone();
    }
}
