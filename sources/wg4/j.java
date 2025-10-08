package wg4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.aq4;
import wq4.bq4;

/* loaded from: classes4.dex */
public class j extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f391924d;

    /* renamed from: e, reason: collision with root package name */
    public final o f391925e;

    public j(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new aq4();
        lVar.f66575b = new bq4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/opensotertouchlock";
        lVar.f66577d = 1967;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f391925e = oVarA;
        aq4 aq4Var = (aq4) oVarA.f66620a.f66594a;
        aq4Var.f395005d = str;
        aq4Var.f395006e = str2;
        aq4Var.f395007f = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f391924d = u0Var;
        return dispatch(sVar, this.f391925e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1967;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneOpenSoterFingerprintLock", "open soter fingerprint lock errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f391924d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
