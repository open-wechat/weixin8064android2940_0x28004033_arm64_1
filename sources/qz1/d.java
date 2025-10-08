package qz1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import vn.w0;
import wq4.cd;
import wq4.k63;
import wq4.l63;

/* loaded from: classes8.dex */
public class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f341185d;

    /* renamed from: e, reason: collision with root package name */
    public l63 f341186e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f341187f;

    public d(int i16, String str, String str2) {
        l lVar = new l();
        lVar.f66574a = new k63();
        lVar.f66575b = new l63();
        lVar.f66577d = 1108;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getfacecontractstatus";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f341185d = oVarA;
        k63 k63Var = (k63) oVarA.f66620a.f66594a;
        cd cdVar = new cd();
        k63Var.f402934g = cdVar;
        cdVar.f396333n = w0.n();
        k63Var.f402934g.f396334o = w0.a() ? 1 : 0;
        k63Var.f402934g.f396335p = w0.b() ? 1 : 0;
        k63Var.f402931d = i16;
        k63Var.f402932e = str;
        k63Var.f402933f = str2;
        m2.j("MicroMsg.FaceAgreementUICGI", "[cgi-request]NetSceneGetFaceContract scene:%s,userInfo:%s,sign:%s", Integer.valueOf(i16), str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f341187f = u0Var;
        return dispatch(sVar, this.f341185d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1108;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.FaceAgreementUICGI", "[cgi-ret]onGYNetEnd, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f341186e = (l63) ((o) v0Var).f66621b.f66604a;
        this.f341187f.onSceneEnd(i17, i18, str, this);
    }
}
