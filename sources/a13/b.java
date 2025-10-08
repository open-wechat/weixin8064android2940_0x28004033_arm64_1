package a13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import wq4.rs3;
import wq4.ss3;

/* loaded from: classes2.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f552d;

    /* renamed from: e, reason: collision with root package name */
    public final o f553e;

    /* renamed from: f, reason: collision with root package name */
    public String f554f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f555g;

    public b(String str) {
        l lVar = new l();
        lVar.f66574a = new rs3();
        lVar.f66575b = new ss3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/jointrackroom";
        lVar.f66577d = 490;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f553e = oVarA;
        ((rs3) oVarA.f66620a.f66594a).f409248d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f552d = u0Var;
        return dispatch(sVar, this.f553e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 490;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        f fVar = ((o) v0Var).f66621b.f66604a;
        ss3 ss3Var = fVar != null ? (ss3) fVar : null;
        if ((i18 == 0 || i18 >= 1000) && ss3Var != null) {
            this.f554f = ss3Var.f410146d;
        }
        if (ss3Var != null) {
            this.f555g = ss3Var.f410147e;
        }
        u0 u0Var = this.f552d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
