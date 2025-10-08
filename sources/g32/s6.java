package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.rq0;
import wq4.ur0;
import wq4.vr0;

/* loaded from: classes2.dex */
public final class s6 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235718g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235719h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235720i;

    /* renamed from: m, reason: collision with root package name */
    public final int f235721m;

    /* renamed from: n, reason: collision with root package name */
    public final int f235722n;

    public s6(int i16, int i17, int i18, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, al2 al2Var) {
        super(al2Var);
        this.f235720i = "Finder.NetSceneFinerCatelogStream";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4239;
        this.f235722n = i16;
        this.f235721m = i17;
        ur0 ur0Var = new ur0();
        i4 i4Var = i4.f235504a;
        ur0Var.set(1, i4Var.a(4239));
        ur0Var.set(2, i4Var.m());
        ur0Var.set(7, Integer.valueOf(i16));
        ur0Var.set(3, Integer.valueOf(i17));
        ur0Var.set(4, Integer.valueOf(i18));
        ur0Var.set(5, gVar);
        ur0Var.set(6, gVar2);
        ur0Var.set(8, np2.c.f(al2Var));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinerCatelogStream", "init: tabType=" + i17 + ", pullType=" + i16 + ", scene=" + i18 + ", finder_username=" + ur0Var.getString(8) + ", extBuff=" + gVar + ", lastBuffer=" + gVar2, null);
        lVar.f66574a = ur0Var;
        lVar.f66577d = 4239;
        lVar.f66575b = new vr0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercatelogstream";
        this.f235718g = lVar.a();
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        String str2 = "errType " + i17 + ", errCode " + i18 + ", errMsg " + str + ", tabType:" + this.f235721m;
        String str3 = this.f235720i;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        StringBuilder sb6 = new StringBuilder("server increatment size:");
        com.tencent.mm.modelbase.o oVar = this.f235718g;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCatelogStreamResponse");
        sb6.append(((vr0) fVar).getList(3).size());
        com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCatelogStreamResponse");
            Iterator it = Q().iterator();
            while (it.hasNext()) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Kg((FinderObject) it.next(), this.f338769d);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235719h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        LinkedList linkedListQ = Q();
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListQ, 10));
        Iterator it = linkedListQ.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235718g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCatelogStreamRequest");
        rq0 rq0Var = (rq0) ((ur0) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final LinkedList Q() {
        com.tencent.mm.protobuf.f fVar = this.f235718g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCatelogStreamResponse");
        LinkedList list = ((vr0) fVar).getList(3);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        return list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235719h = u0Var;
        return dispatch(sVar, this.f235718g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4239;
    }
}
