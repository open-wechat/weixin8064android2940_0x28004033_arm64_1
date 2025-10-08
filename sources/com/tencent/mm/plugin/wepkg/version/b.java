package com.tencent.mm.plugin.wepkg.version;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.event.ForceUpdateNotify;
import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.i;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.plugin.wepkg.model.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.g00;
import wq4.hw4;
import wq4.ly6;
import wq4.my6;
import wq4.ny6;
import wq4.py6;
import wq4.qy6;
import wq4.sy6;
import wq4.ty6;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g00 f178295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f178296e;

    public b(c cVar, g00 g00Var) {
        this.f178296e = cVar;
        this.f178295d = g00Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ny6 ny6Var;
        ArrayList arrayList;
        WepkgVersionUpdater$WepkgNetSceneProcessTask wepkgVersionUpdater$WepkgNetSceneProcessTask = this.f178296e.f178297a;
        int i16 = wepkgVersionUpdater$WepkgNetSceneProcessTask.f178289i;
        boolean z16 = wepkgVersionUpdater$WepkgNetSceneProcessTask.f178290m;
        g00 g00Var = this.f178295d;
        if (g00Var == null) {
            return;
        }
        LinkedList linkedList = g00Var.f399544d;
        if (x8.L0(linkedList)) {
            m2.e("MicroMsg.Wepkg.WepkgManager", "response.PkgList.size() is empty", null);
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            hw4 hw4Var = (hw4) it.next();
            if (hw4Var != null) {
                String str = hw4Var.f401108d;
                qy6 qy6Var = hw4Var.f401109e;
                my6 my6Var = hw4Var.f401111g;
                if (!x8.K0(str)) {
                    if (my6Var != null) {
                        if (my6Var.f405262e) {
                            m2.j("MicroMsg.Wepkg.WepkgManager", "wepkg reload now", null);
                            g0.INSTANCE.idkeyStat(859L, 17L, 1L, false);
                            if (hw4Var.f401110f != null) {
                                ((HashSet) ForceUpdateNotify.f178112e).add(hw4Var.f401108d);
                            }
                        }
                        if (my6Var.f405261d) {
                            i.c().e(str, 2, 3);
                        }
                    }
                    if (qy6Var != null && (ny6Var = qy6Var.f408589e) != null) {
                        if (x8.K0(ny6Var.f406134d)) {
                            o0.f(str, null);
                            g0.INSTANCE.idkeyStat(859L, 18L, 1L, false);
                        } else {
                            o0.i(str, qy6Var.f408589e.f406135e, r9.f406136f, r9.f406137g);
                            WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
                            wepkgCrossProcessTask.f178127h = 3009;
                            wepkgCrossProcessTask.f178128i.f178158d = str;
                            if (a3.q()) {
                                wepkgCrossProcessTask.w();
                            } else {
                                wepkgCrossProcessTask.e();
                            }
                            WepkgCrossProcessTask wepkgCrossProcessTask2 = new WepkgCrossProcessTask();
                            wepkgCrossProcessTask2.f178127h = WearableStatusCodes.DUPLICATE_CAPABILITY;
                            wepkgCrossProcessTask2.f178131o.f178147e = str;
                            if (a3.q()) {
                                wepkgCrossProcessTask2.w();
                            } else {
                                wepkgCrossProcessTask2.e();
                            }
                            if (z16) {
                                ty6 ty6Var = hw4Var.f401110f;
                                if (ty6Var == null) {
                                    arrayList = null;
                                } else {
                                    ly6 ly6Var = ty6Var.f411159f;
                                    sy6 sy6Var = ty6Var.f411160g;
                                    arrayList = new ArrayList();
                                    if (ly6Var != null && ly6Var.f404519d != null) {
                                        arrayList.add(z2.a(hw4Var.f401108d + ly6Var.f404519d.f406901e));
                                    }
                                    if (sy6Var != null) {
                                        LinkedList linkedList2 = sy6Var.f410293d;
                                        if (!x8.L0(linkedList2)) {
                                            Iterator it5 = linkedList2.iterator();
                                            while (it5.hasNext()) {
                                                py6 py6Var = (py6) it5.next();
                                                if (py6Var != null && py6Var.f407797f != null) {
                                                    arrayList.add(z2.a(hw4Var.f401108d + py6Var.f407797f.f406901e));
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!x8.L0(arrayList)) {
                                    hashSet.addAll(arrayList);
                                }
                            }
                            arrayList2.add(hw4Var);
                        }
                    }
                }
            }
        }
        ForceUpdateNotify.a();
        gm4.d dVar = gm4.b.f254580a;
        dVar.getClass();
        if (hashSet.isEmpty()) {
            g0.INSTANCE.idkeyStat(859L, 20L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(859L, 21L, 1L, false);
            gm4.c cVar = new gm4.c(dVar);
            cVar.f254581a = hashSet.size();
            cVar.f254582b = 0L;
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                ((ConcurrentHashMap) dVar.f254583a).put((String) it6.next(), cVar);
            }
        }
        if (x8.L0(arrayList2)) {
            return;
        }
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            p0.b().e((hw4) it7.next(), i16);
        }
    }
}
