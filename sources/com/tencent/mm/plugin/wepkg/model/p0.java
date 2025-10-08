package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.autogen.events.GetEntranceStateEvent;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.shadow.dynamic.host.FailedException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.hw4;
import wq4.ly6;
import wq4.ny6;
import wq4.oy6;
import wq4.py6;
import wq4.qy6;
import wq4.ry6;
import wq4.sy6;
import wq4.ty6;

/* loaded from: classes6.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile p0 f178236a;

    public static p0 b() {
        if (f178236a == null) {
            synchronized (p0.class) {
                if (f178236a == null) {
                    f178236a = new p0();
                }
            }
        }
        return f178236a;
    }

    public final void a(String str, boolean z16) {
        if (x8.K0(str)) {
            f(z16, str, 3);
            return;
        }
        List listB = o0.b(str);
        if (!x8.L0(listB)) {
            m2.j("MicroMsg.Wepkg.WepkgUpdater", "WepkgPreloadFile downloadComplete:false list.size:%s", Integer.valueOf(listB.size()));
            f(z16, str, 1);
            return;
        }
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3006;
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        wepkgVersion.f178158d = str;
        wepkgVersion.f178175x = true;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        WepkgVersion wepkgVersionD = o0.d(str);
        if (wepkgVersionD != null && wepkgVersionD.f178172u != 0) {
            com.tencent.mm.plugin.wepkg.utils.a.c("downloadCompleteTime", "", wepkgVersionD.f178158d, wepkgVersionD.f178160f, -1L, System.currentTimeMillis() - (wepkgVersionD.f178172u * 1000), null);
            WepkgCrossProcessTask wepkgCrossProcessTask2 = new WepkgCrossProcessTask();
            wepkgCrossProcessTask2.f178127h = FailedException.ERROR_CODE_RELOAD_RUNTIME_EXCEPTION;
            wepkgCrossProcessTask2.f178128i.f178158d = str;
            if (a3.q()) {
                wepkgCrossProcessTask2.w();
            } else {
                wepkgCrossProcessTask2.e();
            }
        }
        f(z16, str, 0);
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "WepkgPreloadFile downloadComplete:true", null);
    }

    public final void c(String str, List list, boolean z16) {
        try {
            if (x8.L0(list)) {
                m2.j("MicroMsg.Wepkg.WepkgUpdater", "loopDownload WepkgPreloadFile is empty", null);
                a(str, z16);
                return;
            }
            WepkgPreloadFile wepkgPreloadFile = (WepkgPreloadFile) list.remove(0);
            if (wepkgPreloadFile == null) {
                m2.j("MicroMsg.Wepkg.WepkgUpdater", "download item is null, to loop", null);
                c(str, list, z16);
            } else {
                m2.j("MicroMsg.Wepkg.WepkgUpdater", "download preload files pkgid:%s, version:%s, rid:%s", wepkgPreloadFile.f178147e, wepkgPreloadFile.f178148f, wepkgPreloadFile.f178150h);
                s0 s0Var = new s0(this, str, list, z16);
                s0Var.f178178a = wepkgPreloadFile;
                o0.a(2, wepkgPreloadFile.f178147e, wepkgPreloadFile.f178150h, wepkgPreloadFile.f178153n, wepkgPreloadFile.f178154o, wepkgPreloadFile.f178148f, wepkgPreloadFile.f178152m, wepkgPreloadFile.f178155p, s0Var);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.Wepkg.WepkgUpdater", "loopDownload err:%s", e16.getMessage());
        }
    }

    public void d(String str, boolean z16) {
        if (x8.K0(str)) {
            f(z16, str, 3);
            return;
        }
        q0 q0Var = new q0(this, z16, str);
        q0Var.f178178a = str;
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "start update wepkg. pkgid:%s, isAutoUpdate:%s", str, Boolean.valueOf(z16));
        if (x8.K0(str)) {
            f(z16, str, 3);
            return;
        }
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "update big package. pkgid:%s, isAutoUpdate:%s", str, Boolean.valueOf(z16));
        WepkgVersion wepkgVersionD = o0.d(str);
        if (wepkgVersionD == null) {
            f(z16, str, 3);
            return;
        }
        if (!wepkgVersionD.f178174w) {
            o0.a(1, wepkgVersionD.f178158d, "", wepkgVersionD.f178168q, wepkgVersionD.f178169r, wepkgVersionD.f178160f, wepkgVersionD.f178167p, wepkgVersionD.f178170s, new r0(this, q0Var, z16, str));
            return;
        }
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178117f = true;
        wepkgCrossProcessTask.f178118g = true;
        q0Var.a(wepkgCrossProcessTask);
    }

    public void e(hw4 hw4Var, int i16) {
        ty6 ty6Var;
        ly6 ly6Var;
        oy6 oy6Var;
        ry6 ry6Var;
        oy6 oy6Var2;
        if (hw4Var == null || (ty6Var = hw4Var.f401110f) == null) {
            m2.j("MicroMsg.Wepkg.WepkgUpdater", "dont need to update wepkg", null);
            if (hw4Var != null) {
                d(hw4Var.f401108d, false);
                return;
            }
            return;
        }
        ly6 ly6Var2 = ty6Var.f411159f;
        sy6 sy6Var = ty6Var.f411160g;
        if (ly6Var2 == null && sy6Var == null) {
            m2.j("MicroMsg.Wepkg.WepkgUpdater", "bigPackage is null and preloadFiles is null", null);
            i.c().e(hw4Var.f401108d, 2, 5);
            return;
        }
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 2002;
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        wepkgVersion.getClass();
        wepkgVersion.f178158d = hw4Var.f401108d;
        qy6 qy6Var = hw4Var.f401109e;
        ty6 ty6Var2 = hw4Var.f401110f;
        if (qy6Var != null) {
            wepkgVersion.f178159e = qy6Var.f408588d;
            ny6 ny6Var = qy6Var.f408589e;
            if (ny6Var != null) {
                wepkgVersion.f178160f = ny6Var.f406134d;
                wepkgVersion.f178162h = ny6Var.f406135e;
                wepkgVersion.f178163i = ny6Var.f406136f;
                wepkgVersion.f178164m = ny6Var.f406137g;
            }
        }
        if (ty6Var2 != null) {
            wepkgVersion.f178166o = ty6Var2.f411157d;
            wepkgVersion.f178173v = ty6Var2.f411158e;
            ly6 ly6Var3 = ty6Var2.f411159f;
            if (ly6Var3 == null || (oy6Var2 = ly6Var3.f404519d) == null || x8.K0(oy6Var2.f406901e)) {
                wepkgVersion.f178174w = true;
            } else {
                oy6 oy6Var3 = ly6Var3.f404519d;
                wepkgVersion.f178167p = oy6Var3.f406900d;
                wepkgVersion.f178168q = oy6Var3.f406901e;
                wepkgVersion.f178169r = oy6Var3.f406903g;
                wepkgVersion.f178170s = oy6Var3.f406902f;
                wepkgVersion.f178174w = false;
            }
            sy6 sy6Var2 = ty6Var2.f411160g;
            if (sy6Var2 != null) {
                wepkgVersion.f178176y = sy6Var2.f410294e;
            }
            if (sy6Var2 == null || x8.L0(sy6Var2.f410293d) || !sy6Var2.f410294e) {
                wepkgVersion.f178175x = true;
            } else {
                wepkgVersion.f178175x = false;
            }
            wepkgVersion.f178177z = 0;
        }
        wepkgVersion.A = i16;
        WePkgDiffInfo wePkgDiffInfo = wepkgCrossProcessTask.f178130n;
        wePkgDiffInfo.getClass();
        ty6 ty6Var3 = hw4Var.f401110f;
        if (ty6Var3 != null && (ly6Var = ty6Var3.f411159f) != null && (oy6Var = ly6Var.f404519d) != null && (ry6Var = oy6Var.f406904h) != null && !x8.K0(ry6Var.f409397e)) {
            ry6 ry6Var2 = hw4Var.f401110f.f411159f.f404519d.f406904h;
            wePkgDiffInfo.f178122g = hw4Var.f401109e.f408589e.f406134d;
            wePkgDiffInfo.f178119d = hw4Var.f401108d;
            wePkgDiffInfo.f178123h = ry6Var2.f409397e;
            wePkgDiffInfo.f178124i = ry6Var2.f409396d;
            wePkgDiffInfo.f178125m = ry6Var2.f409399g;
            wePkgDiffInfo.f178126n = ry6Var2.f409398f;
        }
        sy6 sy6Var3 = hw4Var.f401110f.f411160g;
        if (sy6Var3 != null) {
            LinkedList linkedList = sy6Var3.f410293d;
            if (!x8.L0(linkedList)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    py6 py6Var = (py6) it.next();
                    WepkgPreloadFile wepkgPreloadFile = new WepkgPreloadFile();
                    String str = hw4Var.f401108d;
                    String str2 = hw4Var.f401109e.f408589e.f406134d;
                    if (py6Var != null) {
                        wepkgPreloadFile.f178146d = com.tencent.mm.plugin.wepkg.utils.n.c(str, py6Var.f407795d);
                        wepkgPreloadFile.f178147e = str;
                        wepkgPreloadFile.f178148f = str2;
                        wepkgPreloadFile.f178150h = py6Var.f407795d;
                        wepkgPreloadFile.f178151i = py6Var.f407796e;
                        oy6 oy6Var4 = py6Var.f407797f;
                        if (oy6Var4 != null) {
                            wepkgPreloadFile.f178152m = oy6Var4.f406900d;
                            wepkgPreloadFile.f178153n = oy6Var4.f406901e;
                            wepkgPreloadFile.f178154o = oy6Var4.f406903g;
                            wepkgPreloadFile.f178155p = oy6Var4.f406902f;
                        }
                        wepkgPreloadFile.f178156q = false;
                    }
                    arrayList.add(wepkgPreloadFile);
                }
                wepkgCrossProcessTask.f178132p = arrayList;
            }
        }
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "downloadTriggerType:%d", Integer.valueOf(i16));
        if (i16 == -1 || i16 == 0) {
            d(hw4Var.f401108d, false);
            return;
        }
        if (i16 == 1) {
            if (com.tencent.mm.plugin.wepkg.utils.n.e(a3.f181960a)) {
                d(hw4Var.f401108d, false);
            }
        } else {
            if (i16 != 2) {
                return;
            }
            GetEntranceStateEvent getEntranceStateEvent = new GetEntranceStateEvent();
            getEntranceStateEvent.e();
            if (getEntranceStateEvent.f51739g.f214241a) {
                d(hw4Var.f401108d, false);
            }
        }
    }

    public final void f(boolean z16, String str, int i16) {
        if (z16) {
            WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
            wepkgNotifyEvent.f52338g.f214538a = 0;
            wepkgNotifyEvent.e();
        }
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = TXLiveConstants.PLAY_EVT_PLAY_END;
        wepkgCrossProcessTask.f178128i.f178158d = str;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        i.c().e(str, 3, 6);
    }
}
