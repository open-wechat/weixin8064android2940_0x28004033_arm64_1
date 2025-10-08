package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f86666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f86667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ht4.u0 f86668f;

    public b(d dVar, String str, ht4.u0 u0Var) {
        this.f86666d = dVar;
        this.f86667e = str;
        this.f86668f = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AbsAppBrandStorageWithCache", "notify cache update", null);
        Set set = this.f86666d.f86683f;
        String str = this.f86667e;
        ht4.u0 u0Var = this.f86668f;
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ht4.o0) it.next()).onNotifyChange(str, u0Var);
            }
        }
        this.f86666d.l(this.f86667e, this.f86668f);
    }
}
