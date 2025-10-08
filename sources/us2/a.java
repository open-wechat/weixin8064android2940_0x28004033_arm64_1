package us2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.uv4;
import wq4.vv4;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f375382d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f375383e;

    /* renamed from: f, reason: collision with root package name */
    public vv4 f375384f;

    public a(String str) {
        l lVar = new l();
        lVar.f66574a = new uv4();
        lVar.f66575b = new vv4();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66577d = 7701;
        lVar.f66588o = 2;
        lVar.f66576c = "/cgi-bin/mmpay-bin/pa/searchpaymentfunction";
        o oVarA = lVar.a();
        this.f375382d = oVarA;
        ((uv4) oVarA.f66620a.f66594a).f412010d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f375383e = u0Var;
        return dispatch(sVar, this.f375382d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public long getReturnTimeout() {
        return 2000L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 7701;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.FTS.NetSceneGetSearchFunction", "netId %d errType %d errCode %d errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f375384f = (vv4) ((o) v0Var).f66621b.f66604a;
        this.f375383e.onSceneEnd(i17, i18, str, this);
    }
}
