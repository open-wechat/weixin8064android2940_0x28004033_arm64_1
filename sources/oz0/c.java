package oz0;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r05;
import wq4.s05;

/* loaded from: classes4.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f323189d;

    /* renamed from: e, reason: collision with root package name */
    public final o f323190e;

    public c(int i16, String str, String str2) {
        l lVar = new l();
        lVar.f66574a = new r05();
        lVar.f66575b = new s05();
        lVar.f66577d = 268;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/privacypolicychoise";
        o oVarA = lVar.a();
        this.f323190e = oVarA;
        r05 r05Var = (r05) oVarA.f66620a.f66594a;
        r05Var.f408613d = i16;
        r05Var.f408614e = str;
        r05Var.f408615f = str2;
        m2.j("MicroMsg.NetScenePrivacyPolicyChoice", "NetScenePrivacyPolicyChoice %s %s %s", Integer.valueOf(i16), str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323189d = u0Var;
        return dispatch(sVar, this.f323190e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 268;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetScenePrivacyPolicyChoice", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f323189d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
