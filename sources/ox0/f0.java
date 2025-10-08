package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.tm5;
import wq4.um5;

/* loaded from: classes5.dex */
public class f0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322869d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322870e;

    /* renamed from: f */
    public final String f322871f;

    public f0(String str, String str2, String str3, int i16) {
        this.f322871f = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tm5();
        lVar.f66575b = new um5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendopenimverifyrequest";
        lVar.f66577d = 243;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322870e = oVarA;
        tm5 tm5Var = (tm5) oVarA.f66620a.f66594a;
        tm5Var.f410875d = str;
        tm5Var.f410876e = str2;
        tm5Var.f410877f = str3;
        tm5Var.f410878g = i16;
        m2.j("MicroMsg.NetSceneSendOpenIMVerifyRequest", "init user:%s anti:%s", str, str3);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322869d = u0Var;
        return dispatch(sVar, this.f322870e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 243;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneSendOpenIMVerifyRequest", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, tp_username = %s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322871f);
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneSendOpenIMVerifyRequest", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        }
        this.f322869d.onSceneEnd(i17, i18, str, this);
    }
}
