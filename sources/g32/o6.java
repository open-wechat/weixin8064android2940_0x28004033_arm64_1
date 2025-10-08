package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.e54;
import wq4.gz5;
import wq4.pt5;
import wq4.ya2;
import wq4.za2;

/* loaded from: classes2.dex */
public final class o6 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final String f235621g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235622h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235623i;

    /* renamed from: m, reason: collision with root package name */
    public final int f235624m;

    public o6(int i16, int i17, String str, String str2, com.tencent.mm.protobuf.g gVar, int i18, al2 al2Var) {
        super(al2Var);
        this.f235621g = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ya2 ya2Var = new ya2();
        lVar.f66574a = ya2Var;
        ya2Var.f415038d = str;
        ya2Var.f415040f = str2 == null ? np2.c.f(al2Var) : str2;
        ya2Var.f415042h = i17;
        ya2Var.f415044m = i16;
        if (i16 == 0) {
            ya2Var.f415041g = gVar;
        } else if (i16 == 1) {
            ya2Var.f415045n = gVar;
        } else if (i16 == 3) {
            ya2Var.f415046o = gVar;
        }
        this.f235624m = i18;
        ya2Var.f415039e = i4.f235504a.b(11732, al2Var);
        lVar.f66575b = new za2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermusicalbumuserpage";
        lVar.f66577d = 11732;
        this.f235623i = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderTingMusicUserPage", "NetSceneFinderTingMusicUserPage init enterType:" + i17 + " actionType:" + i16 + " finderUserName " + str + " finderSelfUserName: " + str2 + " lastBuffer:" + gVar, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderTingMusicUserPage", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235622h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final LinkedList O() {
        LinkedList linkedList;
        LinkedList linkedList2 = new LinkedList();
        com.tencent.mm.protobuf.f fVar = this.f235623i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicAlbumUserPageResponse");
        gz5 gz5Var = ((za2) fVar).f415886h;
        if (gz5Var != null && (linkedList = gz5Var.f400424e) != null) {
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                e54 e54Var = (e54) obj;
                kotlin.jvm.internal.o.d(e54Var);
                linkedList2.add(new nj2.e(e54Var));
                i16 = i17;
            }
        }
        return linkedList2;
    }

    public final boolean P() {
        pt5 pt5Var;
        com.tencent.mm.protobuf.f fVar = this.f235623i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicAlbumUserPageResponse");
        gz5 gz5Var = ((za2) fVar).f415886h;
        return (gz5Var == null || (pt5Var = gz5Var.f400423d) == null || pt5Var.f407633d != 1) ? false : true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235622h = u0Var;
        return dispatch(sVar, this.f235623i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11732;
    }
}
