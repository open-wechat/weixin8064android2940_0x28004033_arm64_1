package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.d13;
import wq4.e13;

/* loaded from: classes9.dex */
public class q0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254496d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254497e;

    /* renamed from: f */
    public String f254498f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f254499g;

    /* renamed from: h */
    public boolean f254500h;

    public q0(String str, int i16, String str2, String str3, int i17, String str4, String str5, String str6, com.tencent.mm.protobuf.g gVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new d13();
        lVar.f66575b = new e13();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getavailablecard";
        lVar.f66577d = e41.n.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254496d = oVarA;
        d13 d13Var = (d13) oVarA.f66620a.f66594a;
        d13Var.f396957d = str;
        d13Var.f396958e = i16;
        d13Var.f396959f = str2;
        d13Var.f396960g = str3;
        d13Var.f396961h = i17;
        d13Var.f396962i = str4;
        d13Var.f396963m = str5;
        d13Var.f396964n = str6;
        d13Var.f396965o = gVar;
        if ("INVOICE".equalsIgnoreCase(str6)) {
            d13Var.f396966p = 1;
        } else {
            d13Var.f396966p = 0;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254497e = u0Var;
        return dispatch(sVar, this.f254496d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e41.n.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetsceneGetAvailableCard", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        if (i17 == 0 && i18 == 0) {
            e13 e13Var = (e13) this.f254496d.f66621b.f66604a;
            this.f254498f = e13Var.f397834d;
            this.f254499g = e13Var.f397836f;
            this.f254500h = e13Var.f397835e != 0;
        }
        this.f254497e.onSceneEnd(i17, i18, str, this);
    }
}
