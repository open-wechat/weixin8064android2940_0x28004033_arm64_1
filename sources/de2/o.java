package de2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import x52.nl;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f210482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210483e;

    public o(k4 k4Var) {
        this.f210483e = k4Var;
    }

    public final boolean a() {
        return this.f210482d;
    }

    public final void b(boolean z16) {
        this.f210482d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.r0 r0Var;
        boolean z16 = false;
        this.f210482d = false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f210483e.f210430f, "getNewAnchorPkRunnable invoke", null);
        td2.a aVar = this.f210483e.f389172c;
        if (aVar == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (r0Var = (i72.r0) liveRoomControllerStore.controller(i72.r0.class)) == null) {
            return;
        }
        if (((Number) ((o32.g) ((oh5.n) nl.f420579w0).getValue()).p()).intValue() != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "getNewAnchorPkInfoData x switch is close", null);
            return;
        }
        HashMap map = new HashMap();
        List<xd2.p> list = ((zd2.d4) r0Var.business(zd2.d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        synchronized (list) {
            for (xd2.p pVar : list) {
                String str = pVar.f422719a;
                if (str == null) {
                    str = "";
                }
                map.put(str, pVar);
            }
        }
        List<xd2.p> list2 = ((zd2.d4) r0Var.business(zd2.d4.class)).f443708t;
        kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserTempList>(...)");
        synchronized (list2) {
            for (xd2.p pVar2 : list2) {
                String str2 = pVar2.f422719a;
                if (str2 == null) {
                    str2 = "";
                }
                map.put(str2, pVar2);
            }
        }
        ArrayList arrayList = ki0.v.f289678a.f289679a;
        kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ki0.t tVar = (ki0.t) it.next();
            if (tVar != null && map.get(tVar.f289670d) == null && !z16) {
                z16 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "getNewAnchorPkInfoData isNeedRequest: " + z16 + " anchorCacheMap: " + map, null);
        if (z16) {
            ld2.u.d(r0Var, kotlinx.coroutines.p1.f293216c, null, new i72.l0(r0Var, map, null), 2, null);
        }
    }
}
