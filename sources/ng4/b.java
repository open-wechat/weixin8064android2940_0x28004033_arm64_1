package ng4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import wq4.jv4;
import wq4.kv4;

/* loaded from: classes2.dex */
public class b extends d1 {

    /* renamed from: d */
    public u0 f311194d;

    /* renamed from: e */
    public final o f311195e;

    public b(String str) {
        l lVar = new l();
        lVar.f66574a = new jv4();
        lVar.f66575b = new kv4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payudeluserroll";
        lVar.f66577d = 1544;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f311195e = oVarA;
        jv4 jv4Var = (jv4) oVarA.f66620a.f66594a;
        if (x8.K0(str)) {
            return;
        }
        jv4Var.f402706d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f311194d = u0Var;
        return dispatch(sVar, this.f311195e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1544;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        this.f311194d.onSceneEnd(i17, i18, str, this);
    }
}
