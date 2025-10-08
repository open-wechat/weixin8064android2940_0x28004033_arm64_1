package vz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.wxmm.v2helper;
import wq4.ym5;
import wq4.zm5;

/* loaded from: classes2.dex */
public class d0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387230d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387231e = null;

    public d0(ym5 ym5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ym5Var;
        lVar.f66575b = new zm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendphoto2fbwall";
        lVar.f66577d = v2helper.EMethodSetSendToNetworkOff;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f387230d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f387231e = u0Var;
        return dispatch(sVar, this.f387230d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodSetSendToNetworkOff;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f387231e.onSceneEnd(i17, i18, str, this);
    }
}
