package com.tencent.mm.plugin.appbrand.launching;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class y5 {

    /* renamed from: e, reason: collision with root package name */
    public static final y5 f80527e;

    /* renamed from: f, reason: collision with root package name */
    public static final y5 f80528f;

    /* renamed from: g, reason: collision with root package name */
    public static final y5 f80529g;

    /* renamed from: h, reason: collision with root package name */
    public static final y5 f80530h;

    /* renamed from: i, reason: collision with root package name */
    public static final y5 f80531i;

    /* renamed from: m, reason: collision with root package name */
    public static final y5 f80532m;

    /* renamed from: n, reason: collision with root package name */
    public static final y5 f80533n;

    /* renamed from: o, reason: collision with root package name */
    public static final y5 f80534o;

    /* renamed from: p, reason: collision with root package name */
    public static final y5 f80535p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ y5[] f80536q;

    /* renamed from: d, reason: collision with root package name */
    public final int f80537d;

    static {
        y5 y5Var = new y5("OK", 0, 0);
        y5 y5Var2 = new y5("FAILED", 1, 101);
        f80527e = y5Var2;
        y5 y5Var3 = new y5("LOCAL_FILE_NOT_FOUND", 2, 102);
        y5 y5Var4 = new y5("CANCEL", 3, 103);
        f80528f = y5Var4;
        y5 y5Var5 = new y5("PKG_INVALID", 4, 105);
        y5 y5Var6 = new y5("SEVER_FILE_NOT_FOUND", 5, 106);
        y5 y5Var7 = new y5("DISK_FULL", 6, 110);
        y5 y5Var8 = new y5("PKG_RECORD_NULL", 7, 111);
        f80529g = y5Var8;
        y5 y5Var9 = new y5("PKG_RECORD_INVALID", 8, 112);
        y5 y5Var10 = new y5("CGI_GET_URL_FAILED", 9, 113);
        y5 y5Var11 = new y5("CGI_GET_URL_FAILED_EXPIRED_VERSION", 10, 114);
        f80530h = y5Var11;
        y5 y5Var12 = new y5("CGI_GET_URL_FAILED_NETWORK", 11, 115);
        f80531i = y5Var12;
        y5 y5Var13 = new y5("CGI_GET_URL_FAILED_EMPTY_URL", 12, 116);
        f80532m = y5Var13;
        y5 y5Var14 = new y5("CGI_GET_URL_FAILED_SERVER_ERROR", 13, 117);
        f80533n = y5Var14;
        y5 y5Var15 = new y5("CGI_GET_URL_FAILED_TIMEOUT", 14, 118);
        f80534o = y5Var15;
        y5 y5Var16 = new y5("ENV_ERR", 15, 120);
        f80535p = y5Var16;
        y5[] y5VarArr = {y5Var, y5Var2, y5Var3, y5Var4, y5Var5, y5Var6, y5Var7, y5Var8, y5Var9, y5Var10, y5Var11, y5Var12, y5Var13, y5Var14, y5Var15, y5Var16};
        f80536q = y5VarArr;
        wh5.b.a(y5VarArr);
    }

    public y5(String str, int i16, int i17) {
        this.f80537d = i17;
    }

    public static y5 valueOf(String str) {
        return (y5) Enum.valueOf(y5.class, str);
    }

    public static y5[] values() {
        return (y5[]) f80536q.clone();
    }
}
