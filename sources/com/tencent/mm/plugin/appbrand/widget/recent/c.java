package com.tencent.mm.plugin.appbrand.widget.recent;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f86671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f86672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ht4.u0 f86673f;

    public c(d dVar, String str, ht4.u0 u0Var) {
        this.f86671d = dVar;
        this.f86672e = str;
        this.f86673f = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setKeySet = ((LinkedHashMap) this.f86671d.f86682e).keySet();
        d dVar = this.f86671d;
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            dVar.n((d2) it.next());
        }
        ((rd5.t0) rd5.t0.f344539d).B(new b(this.f86671d, this.f86672e, this.f86673f));
    }
}
