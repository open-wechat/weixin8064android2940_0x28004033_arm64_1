package g32;

import java.util.ArrayList;
import wq4.al2;
import wq4.xn2;
import wq4.yn2;

/* loaded from: classes.dex */
public final class j6 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235530g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235531h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235532i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f235533m;

    public j6(com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        this.f235532i = "Finder.NetSceneFinderSnsGetLiveObjectList";
        this.f235533m = new ArrayList();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6847;
        xn2 xn2Var = new xn2();
        xn2Var.set(2, gVar);
        xn2Var.set(1, i4.f235504a.b(6847, al2Var));
        lVar.f66574a = xn2Var;
        lVar.f66575b = new yn2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersnsgetliveobjectlist";
        this.f235530g = lVar.a();
        StringBuilder sb6 = new StringBuilder("NetSceneFinderSnsGetLiveObjectList pullType:");
        sb6.append(0);
        sb6.append(" lastBuffer:");
        sb6.append(gVar == null ? "null" : com.tencent.mm.sdk.platformtools.z2.b(gVar.f181696a));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSnsGetLiveObjectList", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2 A[LOOP:2: B:27:0x00a0->B:42:0x00d2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00dc A[EDGE_INSN: B:86:0x00dc->B:44:0x00dc BREAK  A[LOOP:2: B:27:0x00a0->B:42:0x00d2], SYNTHETIC] */
    @Override // qp2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N(int r22, int r23, int r24, java.lang.String r25, com.tencent.mm.network.v0 r26, byte[] r27) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.j6.N(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235531h = u0Var;
        return dispatch(sVar, this.f235530g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6847;
    }
}
