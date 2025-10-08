package com.tencent.mm.plugin.scanner.model;

import wq4.qk;
import wq4.rk;
import wq4.uk;

/* loaded from: classes4.dex */
public class k0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149637d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f149638e;

    /* renamed from: f, reason: collision with root package name */
    public final int f149639f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f149640g = false;

    public k0(int i16, String str, int i17, int i18, int i19, uk ukVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qk();
        lVar.f66575b = new rk();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/bizscanbarcode";
        lVar.f66577d = 1061;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149638e = oVarA;
        qk qkVar = (qk) oVarA.f66620a.f66594a;
        qkVar.f408340d = i16;
        qkVar.f408341e = str;
        qkVar.f408342f = K(i19);
        qkVar.f408343g = i18;
        qkVar.f408344h = ukVar;
        this.f149639f = i17;
    }

    public final int K(int i16) {
        if (i16 == 1 || i16 == 9) {
            return 3;
        }
        if (i16 != 99) {
            return (i16 == 5 || i16 == 6 || i16 == 13 || i16 == 14 || i16 == 16 || i16 == 17) ? 1 : 0;
        }
        return 2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149637d = u0Var;
        return dispatch(sVar, this.f149638e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1061;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f149637d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        String str;
        qk qkVar = (qk) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (qkVar.f408340d >= 0 && (str = qkVar.f408341e) != null && str.length() > 0) {
            return com.tencent.mm.modelbase.p1.EOk;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.NetSceneScanBarcode", "securityVerificationChecked failed, Type = " + qkVar.f408340d + ", Barcode = %s" + qkVar.f408341e, null);
        return com.tencent.mm.modelbase.p1.EFailed;
    }

    public k0(String str, String str2, int i16, int i17, int i18, uk ukVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qk();
        lVar.f66575b = new rk();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/bizscanbarcode";
        lVar.f66577d = 1061;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149638e = oVarA;
        qk qkVar = (qk) oVarA.f66620a.f66594a;
        qkVar.f408340d = com.tencent.mm.plugin.scanner.i1.a(str);
        qkVar.f408341e = str2;
        qkVar.f408342f = K(i18);
        qkVar.f408343g = i17;
        qkVar.f408344h = ukVar;
        this.f149639f = i16;
    }
}
