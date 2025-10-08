package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.a55;
import wq4.bn4;
import wq4.g21;
import wq4.jp1;
import wq4.rz3;
import wq4.tz3;
import wq4.z45;

/* loaded from: classes3.dex */
public final class b4 extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(vh0.r rVar, int i16) {
        boolean zC;
        jp1 jp1Var;
        sh0.u uVar;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorPlayerController", "switchStream selectQualityCfg: " + i16, null);
        if (rVar != null) {
            ni0.s sVarQ0 = qb2.nc.f334681a.q0();
            if (sVarQ0 == null || (uVar = sVarQ0.G1) == null) {
                zC = false;
            } else {
                h62.z zVar = (h62.z) business(h62.z.class);
                zC = uVar.c(i16, rVar, 0, zVar != null ? zVar.C3() : null);
            }
            if (zC) {
                y52.i iVarLd = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld();
                zd2.x0 x0Var = (zd2.x0) business(zd2.x0.class);
                iVarLd.O0((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0), rVar.f381743b);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        bn4 bn4Var;
        a55 a55Var;
        a55 a55Var2;
        LinkedList linkedList;
        Object next;
        LinkedList linkedList2;
        Object next2;
        sh0.u uVar;
        vh0.g gVar;
        rz3 rz3Var;
        z45 z45Var;
        if (md2.k4.f304092a.B1() || g21Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorPlayerController", "checkPlayInfoControl isLivePlayInfoControlEnable: " + ((zd2.v0) business(zd2.v0.class)).A3 + " on_quality_change_info: " + ((bn4) g21Var.getCustom(36)), null);
        if (!((zd2.v0) business(zd2.v0.class)).A3 || (bn4Var = (bn4) g21Var.getCustom(36)) == null) {
            return;
        }
        int i16 = (int) bn4Var.getLong(0);
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            jp1 jp1Var = (jp1) g21Var.getCustom(3);
            StringBuilder sb6 = new StringBuilder("updateSdkInfoData liveInfo: ");
            sb6.append(jp1Var);
            sb6.append(" sdkInfo: ");
            sb6.append(jp1Var != null ? (tz3) jp1Var.getCustom(23) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorPlayerController", sb6.toString(), null);
            tz3 tz3Var = jp1Var != null ? (tz3) jp1Var.getCustom(23) : null;
            if (jp1Var == null || tz3Var == null) {
                return;
            }
            fe2.h.f228097a.e(getStore().getLiveRoomData(), "FinderLiveVisitorPlayerController", A3(), jp1Var, tz3Var);
            return;
        }
        int integer = bn4Var.getInteger(2);
        z45 z45Var2 = (z45) bn4Var.getCustom(1);
        StringBuilder sb7 = new StringBuilder("updateLocalQualityTagInfo selectQualityCfg: ");
        sb7.append(integer);
        sb7.append(" \nlastQualityInfo: ");
        vh0.i iVar = ((zd2.x0) business(zd2.x0.class)).f444319s;
        sb7.append((iVar == null || (gVar = iVar.f381704b) == null || (rz3Var = gVar.f381695o) == null || (z45Var = rz3Var.f409436p1) == null) ? null : qb2.da.f334269a.a(z45Var));
        sb7.append(" \nnewQualityInfo: ");
        sb7.append(z45Var2 != null ? qb2.da.f334269a.a(z45Var2) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorPlayerController", sb7.toString(), null);
        ei0.v0 v0Var = qb2.nc.f334685c;
        boolean z16 = v0Var instanceof ni0.s;
        ni0.s sVar = z16 ? (ni0.s) v0Var : null;
        ni0.s sVar2 = z16 ? (ni0.s) v0Var : null;
        vh0.g gVar2 = (sVar2 == null || (uVar = sVar2.G1) == null) ? null : uVar.f356127b;
        if (sVar == null || gVar2 == null) {
            return;
        }
        gVar2.f381695o.f409436p1 = z45Var2;
        vi0.g0 g0Var = vi0.g0.f381988a;
        sh0.u uVar2 = sVar.G1;
        xh0.w wVar = uVar2.f356126a;
        String strD = g0Var.d(wVar != null ? ((xh0.t) wVar).f423681m : null);
        if (strD == null) {
            strD = "";
        }
        long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
        lf0.g gVar3 = new lf0.g();
        int i17 = uVar2.f356130e;
        Set setKeySet = gVar2.f381691k.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        int iZ = ph5.n0.Z(setKeySet, Integer.valueOf(i17));
        if (z45Var2 == null || (linkedList2 = z45Var2.f415734d) == null) {
            a55Var = null;
        } else {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it.next();
                    if (((a55) next2).f394473d == iZ) {
                        break;
                    }
                }
            }
            a55Var = (a55) next2;
        }
        gVar3.s("liveId", Long.valueOf(j16));
        gVar3.s("lastStreamId", strD);
        gVar3.s("lastCdnQuality", Integer.valueOf(i17));
        gVar3.s("currentQualityDelete", Boolean.valueOf(a55Var == null));
        gVar3.s("targetCdnQuality", Integer.valueOf(integer));
        if (a55Var != null) {
            if (a55Var.f394474e == 1) {
                ah0.z.a(np2.b.f313277b, "livePlayError_autoSwitchStream", false, null, null, false, false, new a4(gVar3), 60, null);
                N3(gVar2.g(i17), i17);
                return;
            }
            return;
        }
        vh0.r rVarG = gVar2.g(integer);
        Set setKeySet2 = gVar2.f381691k.keySet();
        kotlin.jvm.internal.o.f(setKeySet2, "<get-keys>(...)");
        int iZ2 = ph5.n0.Z(setKeySet2, Integer.valueOf(integer));
        StringBuilder sb8 = new StringBuilder("updateLocalQualityTagInfo use targetIndex: ");
        sb8.append(iZ2);
        sb8.append(" lastQualityInfo: ");
        z45 z45Var3 = gVar2.f381695o.f409436p1;
        sb8.append(z45Var3 != null ? qb2.da.f334269a.a(z45Var3) : null);
        sb8.append(" targetLiveUrlInfo: ");
        sb8.append(rVarG);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorPlayerController", sb8.toString(), null);
        if (z45Var2 == null || (linkedList = z45Var2.f415734d) == null) {
            a55Var2 = null;
        } else {
            Iterator it5 = linkedList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (((a55) next).f394473d == iZ2) {
                        break;
                    }
                }
            }
            a55Var2 = (a55) next;
        }
        boolean z17 = a55Var2 != null;
        if (z17 && rVarG != null) {
            ah0.z.a(np2.b.f313277b, "livePlayError_autoSwitchStream", false, null, null, false, false, new z3(gVar3), 60, null);
            N3(rVarG, integer);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorPlayerController", "updateLocalQualityTagInfo return, isTargetQualityExit: " + z17 + " targetLiveUrlInfo: " + rVarG, null);
    }
}
