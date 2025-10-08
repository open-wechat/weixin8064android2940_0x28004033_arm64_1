package v34;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.vh0;
import wq4.wh0;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f378052d;

    /* renamed from: e, reason: collision with root package name */
    public final o f378053e;

    public b(int i16, long j16, String str, int i17) {
        l lVar = new l();
        lVar.f66574a = new vh0();
        lVar.f66575b = new wh0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/exittalkroom";
        lVar.f66577d = 333;
        lVar.f66578e = 148;
        lVar.f66579f = 1000000148;
        o oVarA = lVar.a();
        this.f378053e = oVarA;
        vh0 vh0Var = (vh0) oVarA.f66620a.f66594a;
        vh0Var.f412522f = str;
        vh0Var.f412520d = i16;
        vh0Var.f412521e = j16;
        vh0Var.f412523g = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f378052d = u0Var;
        return dispatch(sVar, this.f378053e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 333;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f378052d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f378052d.onSceneEnd(i17, i18, str, this);
        }
    }
}
