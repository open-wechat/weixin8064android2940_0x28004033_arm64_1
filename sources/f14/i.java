package f14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.aa;
import com.tencent.mm.sdk.platformtools.m2;
import i14.g0;
import rg0.j1;
import wq4.qf6;
import wq4.rf6;

/* loaded from: classes8.dex */
public class i extends n1 implements pd5.e, l0 {

    /* renamed from: d */
    public u0 f225677d;

    /* renamed from: e */
    public o f225678e;

    /* renamed from: f */
    public pd5.b f225679f = null;

    @Override // pd5.a
    public void D(pd5.b bVar) {
        this.f225679f = bVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f225677d = u0Var;
        return dispatch(sVar, this.f225678e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return aa.CTRL_INDEX;
    }

    @Override // pd5.a
    public void k(Object obj) {
        pd5.c cVar = (pd5.c) obj;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qf6();
        lVar.f66575b = new rf6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/updatesoterask";
        lVar.f66577d = aa.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f225678e = oVarA;
        qf6 qf6Var = (qf6) oVarA.f66620a.f66594a;
        qf6Var.f408247f = aa.CTRL_INDEX;
        String str = cVar.f326685b;
        qf6Var.f408245d = str;
        String str2 = cVar.f326684a;
        qf6Var.f408246e = str2;
        m2.j("MicroMsg.NetSceneUploadSoterASK", "keyJson: %s, signature: %s", str2, str);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUploadSoterASK", "MicroMsg.NetSceneUploadSoterASK errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f225677d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        g0.f266253b = str;
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneUploadSoterASK", "netscene upload soter ask successfully", null);
            pd5.b bVar = this.f225679f;
            if (bVar != null) {
                bVar.a(new pd5.d(true));
                return;
            }
            return;
        }
        m2.e("MicroMsg.NetSceneUploadSoterASK", "netscene upload soter ask failed", null);
        pd5.b bVar2 = this.f225679f;
        if (bVar2 != null) {
            bVar2.a(new pd5.d(false));
        }
    }

    @Override // pd5.a
    public void z() {
        j1.d().g(this);
    }
}
