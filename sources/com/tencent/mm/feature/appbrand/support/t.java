package com.tencent.mm.feature.appbrand.support;

import android.os.Parcelable;
import com.tencent.luggage.sdk.launching.OnWXAppResultXPCWrapper;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class t extends bv4.w implements yr.e {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yr.e
    public void C6(IEvent iEvent) {
        if (iEvent == 0) {
            return;
        }
        for (yr.b bVar : o6()) {
            if (kotlin.jvm.internal.o.b(bVar.getF61934d(), a3.f181961b)) {
                iEvent.e();
            } else if (bVar.a()) {
                String f61934d = bVar.getF61934d();
                kotlin.jvm.internal.o.f(f61934d, "processName(...)");
                com.tencent.mm.ipcinvoker.f.a(f61934d, new OnWXAppResultXPCWrapper.SafeParcelableWrapper((Parcelable) iEvent), n.f61988d, null);
            }
        }
    }

    @Override // yr.e
    public void P5() {
    }

    public final com.tencent.mm.plugin.appbrand.task.s0 aa() {
        try {
            return com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
        } catch (Throwable th6) {
            m2.e("MicroMsg.AppBrandProcessManagerServiceImpl", "safeGetProcessManager failed " + th6, null);
            if (a3.q()) {
                return null;
            }
            throw new UnsupportedOperationException("Only supported in main process", th6);
        }
    }

    @Override // yr.e
    public List o6() {
        com.tencent.mm.plugin.appbrand.task.s0 s0VarAa = aa();
        if (s0VarAa == null) {
            return ph5.p0.f327427d;
        }
        if (!(s0VarAa instanceof com.tencent.mm.plugin.appbrand.task.x0)) {
            List listK = s0VarAa.k();
            ArrayList arrayList = new ArrayList(ph5.d0.q(listK, 10));
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                arrayList.add(new l((com.tencent.mm.plugin.appbrand.task.j) it.next(), this));
            }
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (com.tencent.mm.plugin.appbrand.task.j jVar : ((com.tencent.mm.plugin.appbrand.task.x0) s0VarAa).k()) {
            String strI = jVar.i();
            if (strI != null) {
                m mVar = (m) linkedHashMap.get(strI);
                if (mVar == null) {
                    mVar = new m();
                    linkedHashMap.put(strI, mVar);
                }
                mVar.f61986d.add(jVar);
                for (com.tencent.luggage.sdk.processes.s sVar : jVar.h()) {
                    LinkedList linkedList = mVar.f61987e;
                    kotlin.jvm.internal.o.e(sVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.task.AppBrandMiniProgramRecord");
                    linkedList.add(new s((com.tencent.mm.plugin.appbrand.task.n) sVar));
                }
            }
        }
        return new LinkedList(linkedHashMap.values());
    }

    @Override // yr.e
    public void r4() {
        com.tencent.mm.plugin.appbrand.task.s0 s0VarAa = aa();
        if (s0VarAa != null) {
            s0VarAa.q(com.tencent.luggage.sdk.processes.c.f29150h);
        }
    }

    @Override // yr.e
    public void wb(StartActivityFromAppBrandEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new r(this, event, null), 3, null);
    }
}
