package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public class h0 implements d0, wg0.b {

    /* renamed from: d */
    public final AppBrandRuntime f81112d;

    /* renamed from: e */
    public final ConcurrentLinkedDeque f81113e;

    public h0(AppBrandRuntime rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f81112d = rt5;
        this.f81113e = new ConcurrentLinkedDeque();
    }

    public final void a() {
        t8 t8VarG0 = this.f81112d.g0();
        boolean z16 = false;
        if (t8VarG0 != null && t8VarG0.isRunning()) {
            z16 = true;
        }
        if (z16) {
            Iterator it = this.f81113e.iterator();
            while (it.hasNext()) {
                ((e0) it.next()).g();
            }
        }
    }

    public void b() {
        this.f81113e.clear();
    }

    public void f() {
        this.f81113e.add(new g0(this));
    }
}
