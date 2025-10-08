package au0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class u implements u0 {
    public final void a(n1 n1Var) {
        Object next;
        x xVar = x.f9260a;
        synchronized (xVar.d()) {
            int size = xVar.d().size();
            int iHashCode = n1Var.hashCode();
            Iterator it = xVar.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((Number) ((oh5.l) next).f319907d).intValue() == iHashCode) {
                        break;
                    }
                }
            }
            oh5.l lVar = (oh5.l) next;
            if (lVar != null) {
                m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect watch-removed: " + n1Var.getClass().getName() + '@' + iHashCode + ", total=" + size, null);
                zn.a.a(10001, "errNetScene", new Throwable(), null, "WatchRemoved", t0.f9252a.a(n1Var), String.valueOf(size), String.valueOf(System.currentTimeMillis() - ((Number) lVar.f319908e).longValue()));
            }
        }
        if (t0.f9252a.b()) {
            n1Var.trackState().g(301);
            synchronized (t0.f9254c) {
                m2.j("MicroMsg.NetSceneTracker", "#onDequeueNetScene: " + ((l0) ((Map) t0.f9255d.getValue()).remove(Integer.valueOf(n1Var.hashCode()))) + '@' + n1Var.hashCode(), null);
            }
        }
    }

    public final void b(n1 netScene) {
        t0 t0Var = t0.f9252a;
        kotlin.jvm.internal.o.g(netScene, "netScene");
        if (t0Var.b()) {
            netScene.trackState().g(210);
            synchronized (t0.f9254c) {
                l0 l0VarC = t0Var.c(netScene);
                m2.j("MicroMsg.NetSceneTracker", "#onEnqueueNetScene: " + l0VarC + '@' + netScene.hashCode(), null);
                ((Map) t0.f9255d.getValue()).put(Integer.valueOf(netScene.hashCode()), l0VarC);
            }
        }
    }
}
