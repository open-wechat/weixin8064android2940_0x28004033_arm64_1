package qx;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import gf5.l40;
import gf5.o40;
import java.util.List;

/* loaded from: classes8.dex */
public final class r implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f340812a;

    /* renamed from: b, reason: collision with root package name */
    public final List f340813b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f340814c;

    /* renamed from: d, reason: collision with root package name */
    public di5.l f340815d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f340816e;

    public r(int i16, List reqInfo, boolean z16) {
        kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
        this.f340812a = i16;
        this.f340813b = reqInfo;
        this.f340814c = z16;
        this.f340816e = oh5.h.a(new q(this));
    }

    @Override // qx.g
    public boolean a() {
        return this.f340814c;
    }

    @Override // qx.g
    public int b() {
        return this.f340812a;
    }

    @Override // qx.g
    public int c() {
        return this.f340813b.size();
    }

    @Override // qx.g
    public void d() {
        l40 l40Var = new l40();
        l40Var.f241859e = this.f340812a;
        l40Var.f241860f[3] = true;
        l40Var.f241858d.addAll(this.f340813b);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = l40Var;
        lVar.f66575b = new o40();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_batchgetproductcard";
        lVar.f66577d = 17166;
        ((z30.i) ((x) n0.c(x.class))).aa(lVar.a(), new p(this));
    }

    @Override // qx.g
    public String getCardType() {
        return "productCard";
    }

    @Override // qx.g
    public String getKey() {
        return (String) ((oh5.n) this.f340816e).getValue();
    }
}
