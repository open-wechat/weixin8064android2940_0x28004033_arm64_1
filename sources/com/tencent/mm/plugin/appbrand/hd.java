package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes6.dex */
public class hd implements ic {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentSkipListSet f73846a = new ConcurrentSkipListSet(new gd(this));

    @Override // com.tencent.mm.plugin.appbrand.ic
    public void a() {
        Iterator it = new LinkedList(this.f73846a).iterator();
        while (it.hasNext()) {
            ((ic) it.next()).a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ic
    public void b(xb xbVar) {
        Iterator it = new LinkedList(this.f73846a).iterator();
        while (it.hasNext()) {
            ((ic) it.next()).b(xbVar);
        }
    }
}
