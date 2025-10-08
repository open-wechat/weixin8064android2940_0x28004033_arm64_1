package com.tencent.mm.plugin.webview.ui.tools;

import gf5.fz;
import gf5.kb0;
import gf5.lw;

/* loaded from: classes6.dex */
public class cd {

    /* renamed from: a, reason: collision with root package name */
    public String f174001a;

    /* renamed from: b, reason: collision with root package name */
    public String f174002b;

    /* renamed from: c, reason: collision with root package name */
    public String f174003c;

    /* renamed from: d, reason: collision with root package name */
    public String f174004d;

    /* renamed from: e, reason: collision with root package name */
    public String f174005e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f174006f;

    /* renamed from: g, reason: collision with root package name */
    public int f174007g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f174008h;

    /* renamed from: i, reason: collision with root package name */
    public String f174009i;

    /* renamed from: j, reason: collision with root package name */
    public String f174010j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f174011k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f174012l;

    /* renamed from: m, reason: collision with root package name */
    public String f174013m;

    /* renamed from: n, reason: collision with root package name */
    public long f174014n;

    /* renamed from: o, reason: collision with root package name */
    public long f174015o;

    public kb0 a() {
        String strAa;
        String str = this.f174013m;
        if (str == null || str.isEmpty()) {
            strAa = ((vi4.v0) ((vj.l9) bv4.n0.c(vj.l9.class))).aa(this.f174010j);
        } else {
            strAa = com.tencent.mm.sdk.platformtools.x8.z1("id://local/i.html?__biz=%s&mid=%s&idx=%s", this.f174013m, Long.valueOf(this.f174014n), Long.valueOf(this.f174015o));
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
            strAa = com.tencent.mm.sdk.platformtools.z2.a(this.f174010j);
        }
        String str2 = this.f174005e;
        if (str2 == null || str2.isEmpty()) {
            str2 = this.f174003c;
        }
        lw lwVar = new lw();
        lwVar.j(this.f174010j);
        lwVar.f242077f = this.f174004d;
        boolean[] zArr = lwVar.H;
        zArr[3] = true;
        lwVar.f242081m = this.f174001a;
        zArr[7] = true;
        lwVar.f242078g = this.f174002b;
        zArr[4] = true;
        lwVar.i(str2);
        lwVar.f242091w = true;
        zArr[17] = true;
        fz fzVar = new fz();
        fzVar.A(2);
        fzVar.p(lwVar);
        fzVar.z(this.f174004d);
        fzVar.r(this.f174002b);
        fzVar.s(str2);
        fzVar.t(lwVar.f242087s);
        kb0 kb0Var = new kb0();
        kb0Var.j(fzVar);
        kb0Var.g(strAa);
        return kb0Var;
    }
}
