package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class c implements k41.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f75547a;

    public c(e eVar) {
        this.f75547a = eVar;
    }

    @Override // k41.k
    public void a(String str, boolean z16) {
        Iterator it = ((CopyOnWriteArrayList) this.f75547a.f75556h).iterator();
        while (it.hasNext()) {
            ((k41.k) it.next()).a(str, z16);
        }
    }
}
