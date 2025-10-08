package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ae5;
import wq4.zd5;

/* loaded from: classes2.dex */
public class l extends b {

    /* renamed from: r */
    public final o f383965r;

    /* renamed from: s */
    public u0 f383966s;

    public l(String str, String str2, int i16) {
        m2.j("MicroMsg.NetSceneBankRemitReportPayRes", "NetSceneBankRemitReportPayRes() transfer_bill_id:%s unique_id:%s unpay_type:%s", str, str2, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zd5 zd5Var = new zd5();
        zd5Var.f415949d = new com.tencent.mm.protobuf.g(("" + str).getBytes());
        zd5Var.f415950e = str2;
        zd5Var.f415951f = i16;
        lVar.f66574a = zd5Var;
        lVar.f66575b = new ae5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/reportpayres_tsbc";
        lVar.f66577d = 2739;
        this.f383965r = lVar.a();
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitReportPayRes", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f383966s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ae5 ae5Var = (ae5) ((o) v0Var).f66621b.f66604a;
        this.f200671f = ae5Var.f394707d;
        this.f200673h = ae5Var.f394708e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383966s = u0Var;
        return dispatch(sVar, this.f383965r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2739;
    }
}
