package jz1;

import bv4.n0;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.c3;
import wq4.fh;
import wq4.ji4;
import wq4.nh5;
import wq4.v13;
import wq4.w13;
import wq4.x13;
import wq4.zp;
import yy0.j1;

/* loaded from: classes11.dex */
public class b0 extends v implements b {

    /* renamed from: g */
    public final v0 f284822g;

    /* renamed from: h */
    public long f284823h = -1;

    /* renamed from: i */
    public float f284824i = 0.5f;

    /* renamed from: m */
    public byte[] f284825m = null;

    /* renamed from: n */
    public byte[] f284826n = null;

    public b0(int i16, int i17, String str, String str2, byte[] bArr, v13 v13Var) {
        f fVar = new f();
        this.f284822g = fVar;
        g gVar = (g) fVar.getReqObj();
        w13 w13Var = gVar.f284838a;
        w13Var.f413061f = v.f284879f;
        w13Var.f413059d = 1;
        w13Var.f413060e = i16;
        w13Var.f413063h = i17;
        w13Var.f413064i = str;
        w13Var.f413065m = str2;
        w13Var.f413066n = com.tencent.mm.protobuf.g.b(bArr);
        gVar.f284838a.f413067o = com.tencent.mm.protobuf.g.b(v13Var.toByteArrayOrNull());
    }

    @Override // jz1.v
    public int K(com.tencent.mm.network.s sVar, u0 u0Var) {
        return dispatch(sVar, this.f284822g, this);
    }

    @Override // jz1.v
    public ji4 L(v0 v0Var) {
        return ((h) v0Var.getRespObj()).f284839a.f413912f;
    }

    @Override // jz1.v
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        byte[] bArrD;
        int i19;
        int i26;
        if (i17 == 0 && i18 == 0) {
            h hVar = (h) v0Var.getRespObj();
            x13 x13Var = hVar.f284839a;
            this.f284823h = x13Var.f413910d;
            this.f284824i = x13Var.f413915i;
            com.tencent.mm.protobuf.g gVar = x13Var.f413911e;
            if (gVar != null) {
                this.f284825m = gVar.f181696a;
            }
            com.tencent.mm.protobuf.g gVar2 = x13Var.f413914h;
            if (gVar2 != null) {
                this.f284826n = gVar2.f181696a;
            }
            fh fhVar = x13Var.f413913g;
            if (fhVar != null) {
                nh5 nh5Var = fhVar.f399075g;
                byte[] bArrD2 = null;
                if (nh5Var == null || (i26 = nh5Var.f405658d) <= 0) {
                    bArrD = null;
                } else {
                    m2.j("MicroMsg.NetSceneGetBioConfigRsa", "summersafecdn onGYNetEnd cdnrule:%d", Integer.valueOf(i26));
                    bArrD = j1.d(hVar.f284839a.f413913g.f399075g);
                }
                nh5 nh5Var2 = hVar.f284839a.f413913g.f399076h;
                if (nh5Var2 != null && (i19 = nh5Var2.f405658d) > 0) {
                    m2.j("MicroMsg.NetSceneGetBioConfigRsa", "summersafecdn onGYNetEnd safecdnrule:%d", Integer.valueOf(i19));
                    bArrD2 = j1.d(hVar.f284839a.f413913g.f399076h);
                }
                xv.u uVar = (xv.u) n0.c(xv.u.class);
                fh fhVar2 = hVar.f284839a.f413913g;
                zp zpVar = fhVar2.f399072d;
                zp zpVar2 = fhVar2.f399073e;
                zp zpVar3 = fhVar2.f399074f;
                zp zpVar4 = fhVar2.f399077i;
                ((wv.a) uVar).getClass();
                c3.Ka().g(zpVar, zpVar2, zpVar3, bArrD, bArrD2, zpVar4, "");
            }
            Object[] objArr = new Object[3];
            objArr[0] = Long.valueOf(this.f284823h);
            byte[] bArr2 = this.f284825m;
            objArr[1] = Integer.valueOf(bArr2 != null ? bArr2.length : 0);
            objArr[2] = Float.valueOf(this.f284824i);
            m2.j("MicroMsg.NetSceneGetBioConfigRsa", "hy: get bio config: bioId: %s, bioConfigSize: %d ratio:%s", objArr);
        }
        this.f284880e.onSceneEnd(i17, i18, str, this);
    }

    @Override // jz1.v
    public void N(String str) {
        ((g) this.f284822g.getReqObj()).f284838a.f413061f = str;
    }

    @Override // jz1.b
    public float c() {
        float f16 = this.f284824i;
        if (f16 <= 0.0f || f16 > 1.0f) {
            this.f284824i = 0.5f;
        }
        return this.f284824i;
    }

    @Override // jz1.b
    public byte[] d() {
        return this.f284825m;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 733;
    }

    @Override // jz1.b
    public long h() {
        return this.f284823h;
    }

    @Override // jz1.b
    public byte[] r() {
        return this.f284826n;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
    }
}
