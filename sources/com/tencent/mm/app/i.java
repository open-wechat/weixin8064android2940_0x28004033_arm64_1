package com.tencent.mm.app;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f50859e;

    public i(x xVar, String str) {
        this.f50859e = xVar;
        this.f50858d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        synchronized (this.f50859e.f51244i) {
            linkedList = new LinkedList(this.f50859e.f51244i);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((l2) it.next()).onAppForeground(this.f50858d);
        }
        zq.g.b(r2.class, new h(this));
    }
}
