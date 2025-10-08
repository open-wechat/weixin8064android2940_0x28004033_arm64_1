package wk4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;
import wq4.ui0;
import wq4.vi0;

/* loaded from: classes4.dex */
public class m0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f393225d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f393226e;

    public m0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ui0 ui0Var = new ui0();
        vi0 vi0Var = new vi0();
        lVar.f66574a = ui0Var;
        lVar.f66575b = vi0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdeviceloginconfirmget";
        lVar.f66577d = 971;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f393226e = lVar.a();
        ui0Var.f411643d = str;
        try {
            byte[] bArrL = xc3.r.INSTANCE.l();
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrL);
            hs6Var.f401007f = nh5Var;
            ui0Var.f411645f = new com.tencent.mm.protobuf.g(hs6Var.toByteArray());
        } catch (Throwable th6) {
            m2.n("MicroMsg.NetSceneExtDeviceLoginConfirmGet", th6, "cc throws exception.", new Object[0]);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f393225d = u0Var;
        return dispatch(sVar, this.f393226e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 971;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f393225d.onSceneEnd(i17, i18, str, this);
    }
}
