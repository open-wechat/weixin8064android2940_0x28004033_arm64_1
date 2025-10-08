package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* loaded from: classes8.dex */
public final class o1 extends Enum {

    /* renamed from: e */
    public static final n1 f73512e;

    /* renamed from: f */
    public static final o1 f73513f;

    /* renamed from: g */
    public static final o1 f73514g;

    /* renamed from: h */
    public static final o1 f73515h;

    /* renamed from: i */
    public static final o1 f73516i;

    /* renamed from: m */
    public static final /* synthetic */ o1[] f73517m;

    /* renamed from: d */
    public final int f73518d;

    static {
        o1 o1Var = new o1(NetstatsParserPatterns.TYPE_FOREGROUND_PATTERN, 0, 0);
        f73513f = o1Var;
        o1 o1Var2 = new o1("BACKGROUND", 1, 1);
        f73514g = o1Var2;
        o1 o1Var3 = new o1("SUSPEND", 2, 2);
        f73515h = o1Var3;
        o1 o1Var4 = new o1("NOT_ALIVE", 3, 3);
        f73516i = o1Var4;
        o1[] o1VarArr = {o1Var, o1Var2, o1Var3, o1Var4};
        f73517m = o1VarArr;
        wh5.b.a(o1VarArr);
        f73512e = new n1(null);
    }

    public o1(String str, int i16, int i17) {
        super(str, i16);
        this.f73518d = i17;
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) f73517m.clone();
    }
}
