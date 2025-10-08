package a13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.sensor.q;
import wq4.xh0;
import wq4.yh0;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f550d;

    /* renamed from: e, reason: collision with root package name */
    public final o f551e;

    public a(String str) {
        l lVar = new l();
        lVar.f66574a = new xh0();
        lVar.f66575b = new yh0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/exittrackroom";
        lVar.f66577d = q.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f551e = oVarA;
        ((xh0) oVarA.f66620a.f66594a).f414326d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f550d = u0Var;
        return dispatch(sVar, this.f551e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return q.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f550d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
