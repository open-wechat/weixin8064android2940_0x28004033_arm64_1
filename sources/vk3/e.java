package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.finder.d0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.v90;
import wq4.w90;

/* loaded from: classes2.dex */
public class e extends b {

    /* renamed from: r, reason: collision with root package name */
    public final o f383940r;

    /* renamed from: s, reason: collision with root package name */
    public w90 f383941s;

    /* renamed from: t, reason: collision with root package name */
    public u0 f383942t;

    /* renamed from: u, reason: collision with root package name */
    public final String f383943u;

    public e(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new v90();
        lVar.f66575b = new w90();
        lVar.f66577d = d0.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmpay-bin/deleterecord_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383940r = oVarA;
        ((v90) oVarA.f66620a.f66594a).f412349d = str;
        this.f383943u = str;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitDeleteRecord", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        w90 w90Var = (w90) ((o) v0Var).f66621b.f66604a;
        this.f383941s = w90Var;
        m2.j("MicroMsg.NetSceneBankRemitDeleteRecord", "retcode: %s, retmsg: %s", Integer.valueOf(w90Var.f413212d), this.f383941s.f413213e);
        u0 u0Var = this.f383942t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        w90 w90Var = (w90) ((o) v0Var).f66621b.f66604a;
        this.f200671f = w90Var.f413212d;
        this.f200673h = w90Var.f413213e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383942t = u0Var;
        return dispatch(sVar, this.f383940r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return d0.CTRL_INDEX;
    }
}
