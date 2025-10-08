package com.tencent.mm.plugin.exdevice.model;

import wq4.ef6;
import wq4.ff6;

/* loaded from: classes4.dex */
public class s2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93515d;

    /* renamed from: e, reason: collision with root package name */
    public final String f93516e;

    /* renamed from: f, reason: collision with root package name */
    public final String f93517f;

    /* renamed from: g, reason: collision with root package name */
    public final String f93518g;

    /* renamed from: h, reason: collision with root package name */
    public final int f93519h;

    public s2(String str, String str2, String str3, int i16) {
        this.f93518g = str3;
        this.f93516e = str;
        this.f93517f = str2;
        this.f93519h = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93515d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ef6();
        lVar.f66575b = new ff6();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/updatemydeviceattr";
        lVar.f66577d = 1263;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ef6 ef6Var = (ef6) oVarA.f66620a.f66594a;
        ef6Var.f398183f = this.f93518g;
        ef6Var.f398182e = this.f93516e;
        ef6Var.f398181d = this.f93517f;
        ef6Var.f398184g = this.f93519h;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1263;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f93515d.onSceneEnd(i17, i18, str, this);
    }
}
