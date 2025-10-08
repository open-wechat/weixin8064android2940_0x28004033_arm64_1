package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public abstract class m implements be {

    /* renamed from: d, reason: collision with root package name */
    public final ce f81753d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f81754e = new LinkedList();

    public m(ce ceVar) {
        this.f81753d = ceVar;
    }

    public boolean d() {
        if (size() < 1) {
            return false;
        }
        final ae aeVar = (ae) this.f81754e.removeLast();
        if (this.f81753d != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.m$$a
                @Override // java.lang.Runnable
                public final void run() {
                    AppBrandRuntime appBrandRuntime = (AppBrandRuntime) ((p5) this.f81755d.f81753d).C.get();
                    if (appBrandRuntime == null || appBrandRuntime.d0() == null) {
                        return;
                    }
                    ia iaVar = appBrandRuntime.d0().f81564x;
                    long j16 = aeVar.f81369d;
                    iaVar.f81664c.remove(j16);
                    iaVar.f81662a.remove(j16);
                    iaVar.f81663b.remove(j16);
                }
            });
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        ListIterator listIterator = (ListIterator) this.f81754e.iterator();
        return new n(this, listIterator, listIterator);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.be
    public int size() {
        return this.f81754e.size();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.be
    public void v(ae aeVar) {
        this.f81754e.addLast(aeVar);
    }
}
