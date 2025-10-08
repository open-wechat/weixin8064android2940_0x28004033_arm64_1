package com.tencent.mm.plugin.lite.jsapi.comms;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class y5 {

    /* renamed from: d, reason: collision with root package name */
    public static final y5 f135218d;

    /* renamed from: e, reason: collision with root package name */
    public static final y5 f135219e;

    /* renamed from: f, reason: collision with root package name */
    public static final y5 f135220f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y5[] f135221g;

    static {
        y5 y5Var = new y5("SUCCESS", 0, 0);
        f135218d = y5Var;
        y5 y5Var2 = new y5("CANCEL", 1, 1);
        f135219e = y5Var2;
        y5 y5Var3 = new y5("FAIL", 2, 2);
        f135220f = y5Var3;
        y5[] y5VarArr = {y5Var, y5Var2, y5Var3};
        f135221g = y5VarArr;
        wh5.b.a(y5VarArr);
    }

    public y5(String str, int i16, int i17) {
    }

    public static y5 valueOf(String str) {
        return (y5) Enum.valueOf(y5.class, str);
    }

    public static y5[] values() {
        return (y5[]) f135221g.clone();
    }
}
