package gz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ej0;
import wq4.fj0;

/* loaded from: classes9.dex */
public final class h extends n1 implements l0 {

    /* renamed from: d */
    public u0 f257165d;

    /* renamed from: e */
    public final o f257166e;

    public h(String nickName, String bindMobile, int i16, boolean z16, String extRegUrl, String fileId, String aesKey) {
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(bindMobile, "bindMobile");
        kotlin.jvm.internal.o.g(extRegUrl, "extRegUrl");
        kotlin.jvm.internal.o.g(fileId, "fileId");
        kotlin.jvm.internal.o.g(aesKey, "aesKey");
        l lVar = new l();
        lVar.f66574a = new ej0();
        lVar.f66575b = new fj0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/extreg";
        lVar.f66577d = 5888;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f257166e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegRequest");
        ej0 ej0Var = (ej0) fVar;
        ej0Var.f398226d = nickName;
        ej0Var.f398227e = bindMobile;
        ej0Var.f398228f = i16;
        ej0Var.f398229g = z16 ? 1 : 0;
        ej0Var.f398232m = extRegUrl;
        ej0Var.f398233n = fileId;
        ej0Var.f398234o = aesKey;
        m2.j("MicroMsg.NetSceneExtReg", "fileId:" + fileId + ", aesKey:" + aesKey, null);
    }

    public final void K(String str) {
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f257166e.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegRequest");
        ((ej0) fVar).f398230h = str;
        m2.j("MicroMsg.NetSceneExtReg", "setRegSessionId %s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s autoAuth, u0 callback) {
        kotlin.jvm.internal.o.g(autoAuth, "autoAuth");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f257165d = callback;
        return dispatch(autoAuth, this.f257166e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5888;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        o oVar = (o) rr5;
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegRequest");
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegResponse");
        u0 u0Var = this.f257165d;
        kotlin.jvm.internal.o.d(u0Var);
        u0Var.onSceneEnd(i17, i18, str, this);
        m2.j("MicroMsg.NetSceneExtReg", "errType:" + i17 + ", errCode:" + i18 + ", errType:" + str, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 rr5) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }
}
