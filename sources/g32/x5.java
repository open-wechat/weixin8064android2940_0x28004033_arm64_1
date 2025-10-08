package g32;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.al2;
import wq4.kd;
import wq4.lp0;
import wq4.mp0;

/* loaded from: classes.dex */
public final class x5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f235797g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235798h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235799i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(String username, boolean z16, boolean z17, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        z17 = (i16 & 4) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(username, "username");
        this.f235797g = z17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3785;
        lp0 lp0Var = new lp0();
        int i17 = 1;
        lp0Var.set(1, username);
        lp0Var.set(3, i4.f235504a.a(3785));
        if (z17) {
            i17 = 3;
        } else if (!z16) {
            i17 = 2;
        }
        lp0Var.set(2, Integer.valueOf(i17));
        lVar.f66574a = lp0Var;
        mp0 mp0Var = new mp0();
        mp0Var.set(0, new kd());
        lVar.f66575b = mp0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderapplyoriginal";
        this.f235798h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderOriginal", "NetSceneFinderOriginal init " + z16, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        FinderContact finderContact;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderOriginal", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f235798h.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderApplyOriginalResponse");
            mp0 mp0Var = (mp0) fVar;
            if (!this.f235797g && (finderContact = (FinderContact) mp0Var.getCustom(1)) != null && x8.D0(finderContact.getUsername(), np2.c.f(this.f338769d))) {
                k12.b bVar = k12.b.f285577e;
                String username = finderContact.getUsername();
                if (username == null) {
                    username = "";
                }
                q12.c cVar = new q12.c(username);
                cVar.field_originalFlag = finderContact.getOriginalFlag();
                cVar.field_originalEntranceFlag = finderContact.getOriginalEntranceFlag();
                if (finderContact.getOriginalInfo() != null) {
                    cVar.field_originalInfo = finderContact.getOriginalInfo();
                }
                bVar.P2(cVar, q12.j.f332230i);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235799i;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235799i = u0Var;
        return dispatch(sVar, this.f235798h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3785;
    }
}
