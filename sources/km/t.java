package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import i61.e1;
import wq4.x33;
import wq4.y33;

/* loaded from: classes.dex */
public class t extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291434d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f291435e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f291436f;

    /* renamed from: g, reason: collision with root package name */
    public int f291437g;

    public t(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x33();
        lVar.f66575b = new y33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getchatroomupgradestatus";
        lVar.f66577d = e1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291434d = oVarA;
        ((x33) oVarA.f66620a.f66594a).f413973d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291435e = u0Var;
        return dispatch(sVar, this.f291434d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        y33 y33Var = (y33) this.f291434d.f66621b.f66604a;
        this.f291436f = y33Var.f414869d;
        this.f291437g = y33Var.f414875m;
        this.f291435e.onSceneEnd(i17, i18, str, this);
    }
}
