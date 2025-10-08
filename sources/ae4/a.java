package ae4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import j61.w0;
import wq4.qo6;
import wq4.ro6;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f2742d;

    /* renamed from: e, reason: collision with root package name */
    public final o f2743e;

    public a(int i16, long j16, long j17, String str, int i17) {
        l lVar = new l();
        lVar.f66574a = new qo6();
        lVar.f66575b = new ro6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/csvoiphangup";
        lVar.f66577d = w0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f2743e = oVarA;
        qo6 qo6Var = (qo6) oVarA.f66620a.f66594a;
        qo6Var.f408417d = i16;
        qo6Var.f408418e = j16;
        qo6Var.f408419f = j17;
        qo6Var.f408420g = str;
        qo6Var.f408422i = i17;
        qo6Var.f408421h = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f2742d = u0Var;
        return dispatch(sVar, this.f2743e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return w0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneVoipCSHangUp", "onGYNetEnd, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f2742d.onSceneEnd(i17, i18, str, this);
    }
}
