package ae4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.cp6;
import wq4.dp6;

/* loaded from: classes4.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f2752d;

    /* renamed from: e, reason: collision with root package name */
    public final o f2753e;

    public f(long j16, long j17, int i16) {
        l lVar = new l();
        lVar.f66574a = new cp6();
        lVar.f66575b = new dp6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/csvoipsync";
        lVar.f66577d = 818;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f2753e = oVarA;
        cp6 cp6Var = (cp6) oVarA.f66620a.f66594a;
        cp6Var.f396637d = j16;
        cp6Var.f396638e = j17;
        cp6Var.f396640g = i16;
        cp6Var.f396639f = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f2752d = u0Var;
        return dispatch(sVar, this.f2753e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 818;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneVoipCSSync", "onGYNetEnd, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f2752d.onSceneEnd(i17, i18, str, this);
    }
}
