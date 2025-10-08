package mh4;

import wq4.lu6;

/* loaded from: classes.dex */
public class a2 {

    /* renamed from: a, reason: collision with root package name */
    public int f305008a;

    /* renamed from: b, reason: collision with root package name */
    public String f305009b;

    /* renamed from: c, reason: collision with root package name */
    public long f305010c;

    /* renamed from: d, reason: collision with root package name */
    public long f305011d;

    /* renamed from: e, reason: collision with root package name */
    public int f305012e;

    public a2() {
        this.f305008a = 0;
        this.f305009b = "";
        this.f305010c = 0L;
        this.f305011d = 0L;
        this.f305012e = 0;
    }

    public static String a(int i16) {
        return "SearchGuide_" + i16 + "-" + com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public a2(int i16, lu6 lu6Var, int i17) {
        this.f305009b = "";
        this.f305010c = 0L;
        this.f305011d = 0L;
        this.f305012e = 0;
        this.f305008a = i16;
        this.f305009b = lu6Var.f404418d;
        this.f305010c = lu6Var.f404419e;
        this.f305011d = System.currentTimeMillis() / 1000;
        this.f305012e = i17;
    }
}
