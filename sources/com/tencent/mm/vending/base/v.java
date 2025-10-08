package com.tencent.mm.vending.base;

import java.util.HashMap;

/* loaded from: classes15.dex */
public class v extends HashMap {

    /* renamed from: d, reason: collision with root package name */
    public n f199353d = null;

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        n nVar = this.f199353d;
        if (nVar != null) {
            g gVar = (g) nVar;
            gVar.getClass();
            d65.b.b("Vending", "SafeSparseArray fusing.", new Object[0]);
            gVar.f199335a.deadlock();
        }
    }
}
