package jz1;

import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.jb5;
import wq4.ji4;
import wq4.kb5;

/* loaded from: classes4.dex */
public class s extends v implements c {

    /* renamed from: g, reason: collision with root package name */
    public final v0 f284874g;

    /* renamed from: h, reason: collision with root package name */
    public String f284875h = "";

    public s(long j16, String str, String str2) {
        d dVar = new d();
        this.f284874g = dVar;
        jb5 jb5Var = ((i) dVar.getReqObj()).f284840a;
        jb5Var.f402253g = v.f284879f;
        jb5Var.f402250d = j16;
        jb5Var.f402251e = str;
        jb5Var.f402252f = str2;
    }

    @Override // jz1.v
    public int K(com.tencent.mm.network.s sVar, u0 u0Var) {
        v0 v0Var = this.f284874g;
        return dispatch(sVar, v0Var, this);
    }

    @Override // jz1.v
    public ji4 L(v0 v0Var) {
        return ((j) v0Var.getRespObj()).f284841a.f403022e;
    }

    @Override // jz1.v
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        kb5 kb5Var;
        j jVar = (j) v0Var.getRespObj();
        if (i17 == 0 && i18 == 0) {
            kb5 kb5Var2 = jVar.f284841a;
            int i19 = kb5Var2.f403023f;
            boolean z16 = i19 == 0;
            this.f284875h = kb5Var2.f403021d;
            m2.j("MicroMsg.NetSceneFaceRegFaceRsa", "hy: is verify ok: %b, youtuRet; %d, has random pwd: %b", Boolean.valueOf(z16), Integer.valueOf(jVar.f284841a.f403023f), Boolean.valueOf(true ^ x8.K0(this.f284875h)));
            i18 = i19;
        } else if (jVar != null && (kb5Var = jVar.f284841a) != null && kb5Var.f403023f != 0) {
            m2.j("MicroMsg.NetSceneFaceRegFaceRsa", "hy: has detail ret. use", null);
            i18 = jVar.f284841a.f403023f;
        }
        this.f284880e.onSceneEnd(i17, i18, str, this);
    }

    @Override // jz1.v
    public void N(String str) {
        ((i) this.f284874g.getReqObj()).f284840a.f402253g = str;
    }

    @Override // jz1.c
    public boolean f() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 930;
    }

    @Override // jz1.c
    public String p() {
        return this.f284875h;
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
