package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class d3 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final /* synthetic */ f3 f66509d;

    public d3(f3 f3Var) {
        this.f66509d = f3Var;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        f3 f3Var = this.f66509d;
        if (f3Var.f66534g != 2) {
            f3Var.f66536i.d();
            f3Var.f66534g = 1;
            c3.a(f3Var.f66538n, f3Var.f66539o, i17, i18, str, f3Var.f66537m, f3Var.f66532e);
        } else {
            Integer numValueOf = Integer.valueOf(f3Var.f66532e.hashCode());
            Integer numValueOf2 = Integer.valueOf(f3Var.f66537m.f66623d);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RunCgi", "Has been callback by protect:%d func:%d time:%d [%d,%d,%s]", numValueOf, numValueOf2, Long.valueOf(System.currentTimeMillis() - f3Var.f66533f), Integer.valueOf(i17), Integer.valueOf(i18), str);
        }
        f3Var.f66531d.onSceneEnd(i17, i18, str, f3Var.f66532e);
        Integer numValueOf3 = Integer.valueOf(f3Var.f66532e.hashCode());
        Integer numValueOf4 = Integer.valueOf(f3Var.f66537m.f66623d);
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RunCgi", "onGYNetEnd:%d func:%d time:%d [%d,%d,%s]", numValueOf3, numValueOf4, Long.valueOf(System.currentTimeMillis() - f3Var.f66533f), Integer.valueOf(i17), Integer.valueOf(i18), str);
    }
}
