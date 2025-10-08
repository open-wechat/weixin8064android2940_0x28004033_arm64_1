package com.tencent.mm.plugin.wepkg.version;

import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.g0;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.plugin.wepkg.utils.n;
import com.tencent.mm.plugin.wepkg.version.WepkgVersionUpdater$WepkgNetSceneProcessTask;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.m10;

/* loaded from: classes6.dex */
public abstract class f {
    public static void a(List list, int i16) {
        if (x8.L0(list)) {
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        b(hashSet, i16, -1, false);
    }

    public static void b(Set set, int i16, int i17, boolean z16) {
        if (set == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x8.K0(str)) {
                stringBuffer.append(str);
                stringBuffer.append(";");
                m10 m10Var = new m10();
                m10Var.f404582d = str;
                m10Var.f404584f = i16;
                WepkgVersion wepkgVersionD = o0.d(str);
                if (wepkgVersionD == null) {
                    m10Var.f404583e = "";
                    linkedList.add(m10Var);
                } else {
                    m10Var.f404583e = wepkgVersionD.f178160f;
                    Object obj = n.f178285a;
                    if (Math.abs((x8.i1() - wepkgVersionD.f178171t) + wepkgVersionD.f178164m) >= wepkgVersionD.f178164m) {
                        linkedList.add(m10Var);
                        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
                        wepkgCrossProcessTask.f178127h = 3003;
                        wepkgCrossProcessTask.f178128i.f178158d = str;
                        if (a3.q()) {
                            n.d().postToWorker(new g0(wepkgCrossProcessTask));
                        } else {
                            wepkgCrossProcessTask.d();
                        }
                    } else {
                        stringBuffer2.append(str);
                        stringBuffer2.append(";");
                    }
                }
            }
        }
        m2.j("MicroMsg.Wepkg.WepkgVersionUpdater", "All wepkg list[%s] to update, excluded wepkg list[%s], scene:%d, downloadTriggerType:%d, isReportSize:%b", stringBuffer.toString(), stringBuffer2.toString(), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        if (x8.L0(linkedList) || linkedList.size() == 0) {
            return;
        }
        WepkgVersionUpdater$WepkgNetSceneProcessTask wepkgVersionUpdater$WepkgNetSceneProcessTask = new WepkgVersionUpdater$WepkgNetSceneProcessTask();
        wepkgVersionUpdater$WepkgNetSceneProcessTask.f178289i = i17;
        wepkgVersionUpdater$WepkgNetSceneProcessTask.f178290m = z16;
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            m10 m10Var2 = (m10) it5.next();
            WepkgVersionUpdater$WepkgNetSceneProcessTask.WepkgCheckReq wepkgCheckReq = new WepkgVersionUpdater$WepkgNetSceneProcessTask.WepkgCheckReq(null);
            wepkgCheckReq.f178291d = m10Var2.f404582d;
            wepkgCheckReq.f178292e = m10Var2.f404583e;
            wepkgCheckReq.f178293f = m10Var2.f404584f;
            ((ArrayList) wepkgVersionUpdater$WepkgNetSceneProcessTask.f178288h).add(wepkgCheckReq);
        }
        if (a3.q()) {
            n.d().postToWorker(new a(wepkgVersionUpdater$WepkgNetSceneProcessTask));
        } else {
            wepkgVersionUpdater$WepkgNetSceneProcessTask.d();
        }
    }
}
