package com.tencent.mm.feature.appbrand.support;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class m implements yr.b {

    /* renamed from: d */
    public final LinkedList f61986d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f61987e = new LinkedList();

    @Override // yr.b
    public boolean a() {
        com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) ph5.n0.V(this.f61986d);
        jVar.j();
        return jVar.l();
    }

    @Override // yr.b
    public void b() {
        LinkedList<com.tencent.mm.plugin.appbrand.task.j> linkedList = this.f61986d;
        ((com.tencent.mm.plugin.appbrand.task.j) ph5.n0.V(linkedList)).m();
        for (com.tencent.mm.plugin.appbrand.task.j jVar : linkedList) {
            jVar.getClass();
            jVar.f29158c = LuggageServiceType.f29144g;
            jVar.a();
            jVar.j();
            jVar.f83869n = false;
        }
    }

    @Override // yr.b
    /* renamed from: d */
    public yr.d getF61936f() {
        return kotlin.jvm.internal.o.b(com.tencent.mm.plugin.appbrand.task.x0.f84002n, getF61934d()) ? yr.d.WASERVICE : yr.d.WAGAME;
    }

    @Override // yr.b
    public void e() {
        if (!this.f61987e.isEmpty()) {
            String strI = ((com.tencent.mm.plugin.appbrand.task.j) ph5.n0.V(this.f61986d)).i();
            if (strI == null) {
                return;
            }
            com.tencent.mm.ipcinvoker.extension.l.a(strI, IPCVoid.f64407d, com.tencent.mm.plugin.appbrand.task.s1.class, null);
            return;
        }
        String f61934d = getF61934d();
        if (f61934d == null) {
            f61934d = "";
        }
        if (wk5.i0.l(f61934d, "appbrand1", false) && p4.f139359c) {
            m2.j("MicroMsg.AppBrandProcessManagerServiceImpl", "releasePreloadedAndSparedEnvironment skip appbrand1 for mb2.0", null);
        } else {
            b();
        }
    }

    @Override // yr.b
    /* renamed from: f */
    public String getF61934d() {
        return ((com.tencent.mm.plugin.appbrand.task.j) ph5.n0.V(this.f61986d)).i();
    }

    @Override // yr.b
    /* renamed from: g */
    public List getF61935e() {
        return this.f61987e;
    }

    @Override // yr.b
    public boolean h() {
        LinkedList linkedList = this.f61986d;
        if ((linkedList instanceof Collection) && linkedList.isEmpty()) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (((com.tencent.mm.plugin.appbrand.task.j) it.next()).f83868m) {
                return true;
            }
        }
        return false;
    }
}
