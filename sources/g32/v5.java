package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.lb2;
import wq4.mb2;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class v5 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235759g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235760h;

    /* renamed from: i, reason: collision with root package name */
    public final int f235761i;

    /* renamed from: m, reason: collision with root package name */
    public List f235762m;

    public v5(int i16, String str, String str2, com.tencent.mm.protobuf.g gVar, int i17, al2 al2Var) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lb2 lb2Var = new lb2();
        lVar.f66574a = lb2Var;
        lb2Var.set(1, str);
        lb2Var.set(3, str2 == null ? np2.c.f(al2Var) : str2);
        lb2Var.set(5, Integer.valueOf(i16));
        lb2Var.set(4, gVar);
        this.f235761i = i17;
        lb2Var.set(2, i4.f235504a.b(5999, al2Var));
        lVar.f66575b = new mb2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermusicuserpage";
        lVar.f66577d = 5999;
        this.f235760h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderModMentioned", "NetSceneFinderMVUserPage init finderUserName " + str + " finderSelfUserName: " + str2, null);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderModMentioned", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f235760h.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicUserPageResponse");
            mb2 mb2Var = (mb2) fVar;
            dl2.s sVar = dl2.t.f214868a;
            LinkedList list = mb2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            this.f235762m = sVar.j(list, 196608, this.f338769d);
            mb2Var.getInteger(6);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235759g;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        com.tencent.mm.protobuf.f fVar = this.f235760h.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicUserPageResponse");
        LinkedList<FinderObject> list = ((mb2) fVar).getList(1);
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
        com.tencent.mm.protobuf.f fVar = this.f235760h.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicUserPageRequest");
        rq0 rq0Var = (rq0) ((lb2) fVar).getCustom(2);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235759g = u0Var;
        return dispatch(sVar, this.f235760h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5999;
    }
}
