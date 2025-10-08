package qx;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import gf5.q40;
import gf5.s40;
import java.util.List;

/* loaded from: classes8.dex */
public final class u implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f340819a;

    /* renamed from: b, reason: collision with root package name */
    public final List f340820b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f340821c;

    /* renamed from: d, reason: collision with root package name */
    public di5.l f340822d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f340823e;

    public u(int i16, List reqInfo, boolean z16) {
        kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
        this.f340819a = i16;
        this.f340820b = reqInfo;
        this.f340821c = z16;
        this.f340823e = oh5.h.a(new t(this));
    }

    @Override // qx.g
    public boolean a() {
        return this.f340821c;
    }

    @Override // qx.g
    public int b() {
        return this.f340819a;
    }

    @Override // qx.g
    public int c() {
        return this.f340820b.size();
    }

    @Override // qx.g
    public void d() {
        q40 q40Var = new q40();
        q40Var.f243574e = this.f340819a;
        q40Var.f243575f[3] = true;
        q40Var.f243573d.addAll(this.f340820b);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = q40Var;
        lVar.f66575b = new s40();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_batchgetshopcard";
        lVar.f66577d = 15872;
        ((z30.i) ((x) n0.c(x.class))).aa(lVar.a(), new s(this));
    }

    @Override // qx.g
    public String getCardType() {
        return "shopCard";
    }

    @Override // qx.g
    public String getKey() {
        return (String) ((oh5.n) this.f340823e).getValue();
    }
}
