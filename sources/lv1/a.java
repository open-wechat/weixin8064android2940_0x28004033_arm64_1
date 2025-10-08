package lv1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f300856d;

    /* renamed from: e, reason: collision with root package name */
    public o f300857e;

    public f K() {
        f fVar;
        o oVar = this.f300857e;
        if (oVar == null || (fVar = oVar.f66621b.f66604a) == null) {
            return null;
        }
        return fVar;
    }

    public abstract f L();

    public abstract f M();

    public abstract void N(f fVar);

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(s sVar, u0 u0Var) {
        this.f300856d = u0Var;
        if (this.f300857e == null) {
            l lVar = new l();
            lVar.f66577d = getType();
            lVar.f66576c = getUri();
            lVar.f66574a = L();
            lVar.f66575b = M();
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            o oVarA = lVar.a();
            this.f300857e = oVarA;
            N(oVarA.f66620a.f66594a);
        }
        return dispatch(sVar, this.f300857e, this);
    }

    public abstract String getUri();

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.BaseNetScene", "onGYNetEnd netId %d, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f300856d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
