package com.tencent.mm.plugin.finder.viewmodel.component;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class w80 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f128170d;

    public w80(FinderVideoRecycler finderVideoRecycler) {
        this.f128170d = finderVideoRecycler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onFinish createdVideoViews ");
        FinderVideoRecycler finderVideoRecycler = this.f128170d;
        ConcurrentLinkedQueue concurrentLinkedQueue = finderVideoRecycler.f125668m;
        ArrayList arrayList = new ArrayList(ph5.d0.q(concurrentLinkedQueue, 10));
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((WeakReference) it.next()).hashCode()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", sb6.toString(), null);
        finderVideoRecycler.f125668m.size();
        finderVideoRecycler.getClass();
        List listQ0 = ph5.n0.Q0(finderVideoRecycler.f125668m);
        finderVideoRecycler.f125668m.clear();
        Iterator it5 = listQ0.iterator();
        while (it5.hasNext()) {
            xm2.o9 o9Var = (xm2.o9) ((WeakReference) it5.next()).get();
            if (o9Var != null) {
                o9Var.c();
                o9Var.b();
            }
        }
        finderVideoRecycler.f125667i.clear();
    }
}
