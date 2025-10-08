package vk3;

import android.util.Base64;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.t;
import wq4.ef5;
import wq4.ff5;
import wq4.n6;

/* loaded from: classes10.dex */
public class m extends b implements t {

    /* renamed from: r */
    public final o f383967r;

    /* renamed from: s */
    public ff5 f383968s;

    /* renamed from: t */
    public u0 f383969t;

    public m(String str, String str2, String str3, int i16, int i17, String str4, int i18, int i19, String str5, String str6, com.tencent.mm.protobuf.g gVar, int i26) {
        Object[] objArr = new Object[3];
        boolean z16 = x8.f182599a;
        objArr[0] = str6 == null ? "" : str6;
        objArr[1] = Base64.encodeToString(gVar.g(), 2);
        objArr[2] = Integer.valueOf(i26);
        m2.j("MicroMsg.NetSceneBankRemitRequestOrder", "unique_id:%s last_transfer_bill_id:%s unpay_type:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ef5();
        lVar.f66575b = new ff5();
        lVar.f66577d = 1380;
        lVar.f66576c = "/cgi-bin/mmpay-bin/request_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383967r = oVarA;
        ef5 ef5Var = (ef5) oVarA.f66620a.f66594a;
        ef5Var.f398169d = str;
        ef5Var.f398170e = str2;
        ef5Var.f398171f = str3;
        ef5Var.f398172g = i16;
        ef5Var.f398173h = i17;
        ef5Var.f398174i = str4;
        ef5Var.f398175m = i18;
        ef5Var.f398176n = i19;
        ef5Var.f398177o = str5;
        ef5Var.f398178p = str6;
        ef5Var.f398179q = gVar;
        ef5Var.f398180r = i26;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitRequestOrder", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ff5 ff5Var = (ff5) ((o) v0Var).f66621b.f66604a;
        this.f383968s = ff5Var;
        m2.j("MicroMsg.NetSceneBankRemitRequestOrder", "retcode: %s, retmsg: %s", Integer.valueOf(ff5Var.f399023d), this.f383968s.f399024e);
        u0 u0Var = this.f383969t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ff5 ff5Var = (ff5) ((o) v0Var).f66621b.f66604a;
        this.f200671f = ff5Var.f399023d;
        this.f200673h = ff5Var.f399024e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public boolean P() {
        n6 n6Var = this.f383968s.f399030n;
        return n6Var == null || n6Var.f405408d != 1;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383969t = u0Var;
        return dispatch(sVar, this.f383967r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1380;
    }
}
