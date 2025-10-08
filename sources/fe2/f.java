package fe2;

import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.rtmp.TXLivePlayConfig;
import qb2.de;
import qb2.nc;
import wq4.cr1;
import wq4.jp1;
import wq4.ns1;
import wq4.tz3;
import wq4.v61;

/* loaded from: classes3.dex */
public final class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5 f228079a;

    public f(l5 l5Var) {
        this.f228079a = l5Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws Throwable {
        td2.c cVar;
        ni0.s sVarC;
        de deVar;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        v61 v61Var = (v61) fVar.f66523d;
        jp1 jp1Var = (jp1) v61Var.getCustom(3);
        tz3 tz3Var = (tz3) v61Var.getCustom(2);
        String str = this.f228079a.f228160f;
        StringBuilder sb6 = new StringBuilder("JoinLiveCallback2 errType:");
        sb6.append(fVar.f66520a);
        sb6.append(" errCode:");
        sb6.append(fVar.f66521b);
        sb6.append(" errMsg:");
        sb6.append(fVar.f66522c);
        sb6.append(",respLiveInfo:");
        sb6.append(jp1Var != null ? jp1Var.hashCode() : 0);
        sb6.append(',');
        sb6.append(qd2.a.f335566a.y(jp1Var));
        sb6.append(",respLiveSdkInfo is null:");
        sb6.append(tz3Var == null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && jp1Var != null && tz3Var != null) {
            l5 l5Var = this.f228079a;
            ((zd2.x0) l5Var.c(zd2.x0.class)).T3(tz3Var, jp1Var, v61Var.getByteString(1));
            zd2.v0 v0Var = (zd2.v0) l5Var.c(zd2.v0.class);
            jp1 jp1Var2 = (jp1) v61Var.getCustom(3);
            v0Var.n5(jp1Var2 != null ? (int) jp1Var2.getLong(32) : 0);
            ((zd2.v0) l5Var.c(zd2.v0.class)).G1 = v61Var.getInteger(47);
            ((zd2.v0) l5Var.c(zd2.v0.class)).H1 = v61Var.getLong(42);
            ((h62.a0) l5Var.c(h62.a0.class)).A3(jp1Var, "updateLiveData");
            h hVar = h.f228097a;
            l5 l5Var2 = this.f228079a;
            hVar.e(l5Var2.f389186a, l5Var2.f228160f, l5Var2.f389182b, jp1Var, tz3Var);
            l5 l5Var3 = this.f228079a;
            boolean zW4 = ((zd2.v0) l5Var3.c(zd2.v0.class)).W4();
            String str2 = l5Var3.f228160f;
            StringBuilder sb7 = new StringBuilder("JoinLiveCallback2 isDestroyed:");
            td2.c cVar2 = l5Var3.f389183c;
            sb7.append(cVar2 != null ? Boolean.valueOf(cVar2.isDestroyed()) : null);
            sb7.append(",isLiveStart:");
            sb7.append(zW4);
            sb7.append(",liveRoomModel:");
            sb7.append(((zd2.x0) l5Var3.c(zd2.x0.class)).f444319s);
            sb7.append(", liveExtFlag:");
            sb7.append(((zd2.v0) l5Var3.c(zd2.v0.class)).G1);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
            h90 h90Var = l5Var3.f228163g;
            if (h90Var != null) {
                h90Var.E1(true);
            }
            ni0.s sVarC2 = l5Var3.C();
            if (sVarC2 != null) {
                sVarC2.u0(l5Var3);
            }
            h90 h90Var2 = l5Var3.f228163g;
            if (h90Var2 != null) {
                h90Var2.K0(0);
            }
            h90 h90Var3 = l5Var3.f228163g;
            if (h90Var3 != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                TXLivePlayConfig tXLivePlayConfigG0 = k4Var.g0(l5Var3.f228160f);
                tb2.e eVar = l5Var3.f389186a;
                td2.c cVar3 = l5Var3.f389183c;
                h90.D1(h90Var3, 0, tXLivePlayConfigG0, k4Var.U0(eVar, cVar3 != null ? cVar3.isLandscape() : false, false), false, false, null, null, 105, null);
            }
            if (zW4) {
                hVar.b(l5Var3);
            } else {
                l5Var3.U(false);
            }
            nc ncVar = nc.f334681a;
            long j16 = ((zd2.x0) l5Var3.c(zd2.x0.class)).f444317q.getLong(0);
            de deVar2 = nc.f334688d0;
            boolean z16 = deVar2 != null && deVar2.f334274b;
            if (!z16 && (deVar = nc.f334688d0) != null) {
                deVar.a();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "resetHeartBeat liveId:" + j16 + " delay:0 heartBeatFinish:" + z16 + '!', null);
            ncVar.v(0L, j16);
            td2.c cVar4 = l5Var3.f389183c;
            if (cVar4 != null) {
                md2.k4.f304092a.j3(l5Var3.f389186a, cVar4, false);
            }
            vh0.i iVar = ((zd2.x0) l5Var3.c(zd2.x0.class)).f444319s;
            if (iVar != null && (sVarC = l5Var3.C()) != null) {
                sh0.h.j(sVarC, iVar, false, false, 4, null);
            }
            l5Var3.s();
            l5Var3.v((ns1) v61Var.getCustom(4));
            md2.k4 k4Var2 = md2.k4.f304092a;
            if (!k4Var2.V1(l5Var3.f389186a) && !k4Var2.j2(l5Var3.f389186a) && (cVar = l5Var3.f389183c) != null) {
                k4Var2.E2(l5Var3.f389186a, cVar);
            }
            td2.c cVar5 = l5Var3.f389183c;
            if (cVar5 != null) {
                jp1 jp1Var3 = (jp1) v61Var.getCustom(3);
                cVar5.processFinderLiveLayerShowInfo(jp1Var3 != null ? (cr1) jp1Var3.getCustom(25) : null);
            }
            td2.c cVar6 = this.f228079a.f389183c;
            if (cVar6 != null) {
                com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(cVar6, false, 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
