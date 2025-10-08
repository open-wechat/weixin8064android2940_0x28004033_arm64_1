package qb2;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class rc {

    /* renamed from: a */
    public static final rc f334874a = new rc();

    /* renamed from: b */
    public static final rj.l f334875b = new rj.l(10);

    public static /* synthetic */ void b(rc rcVar, aj0.c cVar, long j16, qc qcVar, boolean z16, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        rcVar.a(cVar, j16, qcVar, z16);
    }

    public final void a(aj0.c statusMonitor, long j16, qc scene, boolean z16) {
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(scene, "scene");
        nc ncVar = nc.f334681a;
        zd2.d dVar = (zd2.d) ncVar.i(zd2.d.class);
        boolean zA3 = dVar != null ? dVar.A3() : false;
        StringBuilder sb6 = new StringBuilder("#checkTriggerShow liveId=");
        sb6.append(j16);
        sb6.append(" scene=");
        sb6.append(scene);
        sb6.append(" shakeBtn=");
        sb6.append(z16);
        sb6.append(" isAnchorFollowed:");
        sb6.append(zA3);
        sb6.append(" isBizMode=");
        zd2.d dVar2 = (zd2.d) ncVar.i(zd2.d.class);
        sb6.append(dVar2 != null ? dVar2.f443676f : false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveShowFollowBtnLogic", sb6.toString(), null);
        if (z16 && !zA3) {
            aj0.b bVar = aj0.b.V;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SHAKE_VIEW", z16);
            statusMonitor.statusChange(bVar, bundle);
        }
        rj.l lVar = f334875b;
        if (lVar.k(Long.valueOf(j16))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveShowFollowBtnLogic", "#checkTriggerShow out", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveShowFollowBtnLogic", "#checkTriggerShow come in", null);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        lVar.put(Long.valueOf(j16), new pc(scene, strValueOf));
        if (zA3) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.r1 r1Var = yc2.r1.f434426f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("follow_icon_expose_condition", String.valueOf(scene.ordinal()));
        linkedHashMap.put("follow_icon_expose_condition_sessionid", strValueOf);
        pp2.qa.w4((pp2.qa) mVarC, r1Var, linkedHashMap, null, null, null, null, false, 124, null);
    }
}
