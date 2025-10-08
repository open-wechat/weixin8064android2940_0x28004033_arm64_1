package vz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import wq4.lg;
import wq4.mg;

/* loaded from: classes4.dex */
public class a0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f387221d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387222e;

    public a0(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new lg();
        lVar.f66575b = new mg();
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindemail";
        lVar.f66577d = 256;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f387222e = oVarA;
        lg lgVar = (lg) oVarA.f66620a.f66594a;
        lgVar.f404036d = i16;
        lgVar.f404037e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f387221d = u0Var;
        return dispatch(sVar, this.f387222e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 256;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f387221d.onSceneEnd(i17, i18, str, this);
    }
}
