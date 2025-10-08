package com.tencent.mm.plugin.appbrand.jsruntime;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f79066d;

    public c(b bVar) {
        this.f79066d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        synchronized (this.f79066d.f79059o) {
            arrayList = new ArrayList(this.f79066d.f79060p);
            this.f79066d.f79060p.clear();
            this.f79066d.f79060p = null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d0) it.next()).a();
        }
    }
}
