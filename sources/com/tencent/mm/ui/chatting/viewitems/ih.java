package com.tencent.mm.ui.chatting.viewitems;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class ih implements ym.l {

    /* renamed from: d */
    public WeakReference f191495d;

    @Override // ym.l
    public void C() {
    }

    @Override // ym.l
    public void G() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleChangedListener", "onChattingExitAnimEnd", null);
        WeakReference weakReference = this.f191495d;
        if (weakReference == null) {
            return;
        }
        nx4.c cVar = (nx4.c) weakReference.get();
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingLifecycleChangedListener", "onChattingExitAnimEnd ui is unull", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleChangedListener", "onChattingExitAnimEnd ui:%s", cVar);
        nt0.k2.d().e(lh.a(cVar));
        ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) cVar.f315255c.a(ym.j.class))).c(this);
        vt0.q0 q0Var = (vt0.q0) bv4.n0.c(vt0.q0.class);
        String strA = lh.a(cVar);
        synchronized (((ca1.k2) q0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "removeOnUpdatbleMsgInfoChange token:%s", strA);
            List<ca1.e2> list = (List) ((HashMap) ca1.k2.f21177e).get(strA);
            if (list == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaUpdateableMsgService", "[removeOnUpdatbleMsgInfoChange]getUpdatableMsgWorkers is null, err", null);
                return;
            }
            for (ca1.e2 e2Var : list) {
                e2Var.getClass();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ca1.j2.INSTANCE.f21171d;
                concurrentHashMap.size();
                concurrentHashMap.remove(Integer.valueOf(e2Var.f21135b.hashCode()));
            }
            ((HashMap) ca1.k2.f21177e).remove(strA);
        }
    }

    @Override // ym.l
    public void H() {
    }

    @Override // ym.l
    public void a() {
    }

    @Override // ym.l
    public void w() {
        ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "startUpdatbleMsgInfoChange", null);
        ca1.j2 j2Var = ca1.j2.INSTANCE;
        synchronized (j2Var) {
            j2Var.f21172e.set(false);
            j2Var.h();
            j2Var.f21173f.set(0);
        }
    }

    @Override // ym.l
    public void x() {
        ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "stopOnUpdatbleMsgInfoChange", null);
        ca1.j2 j2Var = ca1.j2.INSTANCE;
        synchronized (j2Var) {
            j2Var.f21172e.set(true);
        }
    }

    @Override // ym.l
    public void y() {
    }
}
