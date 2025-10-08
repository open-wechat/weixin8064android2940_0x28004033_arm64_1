package g32;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.al2;
import wq4.h61;
import wq4.i61;

/* loaded from: classes2.dex */
public final class l5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235545g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235546h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235547i;

    public l5(com.tencent.mm.protobuf.g gVar, int i16, com.tencent.mm.protobuf.g gVar2, al2 al2Var) {
        super(al2Var);
        this.f235547i = "Finder.NetSceneFinderGetHotWordTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = WearableStatusCodes.UNKNOWN_CAPABILITY;
        h61 h61Var = new h61();
        h61Var.set(4, gVar);
        h61Var.set(1, i4.f235504a.b(WearableStatusCodes.UNKNOWN_CAPABILITY, al2Var));
        h61Var.set(2, Integer.valueOf(i16));
        h61Var.set(3, gVar2);
        lVar.f66574a = h61Var;
        lVar.f66575b = new i61();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderhotwordstream";
        this.f235545g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetHotWordTopicFeed", "NetSceneFinderGetHotWordTopicFeed get word init", null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2 = this.f235547i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, j42.i0.j(O()), null);
            com.tencent.mm.protobuf.f fVar = this.f235545g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderHotWordStreamResp");
            zi2.a aVar = zi2.a.f445003a;
            LinkedList list = ((i61) fVar).getList(1);
            kotlin.jvm.internal.o.f(list, "getObject_list(...)");
            aVar.b(null, list, WearableStatusCodes.UNKNOWN_CAPABILITY);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235546h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        al2 al2Var = this.f338769d;
        if (al2Var != null) {
            for (FinderObject finderObject : O()) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).se(finderObject, al2Var.getInteger(5), null);
            }
        }
    }

    public final LinkedList O() {
        com.tencent.mm.protobuf.f fVar = this.f235545g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderHotWordStreamResp");
        LinkedList list = ((i61) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject_list(...)");
        return list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235546h = u0Var;
        return dispatch(sVar, this.f235545g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return WearableStatusCodes.UNKNOWN_CAPABILITY;
    }
}
