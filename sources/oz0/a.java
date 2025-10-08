package oz0;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.media.o4;
import rg0.j1;
import wq4.rg;
import wq4.sg;

/* loaded from: classes9.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f323184d;

    /* renamed from: e, reason: collision with root package name */
    public final o f323185e;

    public a(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        l lVar = new l();
        lVar.f66574a = new rg();
        lVar.f66575b = new sg();
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindlinkedincontact";
        lVar.f66577d = o4.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f323185e = oVarA;
        rg rgVar = (rg) oVarA.f66620a.f66594a;
        rgVar.f409032d = i16;
        rgVar.f409033e = i17;
        rgVar.f409034f = str;
        rgVar.f409035g = str2;
        rgVar.f409036h = str3;
        rgVar.f409037i = str4;
        rgVar.f409038m = str5;
        rgVar.f409039n = str6;
        rgVar.f409040o = str7;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323184d = u0Var;
        return dispatch(sVar, this.f323185e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return o4.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        o oVar = this.f323185e;
        rg rgVar = (rg) oVar.f66620a.f66594a;
        if (i17 == 0 && i18 == 0) {
            j1.u().d().w(286722, rgVar.f409035g);
            j1.u().d().w(286721, rgVar.f409034f);
            j1.u().d().w(286723, rgVar.f409036h);
        }
        this.f323184d.onSceneEnd(i17, i18, str, this);
    }
}
