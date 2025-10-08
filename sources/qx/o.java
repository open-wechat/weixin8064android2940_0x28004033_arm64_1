package qx;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import gf5.v40;
import gf5.w40;

/* loaded from: classes4.dex */
public final class o implements g {

    /* renamed from: a, reason: collision with root package name */
    public final cn4.e f340806a;

    /* renamed from: b, reason: collision with root package name */
    public di5.l f340807b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f340808c;

    /* renamed from: d, reason: collision with root package name */
    public final int f340809d;

    public o(cn4.e reqInfo, int i16) {
        kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
        this.f340806a = reqInfo;
        this.f340809d = i16;
        this.f340808c = oh5.h.a(new n(this));
    }

    @Override // qx.g
    public boolean a() {
        return false;
    }

    @Override // qx.g
    public int b() {
        return this.f340809d;
    }

    @Override // qx.g
    public int c() {
        return 1;
    }

    @Override // qx.g
    public void d() {
        v40 v40Var = new v40();
        cn4.e eVar = this.f340806a;
        v40Var.f245249e = eVar.s();
        boolean[] zArr = v40Var.f245252h;
        zArr[3] = true;
        v40Var.f245250f = eVar.k();
        zArr[4] = true;
        v40Var.f245251g = eVar.m();
        zArr[5] = true;
        v40Var.f245253q2 = this.f340809d;
        zArr[6] = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = v40Var;
        lVar.f66575b = new w40();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getecjumpinfo";
        lVar.f66577d = 13462;
        ((z30.i) ((x) n0.c(x.class))).aa(lVar.a(), new m(this));
    }

    @Override // qx.g
    public String getCardType() {
        return "BulkBuyCard";
    }

    @Override // qx.g
    public String getKey() {
        return (String) ((oh5.n) this.f340808c).getValue();
    }
}
