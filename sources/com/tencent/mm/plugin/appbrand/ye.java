package com.tencent.mm.plugin.appbrand;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public class ye implements com.tencent.mm.plugin.appbrand.utils.n2 {

    /* renamed from: d, reason: collision with root package name */
    public final Set f86915d = new CopyOnWriteArraySet();

    @Override // com.tencent.mm.plugin.appbrand.utils.n2
    public void Z3(c65.a aVar) {
        if (aVar != null) {
            ((CopyOnWriteArraySet) this.f86915d).remove(aVar);
        }
    }

    @Override // c65.b
    public final void keep(c65.a aVar) {
        if (aVar != null) {
            ((CopyOnWriteArraySet) this.f86915d).add(aVar);
        }
    }
}
