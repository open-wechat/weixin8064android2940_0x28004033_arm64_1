package wg4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sa6;
import wq4.ta6;

/* loaded from: classes2.dex */
public class i extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f391920d;

    /* renamed from: e, reason: collision with root package name */
    public final o f391921e;

    /* renamed from: f, reason: collision with root package name */
    public String f391922f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f391923g = false;

    public i(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sa6();
        lVar.f66575b = new ta6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/touchlockgetchallenge";
        lVar.f66577d = 1548;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f391921e = oVarA;
        sa6 sa6Var = (sa6) oVarA.f66620a.f66594a;
        sa6Var.f409759d = 1548;
        sa6Var.f409760e = str;
        sa6Var.f409761f = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f391920d = u0Var;
        return dispatch(sVar, this.f391921e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1548;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetTouchWalletLockChallenge", "get touch wallet lock challenge errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ta6 ta6Var = (ta6) ((o) v0Var).f66621b.f66604a;
        this.f391922f = ta6Var.f410627d;
        if (ta6Var.f410628e == 1) {
            this.f391923g = true;
        } else {
            this.f391923g = false;
        }
        u0 u0Var = this.f391920d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
