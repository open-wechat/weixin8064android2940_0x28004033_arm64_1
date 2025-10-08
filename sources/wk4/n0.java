package wk4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import wq4.wi0;
import wq4.xi0;

/* loaded from: classes4.dex */
public class n0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f393232d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f393233e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f393234f;

    public n0(String str, String str2, boolean z16, boolean z17) {
        this.f393234f = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        wi0 wi0Var = new wi0();
        xi0 xi0Var = new xi0();
        lVar.f66574a = wi0Var;
        lVar.f66575b = xi0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdeviceloginconfirmok";
        lVar.f66577d = 972;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        wi0Var.f413439d = str;
        wi0Var.f413440e = str2;
        wi0Var.f413442g = z16;
        wi0Var.f413445m = z17;
        this.f393233e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f393232d = u0Var;
        return dispatch(sVar, this.f393233e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 972;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f393232d.onSceneEnd(i17, i18, str, this);
    }
}
