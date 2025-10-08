package com.tencent.mm.plugin.exdevice.model;

import wq4.ch;
import wq4.dh;
import wq4.tl3;

/* loaded from: classes10.dex */
public class f2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93342d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f93343e;

    /* renamed from: f, reason: collision with root package name */
    public final String f93344f;

    /* renamed from: g, reason: collision with root package name */
    public final long f93345g;

    /* renamed from: h, reason: collision with root package name */
    public final String f93346h;

    /* renamed from: i, reason: collision with root package name */
    public final long f93347i;

    public f2(long j16, String str, String str2, long j17) {
        this.f93345g = j16;
        this.f93346h = str;
        this.f93344f = str2;
        this.f93347i = j17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93342d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ch();
        lVar.f66575b = new dh();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/bindunauthdevice";
        lVar.f66577d = 1262;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93343e = oVarA;
        ch chVar = (ch) oVarA.f66620a.f66594a;
        chVar.f396389f = ew1.i.g(this.f93345g);
        chVar.f396388e = this.f93346h;
        chVar.f396387d = this.f93344f;
        chVar.f396390g = this.f93347i;
        return dispatch(sVar, this.f93343e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1262;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2;
        boolean zX0;
        String str3 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBindUnauthDevice", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        if (i17 == 0 && i18 == 0) {
            dh dhVar = (dh) this.f93343e.f66621b.f66604a;
            tl3 tl3Var = dhVar.f397361d;
            if (tl3Var != null) {
                str3 = tl3Var.f410857e;
                str2 = tl3Var.f410856d;
            } else {
                str2 = null;
            }
            if (l3.ya().m1(str2, str3) != null) {
                zX0 = l3.ya().x0(str3, str2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBindUnauthDevice", "delete local deviceinfo : %s, ret : %b", str2, Boolean.valueOf(zX0));
            } else {
                zX0 = true;
            }
            zv1.b bVar = new zv1.b();
            bVar.field_connProto = this.f93344f;
            bVar.field_connStrategy = 1;
            bVar.field_closeStrategy = 1;
            bVar.field_url = "";
            q0.a(bVar, tl3Var, dhVar.f397362e);
            if (bVar.field_mac == 0) {
                bVar.field_mac = this.f93345g;
            }
            if (zX0) {
                l3.ya().insert(bVar);
            } else {
                l3.ya().v1(bVar);
            }
        }
        this.f93342d.onSceneEnd(i17, i18, str, this);
    }
}
