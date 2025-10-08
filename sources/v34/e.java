package v34;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.c76;
import wq4.d76;

/* loaded from: classes4.dex */
public class e extends f {

    /* renamed from: d, reason: collision with root package name */
    public u0 f378066d;

    /* renamed from: e, reason: collision with root package name */
    public final o f378067e;

    /* renamed from: f, reason: collision with root package name */
    public final String f378068f;

    /* renamed from: g, reason: collision with root package name */
    public final int f378069g;

    public e(String str, int i16, long j16, int i17) {
        this.f378069g = 0;
        this.f378069g = i17;
        l lVar = new l();
        lVar.f66574a = new c76();
        lVar.f66575b = new d76();
        lVar.f66576c = "/cgi-bin/micromsg-bin/talknoop";
        lVar.f66577d = 335;
        lVar.f66578e = u1.CTRL_INDEX;
        lVar.f66579f = 1000000149;
        o oVarA = lVar.a();
        this.f378067e = oVarA;
        c76 c76Var = (c76) oVarA.f66620a.f66594a;
        c76Var.f396214d = i16;
        c76Var.f396215e = j16;
        c76Var.f396216f = (int) x8.i1();
        this.f378068f = str;
        c76Var.f396217g = i17;
    }

    @Override // v34.f
    public String K() {
        return this.f378068f;
    }

    @Override // v34.f
    public int L() {
        return this.f378069g;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f378066d = u0Var;
        return dispatch(sVar, this.f378067e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 335;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f378066d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f378066d.onSceneEnd(i17, i18, str, this);
        }
    }
}
