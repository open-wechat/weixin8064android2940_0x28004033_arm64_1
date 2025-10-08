package g32;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.al2;
import wq4.cm2;
import wq4.dm2;
import wq4.hs6;
import wq4.nh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class h6 extends qp2.u implements q4 {

    /* renamed from: g */
    public final String f235487g;

    /* renamed from: h */
    public final int f235488h;

    /* renamed from: i */
    public final String f235489i;

    /* renamed from: m */
    public final com.tencent.mm.protobuf.g f235490m;

    /* renamed from: n */
    public final int f235491n;

    /* renamed from: o */
    public final String f235492o;

    /* renamed from: p */
    public final com.tencent.mm.modelbase.o f235493p;

    /* renamed from: q */
    public com.tencent.mm.modelbase.u0 f235494q;

    /* renamed from: r */
    public dm2 f235495r;

    /* JADX WARN: Illegal instructions before constructor call */
    public h6(String query, int i16, String requestId, com.tencent.mm.protobuf.g gVar, int i17, al2 al2Var, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.protobuf.g gVar3, com.tencent.mm.protobuf.g gVar4, com.tencent.mm.protobuf.g gVar5, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        int i19 = (i18 & 16) != 0 ? 0 : i17;
        al2 al2Var2 = (i18 & 32) != 0 ? null : al2Var;
        com.tencent.mm.protobuf.g gVar6 = (i18 & 64) != 0 ? null : gVar2;
        com.tencent.mm.protobuf.g gVar7 = (i18 & 128) != 0 ? null : gVar3;
        com.tencent.mm.protobuf.g gVar8 = (i18 & 256) != 0 ? null : gVar4;
        com.tencent.mm.protobuf.g gVar9 = (i18 & 512) != 0 ? null : gVar5;
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        super(al2Var2);
        this.f235487g = query;
        this.f235488h = i16;
        this.f235489i = requestId;
        this.f235490m = gVar;
        this.f235491n = i19;
        this.f235492o = "Finder.NetSceneFinderSearch";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3820;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearch";
        cm2 cm2Var = new cm2();
        cm2Var.set(1, query);
        cm2Var.set(2, Integer.valueOf(i16));
        cm2Var.set(3, gVar);
        cm2Var.set(4, Integer.valueOf(i19));
        cm2Var.set(5, requestId);
        cm2Var.set(6, i4.f235504a.b(3820, al2Var2));
        cm2Var.set(7, gVar6);
        cm2Var.set(10, gVar7);
        cm2Var.set(8, gVar8);
        cm2Var.set(9, gVar9);
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(xc3.r.INSTANCE.l());
        hs6Var.f401007f = nh5Var;
        rq0 rq0Var = (rq0) cm2Var.getCustom(6);
        if (rq0Var != null) {
            rq0Var.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
        }
        yo3.l.INSTANCE.b(540999700);
        lVar.f66574a = cm2Var;
        lVar.f66575b = new dm2();
        this.f235493p = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSearch", "NetSceneFinderSearch init query " + query + " offset " + i16 + " scene " + i19 + " ugc: " + gVar7 + " lastBuffer: " + gVar, null);
        this.f235495r = new dm2();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235492o, "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.protobuf.f fVar = this.f235493p.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSearchResponse");
        this.f235495r = (dm2) fVar;
        com.tencent.mm.modelbase.u0 u0Var = this.f235494q;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        al2 al2Var = this.f338769d;
        if (al2Var != null) {
            LinkedList<FinderObject> list = this.f235495r.getList(4);
            kotlin.jvm.internal.o.f(list, "getObjectList(...)");
            for (FinderObject finderObject : list) {
                if (finderObject.getSessionBuffer() != null) {
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((fk2.f3) mVarC).se(finderObject, al2Var.getInteger(5), null);
                }
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235494q = u0Var;
        return dispatch(sVar, this.f235493p, this);
    }

    public boolean equals(Object obj) {
        return hashCode() == (obj != null ? obj.hashCode() : 0);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3820;
    }

    public int hashCode() {
        return (this.f235487g + '_' + this.f235488h + '_' + this.f235489i + '_' + this.f235490m + '_' + this.f235491n).hashCode();
    }
}
