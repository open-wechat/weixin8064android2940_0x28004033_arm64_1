package lp3;

import com.tencent.mm.modelbase.n1;
import wq4.kg3;
import wq4.lg3;
import wq4.pi6;
import yy0.j1;

/* loaded from: classes4.dex */
public class c0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299080d;

    /* renamed from: e, reason: collision with root package name */
    public lg3 f299081e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f299082f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f299083g;

    public c0(byte[] bArr) {
        this.f299082f = bArr;
    }

    public byte[] K() {
        lg3 lg3Var = this.f299081e;
        if (lg3Var == null || lg3Var.f404044g != 1) {
            return null;
        }
        return lg3Var.f404043f.g();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299080d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        kg3 kg3Var = new kg3();
        byte[] bArr = this.f299082f;
        if (bArr != null) {
            kg3Var.f403095d = j1.a(bArr).f405660f;
        }
        kg3Var.f403096e = this.f299083g;
        lVar.f66574a = kg3Var;
        lg3 lg3Var = new lg3();
        this.f299081e = lg3Var;
        lVar.f66575b = lg3Var;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/getuserauthlist";
        lVar.f66577d = 1146;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1146;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        lg3 lg3Var = (lg3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f299081e = lg3Var;
        pi6 pi6Var = lg3Var.f404041d;
        if (pi6Var != null) {
            i18 = pi6Var.f407393d;
            str = pi6Var.f407394e;
        }
        this.f299080d.onSceneEnd(i17, i18, str, this);
    }

    public c0(byte[] bArr, boolean z16) {
        this(bArr);
        this.f299083g = z16;
    }
}
