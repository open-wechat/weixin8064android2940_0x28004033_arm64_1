package ny1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ji0;
import wq4.ki0;

/* loaded from: classes4.dex */
public class i extends n1 implements l0 {

    /* renamed from: d */
    public u0 f315323d;

    /* renamed from: e */
    public int f315324e;

    /* renamed from: f */
    public int f315325f = 0;

    /* renamed from: g */
    public int f315326g;

    /* renamed from: h */
    public String f315327h;

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315323d = u0Var;
        l lVar = new l();
        lVar.f66574a = new ji0();
        lVar.f66575b = new ki0();
        lVar.f66576c = "/cgi-bin/mmexptappsvr-bin/reportexptdebug";
        lVar.f66577d = 2743;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        ji0 ji0Var = (ji0) oVarA.f66620a.f66594a;
        ji0Var.f402398d = this.f315324e;
        int iI1 = this.f315325f;
        if (iI1 == 0) {
            iI1 = (int) x8.i1();
        }
        ji0Var.f402399e = iI1;
        ji0Var.f402400f = this.f315326g;
        ji0Var.f402401g = this.f315327h;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2743;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneDebugReport", "send expt debug info ongynetend type[%d] errType[%d] errCode[%d] errMsg[%s]", Integer.valueOf(this.f315324e), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f315323d.onSceneEnd(i17, i18, str, this);
    }
}
