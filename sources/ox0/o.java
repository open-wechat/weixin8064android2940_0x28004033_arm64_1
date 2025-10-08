package ox0;

import com.tencent.mm.repairer.config.openim.RepairerConfigOpenIMAddContactStrategy;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i4;
import wq4.j4;

/* loaded from: classes4.dex */
public class o extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, o60.s {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322930d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322931e;

    /* renamed from: f */
    public final String f322932f;

    public o(String str, String str2, byte[] bArr) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i4();
        lVar.f66575b = new j4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addopenimcontact";
        lVar.f66577d = i31.a.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322931e = oVarA;
        this.f322932f = str;
        i4 i4Var = (i4) oVarA.f66620a.f66594a;
        i4Var.f401314d = str;
        i4Var.f401315e = str2;
        if (bArr != null && bArr.length > 0) {
            i4Var.f401317g = com.tencent.mm.protobuf.g.b(bArr);
        }
        m2.j("MicroMsg.Openim.NetSceneAddOpenIMContact", "tp_username: %s, antispam_ticket:%s spamContext:%s", str, str2, bArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322930d = u0Var;
        return dispatch(sVar, this.f322931e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i31.a.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int iIntValue = ((Integer) v55.c1.f378898a.c(new RepairerConfigOpenIMAddContactStrategy())).intValue();
        if (iIntValue == 1) {
            i18 = -1;
        }
        m2.j("MicroMsg.Openim.NetSceneAddOpenIMContact", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, tp_username = %s rValue:%s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322932f, Integer.valueOf(iIntValue));
        com.tencent.mm.modelbase.u0 u0Var = this.f322930d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
