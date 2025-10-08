package com.tencent.mm.feature.appbrand.support;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.l0$$a;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@cv4.b
/* loaded from: classes8.dex */
public final class i extends bv4.w implements yr.e {
    static {
        new c(null);
    }

    @Override // yr.e
    public void C6(IEvent iEvent) {
    }

    @Override // yr.e
    public void P5() {
        if (a3.m()) {
            AtomicBoolean atomicBoolean = com.tencent.mm.plugin.appbrand.app.l0.f70817h;
            ((rd5.t0) rd5.t0.f344539d).b(new l0$$a(), "MicroMsg.AppBrandProcessSuicideLogic");
        }
    }

    @Override // yr.e
    public List o6() {
        int i16;
        List list;
        boolean zR = a3.r(a3.f181961b);
        ph5.p0 p0Var = ph5.p0.f327427d;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        Object[] objArr = null;
        if (zR) {
            AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap = (AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap) df0.a.d(iPCVoid, g.f61969a);
            if (appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap != null && (list = appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap.f61939d) != null) {
                return list;
            }
            m2.e("MicroMsg.AppBrandProcessManagerServiceAnyProcess", "getAllProcesses(), by mm, ipc failed", null);
            return p0Var;
        }
        LinkedList linkedList = new LinkedList();
        b8 b8VarB = rq4.b.b(a3.f181960a);
        String[] strArr = rg0.j1.f345510l;
        int i17 = 0;
        while (i17 < 5) {
            String str = a3.f181961b + strArr[i17];
            if (str != null && b8VarB.f181996a.indexOfKey(str.hashCode()) >= 0) {
                AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess = (AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess) com.tencent.mm.ipcinvoker.f.b(str, iPCVoid, h.f61970a);
                if (appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess != null) {
                    linkedList.add(appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess);
                } else {
                    m2.e("MicroMsg.AppBrandProcessManagerServiceAnyProcess", "getAllProcesses(), by each process, ipc ready process:" + str + " failed", objArr);
                }
                i16 = i17;
            } else {
                i16 = i17;
                linkedList.add(new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess(str, p0Var, wk5.i0.m(str, ":appbrand1", false, 2, objArr) ? yr.d.WAGAME : yr.d.WASERVICE, false, 0, 16, null));
            }
            i17 = i16 + 1;
            objArr = null;
        }
        return linkedList;
    }

    @Override // yr.e
    public void r4() {
        throw new oh5.k("An operation is not implemented: Not support");
    }

    @Override // yr.e
    public void wb(StartActivityFromAppBrandEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
    }
}
