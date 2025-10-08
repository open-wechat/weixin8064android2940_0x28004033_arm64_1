package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.dq0;
import wq4.eq0;
import wq4.g81;
import wq4.l54;
import wq4.ts0;

/* loaded from: classes2.dex */
public final class n6 extends qp2.u {

    /* renamed from: g */
    public final String f235597g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235598h;

    /* renamed from: i */
    public final com.tencent.mm.modelbase.o f235599i;

    /* renamed from: m */
    public final int f235600m;

    public n6(int i16, int i17, String str, String str2, com.tencent.mm.protobuf.g gVar, int i18, al2 al2Var) {
        super(al2Var);
        this.f235597g = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        dq0 dq0Var = new dq0();
        lVar.f66574a = dq0Var;
        dq0Var.f397501e = str;
        dq0Var.f397503g = gVar;
        this.f235600m = i18;
        dq0Var.f397500d = i4.f235504a.b(8460, al2Var);
        lVar.f66575b = new eq0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderaudiouserpage";
        lVar.f66577d = 8460;
        this.f235599i = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderTingAudioUserPage", "init enterType:" + i17 + " actionType:" + i16 + " finderUserName " + str + " finderSelfUserName: " + str2 + " lastBuffer:" + gVar, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderTingAudioUserPage", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235598h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final boolean O() {
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        return (((eq0) fVar).f398392o & 1) > 0;
    }

    public final boolean P() {
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        return (((eq0) fVar).f398392o & 2) > 0;
    }

    public final LinkedList Q() {
        LinkedList linkedList = new LinkedList();
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        eq0 eq0Var = (eq0) fVar;
        LinkedList linkedList2 = eq0Var.f398389i;
        if (linkedList2 != null) {
            int i16 = 0;
            for (Object obj : linkedList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                l54 l54Var = (l54) obj;
                kotlin.jvm.internal.o.d(l54Var);
                linkedList.add(new nj2.c(l54Var, eq0Var.f398390m));
                i16 = i17;
            }
        }
        return linkedList;
    }

    public final ts0 R() {
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        return ((eq0) fVar).f398391n;
    }

    public final g81 S() {
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        return ((eq0) fVar).f398393p;
    }

    public final boolean T() {
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        return ((eq0) fVar).f398386f == 1;
    }

    public final boolean U() {
        com.tencent.mm.protobuf.f fVar = this.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        return ((eq0) fVar).f398389i.isEmpty();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235598h = u0Var;
        return dispatch(sVar, this.f235599i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8460;
    }
}
