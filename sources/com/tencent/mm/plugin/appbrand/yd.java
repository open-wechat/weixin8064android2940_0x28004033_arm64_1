package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class yd implements zd {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentSkipListSet f86913a = new ConcurrentSkipListSet(new td(this));

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f86914b = new AtomicBoolean(false);

    @Override // com.tencent.mm.plugin.appbrand.zd
    public void a(String str) {
        e(new wd(this, str));
    }

    @Override // com.tencent.mm.plugin.appbrand.zd
    public void b() {
        e(new xd(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.zd
    public void c() {
        e(new vd(this));
        this.f86914b.set(true);
        this.f86913a.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.zd
    public void d() {
        e(new ud(this));
    }

    public final void e(di5.l lVar) {
        Iterator it = new LinkedList(this.f86913a).iterator();
        while (it.hasNext()) {
            lVar.invoke((zd) it.next());
        }
    }
}
