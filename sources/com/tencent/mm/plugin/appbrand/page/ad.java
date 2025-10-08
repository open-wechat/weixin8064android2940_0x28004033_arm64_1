package com.tencent.mm.plugin.appbrand.page;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class ad implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f81365d;

    public ad(xc xcVar, LinkedList linkedList) {
        this.f81365d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f81365d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
