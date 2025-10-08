package i62;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.rq0;
import wq4.x52;
import wq4.y52;

/* loaded from: classes2.dex */
public final class t0 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public int f267354g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f267355h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f267356i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(String targetUsername, String myUsername, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        kotlin.jvm.internal.o.g(myUsername, "myUsername");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5870;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveuserpage";
        x52 x52Var = new x52();
        x52Var.set(3, myUsername);
        x52Var.set(2, targetUsername);
        x52Var.set(4, gVar);
        i4 i4Var = i4.f235504a;
        x52Var.set(5, i4Var.m());
        x52Var.set(1, i4Var.b(5870, al2Var));
        lVar.f66574a = x52Var;
        lVar.f66575b = new y52();
        this.f267355h = lVar.a();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(x52Var.getString(2));
        sb6.append(',');
        sb6.append(x52Var.getString(3));
        sb6.append(',');
        sb6.append(x52Var.getByteString(4) == null);
        m2.j("NetSceneFinderLiveUserPage", sb6.toString(), null);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        m2.j("NetSceneFinderLiveUserPage", "onCgiEnd: errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str + ",resp list:" + qd2.a.f335566a.d(Q()), null);
        com.tencent.mm.modelbase.u0 u0Var = this.f267356i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(v0 v0Var) {
        List listQ = Q();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f267355h.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageRequest");
        rq0 rq0Var = (rq0) ((x52) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final List Q() {
        com.tencent.mm.protobuf.f fVar = this.f267355h.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
        LinkedList list = ((y52) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        return list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f267356i = u0Var;
        return dispatch(sVar, this.f267355h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5870;
    }
}
