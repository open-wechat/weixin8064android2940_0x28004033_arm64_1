package x95;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.e1;
import com.tencent.mm.wallet_core.model.z0;
import com.tenpay.android.wechat.TenpayUtil;
import java.net.URLEncoder;
import nt0.w1;
import wq4.nh5;
import wq4.pv4;
import wq4.qv4;

/* loaded from: classes10.dex */
public abstract class a extends z0 {
    public abstract int K();

    @Override // com.tencent.mm.wallet_core.model.z0
    public void configRequest(boolean z16, boolean z17) {
        o commReqResp = getCommReqResp();
        if (commReqResp == null) {
            l lVar = new l();
            lVar.f66574a = new pv4();
            lVar.f66575b = new qv4();
            lVar.f66576c = "/cgi-bin/mmpay-bin/payu";
            lVar.f66577d = 1518;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            commReqResp = lVar.a();
            commReqResp.setIsUserCmd(true);
        }
        pv4 pv4Var = (pv4) commReqResp.f66620a.f66594a;
        if (z16) {
            pv4Var.f407708d = K();
        }
        if (z17) {
            pv4Var.f407709e = 1;
        }
        setCommReqResp(commReqResp);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.callback = u0Var;
        if (w1.J()) {
            return dispatch(sVar, this.f200683rr, this);
        }
        m2.e("MicroMsg.NetScenePayUBase", "hy: serious error: not payupay", null);
        u0Var.onSceneEnd(1000, -100868, "Pay Method Err", this);
        return 1;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String getEncryptUrl(String str) {
        return TenpayUtil.signWith3Des(str);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public int getPayCgicmd() {
        return K();
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public e1 getRetModel(o oVar) {
        qv4 qv4Var = (qv4) oVar.f66621b.f66604a;
        e1 e1Var = new e1();
        int i16 = qv4Var.f408549g;
        e1Var.f200533c = qv4Var.f408548f;
        e1Var.f200532b = qv4Var.f408547e;
        e1Var.f200531a = qv4Var.f408546d;
        e1Var.f200535e = qv4Var.f408551i;
        e1Var.f200534d = qv4Var.f408550h;
        return e1Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1518;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToReqText(o oVar, nh5 nh5Var) {
        ((pv4) oVar.f66620a.f66594a).f407710f = nh5Var;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToRequest(StringBuilder sb6, String str) {
        sb6.append(URLEncoder.encode(str));
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToWXReqText(o oVar, nh5 nh5Var) {
        ((pv4) oVar.f66620a.f66594a).f407711g = nh5Var;
    }
}
