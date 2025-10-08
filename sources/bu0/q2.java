package bu0;

import wq4.k23;
import wq4.l23;

/* loaded from: classes.dex */
public class q2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f17924d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f17925e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f17926f;

    public q2(String str, int i16, String str2, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new k23();
        lVar.f66575b = new l23();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizjsapiresult";
        lVar.f66577d = z41.w.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17925e = oVarA;
        k23 k23Var = (k23) oVarA.f66620a.f66594a;
        k23Var.f402826d = str;
        k23Var.f402827e = i16;
        k23Var.f402828f = str2;
        this.f17926f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17924d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetBizJsApiResult", "do scene", null);
        return dispatch(sVar, this.f17925e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return z41.w.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f17924d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
