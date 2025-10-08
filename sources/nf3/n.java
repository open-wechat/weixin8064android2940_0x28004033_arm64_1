package nf3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.i83;
import wq4.j83;
import wq4.u4;

/* loaded from: classes2.dex */
public class n extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310923d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310924e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f310925f;

    public n(String str, String str2, u4 u4Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i83();
        lVar.f66575b = new j83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlastestexpressinfo";
        lVar.f66577d = 578;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310924e = oVarA;
        i83 i83Var = (i83) oVarA.f66620a.f66594a;
        i83Var.f401404d = str;
        i83Var.f401405e = str2;
        i83Var.f401406f = u4Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310923d = u0Var;
        return dispatch(sVar, this.f310924e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 578;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int i19;
        j83 j83Var = (j83) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0 && j83Var.f402163f == 0) {
            this.f310925f = j83Var.f402161d;
        }
        if (i18 == 0 && (i19 = j83Var.f402163f) != 0) {
            str = j83Var.f402164g;
            i18 = i19;
        }
        this.f310923d.onSceneEnd(i17, i18, str, this);
    }
}
