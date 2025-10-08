package com.tencent.mm.app;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f50973d;

    public o(t tVar) {
        this.f50973d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        synchronized (this.f50973d.f51174e.f51192c.f51245m) {
            linkedList = new LinkedList(this.f50973d.f51174e.f51192c.f51245m);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((p2) it.next()).b(this.f50973d.f51174e.f51192c.f51249q);
        }
    }
}
