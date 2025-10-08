package tv1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.auth.v1;
import wq4.iw3;
import wq4.jw3;

/* loaded from: classes4.dex */
public class o extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f367205d = null;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f367206e;

    public o(String str, String str2, int i16, String str3) {
        this.f367206e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new iw3();
        lVar.f66575b = new jw3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/rank/addlike";
        lVar.f66577d = v1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f367206e = oVarA;
        iw3 iw3Var = (iw3) oVarA.f66620a.f66594a;
        iw3Var.f401926e = str2;
        iw3Var.f401925d = str;
        iw3Var.f401927f = i16;
        iw3Var.f401928g = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f367205d = u0Var;
        return dispatch(sVar, this.f367206e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f367205d.onSceneEnd(i17, i18, str, this);
    }
}
