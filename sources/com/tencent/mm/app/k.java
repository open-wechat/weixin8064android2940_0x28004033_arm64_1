package com.tencent.mm.app;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f50893e;

    public k(x xVar, String str) {
        this.f50893e = xVar;
        this.f50892d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        synchronized (this.f50893e.f51244i) {
            linkedList = new LinkedList(this.f50893e.f51244i);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((l2) it.next()).onAppBackground(this.f50892d);
        }
        zq.g.b(r2.class, new j(this));
    }
}
