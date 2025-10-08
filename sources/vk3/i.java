package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.jq4;
import wq4.kq4;

/* loaded from: classes10.dex */
public class i extends b {

    /* renamed from: r */
    public final o f383956r;

    /* renamed from: s */
    public kq4 f383957s;

    /* renamed from: t */
    public u0 f383958t;

    public i() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jq4();
        lVar.f66575b = new kq4();
        lVar.f66577d = 1280;
        lVar.f66576c = "/cgi-bin/mmpay-bin/operation_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f383956r = lVar.a();
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitOperation", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        kq4 kq4Var = (kq4) ((o) v0Var).f66621b.f66604a;
        this.f383957s = kq4Var;
        m2.j("MicroMsg.NetSceneBankRemitOperation", "retcode: %s, retmsg: %s", Integer.valueOf(kq4Var.f403355d), this.f383957s.f403356e);
        if (!this.f200674i && !this.f200675m) {
            m2.j("MicroMsg.NetSceneBankRemitOperation", "min_poundage: %s, max_amount: %s", Integer.valueOf(this.f383957s.f403357f), Integer.valueOf(this.f383957s.f403358g));
            if (this.f383957s.f403357f >= 0) {
                j1.u().d().x(y2.USERINFO_WALLET_BANK_REMIT_MIN_POUNDAGE_INT_SYNC, Integer.valueOf(this.f383957s.f403357f));
            }
            if (this.f383957s.f403358g > 0) {
                j1.u().d().x(y2.USERINFO_WALLET_BANK_REMIT_MAX_TRANSFER_AMOUNT_INT_SYNC, Integer.valueOf(this.f383957s.f403358g));
            }
            if (!x8.K0(this.f383957s.f403361m)) {
                j1.u().d().x(y2.USERINFO_WALLET_BANK_REMIT_PAYLIST_STRING_SYNC, this.f383957s.f403361m);
            }
        }
        u0 u0Var = this.f383958t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        kq4 kq4Var = (kq4) ((o) v0Var).f66621b.f66604a;
        this.f200671f = kq4Var.f403355d;
        this.f200673h = kq4Var.f403356e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383958t = u0Var;
        return dispatch(sVar, this.f383956r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1280;
    }
}
