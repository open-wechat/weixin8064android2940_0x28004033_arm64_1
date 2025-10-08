package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class m1 {

    /* renamed from: e, reason: collision with root package name */
    public static final m1 f73492e;

    /* renamed from: f, reason: collision with root package name */
    public static final m1 f73493f;

    /* renamed from: g, reason: collision with root package name */
    public static final m1 f73494g;

    /* renamed from: h, reason: collision with root package name */
    public static final m1 f73495h;

    /* renamed from: i, reason: collision with root package name */
    public static final m1 f73496i;

    /* renamed from: m, reason: collision with root package name */
    public static final m1 f73497m;

    /* renamed from: n, reason: collision with root package name */
    public static final m1 f73498n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ m1[] f73499o;

    /* renamed from: d, reason: collision with root package name */
    public final int f73500d;

    static {
        m1 m1Var = new m1("SET_MONITORED_BLUETOOTH_DEVICE", 0, 1);
        f73492e = m1Var;
        m1 m1Var2 = new m1("DELETE_MONITORED_BLUETOOTH_DEVICE", 1, 2);
        f73493f = m1Var2;
        m1 m1Var3 = new m1("MONITORED_BLUETOOTH_DEVICE_FOUND", 2, 3);
        f73494g = m1Var3;
        m1 m1Var4 = new m1("START_WE_APP", 3, 4);
        f73495h = m1Var4;
        m1 m1Var5 = new m1("START_WE_APP_SUCCESS", 4, 5);
        f73496i = m1Var5;
        m1 m1Var6 = new m1("START_WE_APP_FAILURE", 5, 6);
        f73497m = m1Var6;
        m1 m1Var7 = new m1("DISPATCH_ON_MONITORED_BLUETOOTH_DEVICE_FOUND", 6, 7);
        f73498n = m1Var7;
        m1[] m1VarArr = {m1Var, m1Var2, m1Var3, m1Var4, m1Var5, m1Var6, m1Var7};
        f73499o = m1VarArr;
        wh5.b.a(m1VarArr);
    }

    public m1(String str, int i16, int i17) {
        this.f73500d = i17;
    }

    public static m1 valueOf(String str) {
        return (m1) Enum.valueOf(m1.class, str);
    }

    public static m1[] values() {
        return (m1[]) f73499o.clone();
    }
}
