package com.tencent.mm.plugin.account.ui;

/* loaded from: classes13.dex */
public class w5 extends rw4.k {

    /* renamed from: i, reason: collision with root package name */
    public static w5 f69911i;

    /* renamed from: b, reason: collision with root package name */
    public String f69912b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f69913c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f69914d = null;

    /* renamed from: e, reason: collision with root package name */
    public String f69915e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f69916f = null;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f69917g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f69918h = 0;

    public static String c() {
        w5 w5Var = f69911i;
        if (w5Var != null) {
            return w5Var.f69912b;
        }
        return null;
    }

    public static String d() {
        w5 w5Var = f69911i;
        if (w5Var != null) {
            return w5Var.f69913c;
        }
        return null;
    }

    @Override // rw4.k
    public void a() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69914d)) {
            rg0.j1.d().g(new com.tencent.mm.modelsimple.v0(this.f69912b, this.f69913c, this.f350381a.getSecCodeType(), "", "", "", 0, "", false, false));
        } else {
            rg0.j1.d().g(new com.tencent.mm.modelsimple.v0(this.f69912b, this.f69914d, this.f350381a.getSecCodeType(), "", "", "", 0, "", false, true));
        }
    }

    @Override // rw4.k
    public void b() {
    }
}
