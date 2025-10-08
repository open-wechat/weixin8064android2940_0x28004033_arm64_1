package com.tencent.mm.plugin.emoji.sync;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f92253d;

    public g(k kVar) {
        this.f92253d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f92253d;
        Set set = kVar.f92267i;
        if (set == null || ((HashSet) set).size() <= 0) {
            return;
        }
        Iterator it = ((HashSet) kVar.f92267i).iterator();
        while (it.hasNext()) {
            ((jq.a) it.next()).a();
        }
    }
}
