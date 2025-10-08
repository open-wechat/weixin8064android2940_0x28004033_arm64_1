package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.hm2;
import wq4.ni2;
import wq4.o41;
import wq4.p41;
import wq4.r26;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class p5 extends qp2.w {

    /* renamed from: g */
    public com.tencent.mm.modelbase.o f235639g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235640h;

    /* renamed from: i */
    public final String f235641i;

    /* renamed from: m */
    public int f235642m;

    /* renamed from: n */
    public final int f235643n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(int i16, com.tencent.mm.protobuf.g gVar, int i17, float f16, float f17, hm2 sectionInfo, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(sectionInfo, "sectionInfo");
        this.f235641i = "Finder.NetSceneFinderGetRelatedList";
        this.f235643n = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3688;
        o41 o41Var = new o41();
        o41Var.set(3, 0L);
        o41Var.set(7, "");
        o41Var.set(4, Integer.valueOf(i16));
        o41Var.set(5, Float.valueOf(f16));
        o41Var.set(6, Float.valueOf(f17));
        o41Var.set(2, gVar);
        i4 i4Var = i4.f235504a;
        o41Var.set(1, i4Var.b(3688, this.f338769d));
        o41Var.set(9, Integer.valueOf(i17));
        o41Var.set(11, sectionInfo);
        o41Var.set(14, i4Var.m());
        i4Var.h((rq0) o41Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i17), 0L)), null);
        lVar.f66574a = o41Var;
        lVar.f66575b = new p41();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetrelatedlist";
        this.f235639g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetRelatedList", "NetSceneFinderGetRelatedList feedId 0 tabType " + i16 + " category  lastBuffer " + gVar, null);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        String fromScene = this.f235641i;
        com.tencent.mm.sdk.platformtools.m2.j(fromScene, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(fromScene, "feedId 0 tabType=" + this.f235643n + ", " + j42.i0.j(Q()), null);
            Iterator it = Q().iterator();
            while (it.hasNext()) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Kg((FinderObject) it.next(), this.f338769d);
            }
            com.tencent.mm.modelbase.o oVar = this.f235639g;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("rr");
                throw null;
            }
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            if (fVar instanceof p41) {
                zi2.a aVar = zi2.a.f445003a;
                p41 p41Var = (p41) fVar;
                ni2 ni2Var = (ni2) p41Var.getCustom(5);
                LinkedList list = p41Var.getList(1);
                kotlin.jvm.internal.o.f(list, "getObject(...)");
                aVar.b(ni2Var, list, 3688);
                r26 r26Var = (r26) p41Var.getCustom(20);
                int integer = r26Var != null ? r26Var.getInteger(0) : 0;
                kotlin.jvm.internal.o.g(fromScene, "fromScene");
                boolean zY = ah0.v.y(integer, 2);
                com.tencent.mm.sdk.platformtools.m2.j("LikeIconAnimationHelper", "updateSvrEnableLikeTemplate scene: " + fromScene + ", disableAnimation: " + zY, null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIKE_ANIMATION_SVR_DISABLE_BOOLEAN_SYNC, Boolean.valueOf(zY));
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235640h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        com.tencent.mm.modelbase.o oVar = this.f235639g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetRelatedListResp");
        LinkedList<FinderObject> list = ((p41) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.modelbase.o oVar = this.f235639g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetRelatedListReq");
        rq0 rq0Var = (rq0) ((o41) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final LinkedList Q() {
        com.tencent.mm.modelbase.o oVar = this.f235639g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetRelatedListResp");
        LinkedList list = ((p41) fVar).getList(1);
        return list == null ? new LinkedList() : list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235640h = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f235639g;
        if (oVar != null) {
            return dispatch(sVar, oVar, this);
        }
        kotlin.jvm.internal.o.o("rr");
        throw null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3688;
    }
}
