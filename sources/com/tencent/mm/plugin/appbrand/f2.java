package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g2 f73617d;

    public f2(g2 g2Var) {
        this.f73617d = g2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f73617d.f73748d.S = true;
        this.f73617d.f73748d.N0();
        LinkedList linkedList = new LinkedList(this.f73617d.f73748d.F);
        this.f73617d.f73748d.F.clear();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((oc) it.next()).a();
        }
    }
}
