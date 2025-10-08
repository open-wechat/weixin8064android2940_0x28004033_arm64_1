package kf4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.d1;
import rg0.j1;
import wq4.ou4;
import wq4.pu4;

/* loaded from: classes4.dex */
public class b extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f289117d;

    /* renamed from: e, reason: collision with root package name */
    public final o f289118e;

    /* renamed from: f, reason: collision with root package name */
    public String f289119f;

    /* renamed from: g, reason: collision with root package name */
    public int f289120g = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        l lVar = new l();
        ou4 ou4Var = new ou4();
        j1.i();
        Object objM = j1.u().d().m(y2.USERINFO_HAD_SHOW_WALLET_MULTI_WALLET_GUIDE_BOOLEAN, Boolean.FALSE);
        ou4Var.f406814d = objM != null ? ((Boolean) objM).booleanValue() : 0;
        lVar.f66574a = ou4Var;
        lVar.f66575b = new pu4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibggetjumpurl";
        lVar.f66577d = 1564;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f289118e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f289117d = u0Var;
        return dispatch(sVar, this.f289118e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1564;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneIbgPayGetJumpUrl", "hy: get ibg jump url raw net errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        pu4 pu4Var = (pu4) ((o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneIbgPayGetJumpUrl", "hy: get ibg pay jump url. biz_errcode: %d, biz_errmsg: %s", Integer.valueOf(pu4Var.f407652d), pu4Var.f407653e);
            str = pu4Var.f407653e;
            i18 = pu4Var.f407652d;
            this.f289119f = pu4Var.f407654f;
            this.f289120g = pu4Var.f407655g;
        } else {
            m2.e("MicroMsg.NetSceneIbgPayGetJumpUrl", "hy: get ibg pay jump url failed", null);
            this.f289119f = null;
        }
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.kkk);
        }
        this.f289117d.onSceneEnd(i17, i18, str, this);
    }
}
