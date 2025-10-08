package com.tencent.matrix.lifecycle.owners;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class v implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        String str = f0.f34132a;
        f0.f34152u = false;
        HashSet hashSet = f0.f34151t;
        synchronized (hashSet) {
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((lh.a) it.next()).a(false);
            }
        }
    }
}
