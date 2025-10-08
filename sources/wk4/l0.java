package wk4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import wq4.qi0;
import wq4.ri0;

/* loaded from: classes2.dex */
public class l0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f393219d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f393220e;

    public l0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        qi0 qi0Var = new qi0();
        ri0 ri0Var = new ri0();
        lVar.f66574a = qi0Var;
        lVar.f66575b = ri0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdeviceloginconfirmcancel";
        lVar.f66577d = 973;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        qi0Var.f408284d = str;
        this.f393220e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f393219d = u0Var;
        return dispatch(sVar, this.f393220e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 973;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f393219d.onSceneEnd(i17, i18, str, this);
    }
}
