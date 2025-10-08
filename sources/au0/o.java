package au0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f9228d;

    /* renamed from: e */
    public final /* synthetic */ n1 f9229e;

    public o(q qVar, n1 n1Var) {
        this.f9228d = qVar;
        this.f9229e = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList;
        Object next;
        q qVar = this.f9228d;
        n1 n1Var = this.f9229e;
        if (qVar.d().get() < qVar.c().get() && !(n1Var instanceof gv0.c)) {
            x xVar = x.f9260a;
            int i16 = 0;
            if (xVar.e()) {
                synchronized (xVar.d()) {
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
                        x.f9260a.d().remove(lVar);
                    }
                    x xVar2 = x.f9260a;
                    xVar2.d().add(new oh5.l(Integer.valueOf(iHashCode), Long.valueOf(System.currentTimeMillis())));
                    m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect watch: " + n1Var.getClass().getName() + '@' + iHashCode + ", total=" + xVar2.d().size(), null);
                }
            }
            com.tencent.mm.modelbase.u0 u0Var = qVar.f9235e;
            s1 s1Var = u0Var instanceof s1 ? (s1) u0Var : null;
            if (s1Var != null) {
                synchronized (s1Var.f66678p) {
                    linkedList = new LinkedList(s1Var.f66672g);
                }
                if (!linkedList.isEmpty()) {
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        if (kotlin.jvm.internal.o.b((n1) it5.next(), n1Var) && (i16 = i16 + 1) < 0) {
                            ph5.c0.o();
                            throw null;
                        }
                    }
                }
            } else {
                i16 = -1;
            }
            m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect leaking callback to onSceneEnd: " + qVar.e() + ", leakCount=" + i16, null);
            LinkedHashMap linkedHashMapA = qVar.a();
            linkedHashMapA.put("leakCount", Integer.valueOf(i16));
            zn.a.a(10001, "errNetScene", null, linkedHashMapA, "LeakCallback", t0.f9252a.a(n1Var), qVar.b(), String.valueOf(i16));
        }
    }
}
