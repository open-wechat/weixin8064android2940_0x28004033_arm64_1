package ae4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.uo6;
import wq4.vo6;

/* loaded from: classes8.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f2746d;

    /* renamed from: e, reason: collision with root package name */
    public final o f2747e;

    public c(int i16, String str, int i17, byte[] bArr, byte[] bArr2, String str2) {
        l lVar = new l();
        lVar.f66574a = new uo6();
        lVar.f66575b = new vo6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/csvoipinvite";
        lVar.f66577d = 823;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f2747e = oVarA;
        uo6 uo6Var = (uo6) oVarA.f66620a.f66594a;
        uo6Var.f411813d = i16;
        uo6Var.f411814e = str;
        uo6Var.f411815f = i17;
        uo6Var.f411816g = g.b(bArr);
        uo6Var.f411817h = g.b(bArr2);
        uo6Var.f411818i = System.currentTimeMillis();
        if (str2 == null || str2.equals("")) {
            return;
        }
        uo6Var.f411819m = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f2746d = u0Var;
        return dispatch(sVar, this.f2747e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 823;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneVoipCSInvite", "onGYNetEnd, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f2746d.onSceneEnd(i17, i18, str, this);
    }
}
