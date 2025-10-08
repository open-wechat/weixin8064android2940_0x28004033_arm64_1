package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ng;
import wq4.og;

/* loaded from: classes4.dex */
public class b1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final int f350879d;

    /* renamed from: e */
    public final String f350880e;

    /* renamed from: f */
    public final int f350881f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f350882g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f350883h;

    public b1(a1 a1Var, String str, int i16) {
        this.f350879d = -1;
        this.f350881f = 0;
        int iOrdinal = a1Var.ordinal();
        if (iOrdinal == 0) {
            this.f350879d = 1;
        } else if (iOrdinal == 1) {
            this.f350879d = 2;
        }
        this.f350880e = str;
        this.f350881f = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ng();
        lVar.f66575b = new og();
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindgooglecontact";
        lVar.f66577d = 487;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f350882g = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.GoogleContact.NetSceneInviteGoogleContact", "doScene", null);
        this.f350883h = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f350882g;
        ng ngVar = (ng) oVar.f66620a.f66594a;
        ngVar.f405632d = this.f350879d;
        ngVar.f405633e = this.f350880e;
        ngVar.f405634f = this.f350881f;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 487;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.GoogleContact.NetSceneInviteGoogleContact", "NetId:%d, ErrType:%d, ErrCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f350883h.onSceneEnd(i17, i18, str, this);
    }
}
