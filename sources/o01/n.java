package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import j61.i1;
import java.util.LinkedList;
import wq4.nh5;
import wq4.v65;
import wq4.w65;

/* loaded from: classes8.dex */
public class n extends n1 implements l0 {

    /* renamed from: d */
    public int f315829d;

    /* renamed from: e */
    public u0 f315830e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f315831f;

    public n(String str, String str2, rj.v vVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new v65();
        lVar.f66575b = new w65();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rcptinfoimport";
        lVar.f66577d = i1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        x8.K0(str);
        x8.K0(str2);
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315831f = oVarA;
        v65 v65Var = (v65) oVarA.f66620a.f66594a;
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.h(str));
        v65Var.f412306e = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(x8.h(str2));
        v65Var.f412307f = nh5Var2;
        v65Var.f412305d = vVar.f346451d;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315830e = u0Var;
        return dispatch(sVar, this.f315831f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            w65 w65Var = (w65) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            int i19 = w65Var.f413191e;
            this.f315829d = i19;
            LinkedList linkedList = w65Var.f413190d.f414058e;
            if (linkedList != null && i19 == 0) {
                linkedList.size();
                m01.l.aa();
                m01.l.fa().j(w65Var.f413190d.f414058e);
                m01.l.aa();
                m01.l.fa().i();
            }
        }
        this.f315830e.onSceneEnd(i17, i18, str, this);
    }
}
