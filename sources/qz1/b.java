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
import wq4.g63;
import wq4.h63;

/* loaded from: classes8.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f341178d;

    /* renamed from: e, reason: collision with root package name */
    public final o f341179e;

    /* renamed from: f, reason: collision with root package name */
    public h63 f341180f;

    public b(int i16, String str, String str2, String str3) {
        l lVar = new l();
        lVar.f66574a = new g63();
        lVar.f66575b = new h63();
        lVar.f66577d = 5965;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getfacechecklivetype";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f341179e = oVarA;
        g63 g63Var = (g63) oVarA.f66620a.f66594a;
        cd cdVar = new cd();
        g63Var.f399656h = cdVar;
        cdVar.f396333n = w0.n();
        g63Var.f399656h.f396334o = w0.a() ? 1 : 0;
        g63Var.f399656h.f396335p = w0.b() ? 1 : 0;
        g63Var.f399652d = i16;
        g63Var.f399653e = str;
        g63Var.f399654f = str2;
        g63Var.f399655g = str3;
        m2.j("MicroMsg.NetSceneGetFaceCheckLiveType", "NetSceneGetFaceCheckLiveType: %s, packageName: %s, packageSign: %s", Integer.valueOf(i16), str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f341178d = u0Var;
        return dispatch(sVar, this.f341179e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5965;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetFaceCheckLiveType", "onGYNetEnd, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f341180f = (h63) ((o) v0Var).f66621b.f66604a;
        this.f341178d.onSceneEnd(i17, i18, str, this);
    }
}
