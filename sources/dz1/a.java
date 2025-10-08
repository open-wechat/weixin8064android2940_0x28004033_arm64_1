package dz1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hx;
import wq4.ix;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f217561d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f217562e;

    /* renamed from: f, reason: collision with root package name */
    public int f217563f = -1;

    public a(String str, int i16, int i17) {
        l lVar = new l();
        lVar.f66574a = new hx();
        lVar.f66575b = new ix();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkcamerascan";
        lVar.f66577d = 782;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f217561d = oVarA;
        m2.j("MicroMsg.NetSceneCheckUrlAvailableInWx", "hy: checking url: %s", str);
        hx hxVar = (hx) oVarA.f66620a.f66594a;
        hxVar.f401117d = str;
        hxVar.f401118e = i16;
        hxVar.f401119f = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f217562e = u0Var;
        return dispatch(sVar, this.f217561d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 782;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        ix ixVar = (ix) ((o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            this.f217563f = ixVar.f401933d;
        }
        this.f217562e.onSceneEnd(i17, i18, str, this);
    }
}
