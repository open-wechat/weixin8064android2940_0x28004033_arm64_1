package com.tencent.mm.plugin.magicbrush;

import android.os.HandlerThread;
import java.util.Set;

@cv4.b
/* loaded from: classes8.dex */
public final class g5 extends bv4.w implements g4 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f139273d = oh5.h.a(f5.f139205d);

    public j23.e0 aa(String bizName) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        n23.k kVar = (n23.k) ((oh5.n) this.f139273d).getValue();
        kVar.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!j23.k0.f276227b.contains(bizName)) {
            throw new IllegalArgumentException("create Biz with invalid name ".concat(bizName));
        }
        String str2 = bizName + '-' + System.currentTimeMillis();
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("MagicBrush_" + str2, 5);
        handlerThreadA.start();
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushClientMgr", "createBiz " + str2, null);
        p23.r0 r0Var = new p23.r0(kVar.f308345d, str2, handlerThreadA, new n23.f(kVar), new n23.g(kVar));
        kVar.f308346e.put(str2, r0Var);
        p4 p4Var = p4.f139357a;
        Set set = p4.f139363g;
        synchronized (set) {
            set.add(str2);
            p4.f139362f = p4Var.a(set);
        }
        e4 e4Var = kVar.f308348g;
        if (e4Var != null) {
            r0Var.z(new p23.l0(r0Var, e4Var));
        }
        return r0Var;
    }
}
