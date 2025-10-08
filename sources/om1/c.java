package om1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ie3;
import wq4.je3;

/* loaded from: classes2.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f320849d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f320850e;

    /* renamed from: f, reason: collision with root package name */
    public String f320851f;

    /* renamed from: g, reason: collision with root package name */
    public String f320852g;

    public c(String str, int i16, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ie3();
        lVar.f66575b = new je3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/card/getsharecardconsumedinfo";
        lVar.f66577d = k51.e.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f320849d = oVarA;
        ie3 ie3Var = (ie3) oVarA.f66620a.f66594a;
        ie3Var.f401510d = str;
        ie3Var.f401511e = i16;
        ie3Var.f401512f = str2;
        ie3Var.f401513g = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f320850e = u0Var;
        return dispatch(sVar, this.f320849d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return k51.e.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetShareCardConsumedInfo", "onGYNetEnd, cmdType = %d, errType = %d, errCode = %d", Integer.valueOf(k51.e.CTRL_INDEX), Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            je3 je3Var = (je3) this.f320849d.f66621b.f66604a;
            this.f320851f = je3Var.f402309d;
            this.f320852g = je3Var.f402311f;
        }
        this.f320850e.onSceneEnd(i17, i18, str, this);
    }
}
