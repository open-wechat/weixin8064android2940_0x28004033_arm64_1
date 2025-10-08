package pp2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.List;
import wq4.j12;
import wq4.k12;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class ib extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f329488g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f329489h;

    /* renamed from: i, reason: collision with root package name */
    public final String f329490i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(String qrUrl) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(qrUrl, "qrUrl");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        j12 j12Var = new j12();
        j12Var.set(2, qrUrl);
        k12 k12Var = new k12();
        lVar.f66574a = j12Var;
        lVar.f66575b = k12Var;
        lVar.f66577d = 7424;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveselectgo";
        this.f329488g = lVar.a();
        this.f329490i = qrUrl;
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        com.tencent.mm.modelbase.u0 u0Var = this.f329489h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        FinderObject finderObject;
        com.tencent.mm.modelbase.o oVar = this.f329488g;
        Object obj = oVar != null ? oVar.f66621b.f66604a : null;
        k12 k12Var = obj instanceof k12 ? (k12) obj : null;
        return (k12Var == null || (finderObject = (FinderObject) k12Var.getCustom(3)) == null) ? ph5.p0.f327427d : ph5.b0.c(FinderItem.Companion.a(finderObject, 0));
    }

    @Override // qp2.w
    public long P() {
        rq0 rq0Var;
        com.tencent.mm.modelbase.o oVar = this.f329488g;
        Object obj = oVar != null ? oVar.f66620a.f66594a : null;
        j12 j12Var = obj instanceof j12 ? (j12) obj : null;
        if (j12Var == null || (rq0Var = (rq0) j12Var.getCustom(1)) == null) {
            return 0L;
        }
        return rq0Var.getLong(5);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f329489h = u0Var;
        return dispatch(sVar, this.f329488g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 7424;
    }
}
