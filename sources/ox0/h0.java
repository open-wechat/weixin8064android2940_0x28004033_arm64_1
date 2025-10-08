package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.jk6;
import wq4.kk6;

/* loaded from: classes.dex */
public class h0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, o60.x {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322883d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322884e;

    /* renamed from: f */
    public final String f322885f;

    /* renamed from: g */
    public final String f322886g;

    /* renamed from: h */
    public String f322887h;

    public h0(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jk6();
        lVar.f66575b = new kk6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyopenimcontact";
        lVar.f66577d = p61.h.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322884e = oVarA;
        this.f322885f = str;
        this.f322886g = str2;
        jk6 jk6Var = (jk6) oVarA.f66620a.f66594a;
        jk6Var.f402494d = str;
        jk6Var.f402495e = str2;
        jk6Var.f402496f = i16;
        m2.j("MicroMsg.FreeWifi.NetSceneVerifyOpenIMContact", "tp_username: %s, verify_ticket:%s", str, str2);
    }

    public String K() {
        return this.f322885f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322883d = u0Var;
        return dispatch(sVar, this.f322884e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return p61.h.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.FreeWifi.NetSceneVerifyOpenIMContact", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, tp_username = %s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322885f);
        com.tencent.mm.modelbase.u0 u0Var = this.f322883d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
