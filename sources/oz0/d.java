package oz0;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.contact.n0;
import rg0.j1;
import wq4.ae6;
import wq4.zd6;

/* loaded from: classes2.dex */
public class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f323191d;

    /* renamed from: e, reason: collision with root package name */
    public final o f323192e;

    public d(int i16) {
        l lVar = new l();
        lVar.f66574a = new zd6();
        lVar.f66575b = new ae6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/unbindlinkedincontact";
        lVar.f66577d = n0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f323192e = oVarA;
        ((zd6) oVarA.f66620a.f66594a).f415952d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323191d = u0Var;
        return dispatch(sVar, this.f323192e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return n0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        o oVar = this.f323192e;
        if (i17 == 0 && i18 == 0) {
            j1.u().d().w(286722, "");
            j1.u().d().w(286721, "");
            j1.u().d().w(286723, "");
        }
        this.f323191d.onSceneEnd(i17, i18, str, this);
    }
}
