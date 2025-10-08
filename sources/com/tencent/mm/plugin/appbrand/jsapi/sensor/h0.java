package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f78106d;

    public h0(k0 k0Var) {
        this.f78106d = k0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zIsEmpty;
        synchronized (this.f78106d.f78119a) {
            if (this.f78106d.f78119a.isEmpty()) {
                return;
            }
            m5 m5Var = (m5) ((LinkedList) this.f78106d.f78119a).remove(0);
            ((LinkedList) this.f78106d.f78119a).size();
            m5Var.m();
            m5Var.k();
            synchronized (this.f78106d.f78119a) {
                zIsEmpty = this.f78106d.f78119a.isEmpty();
            }
            if (zIsEmpty) {
                return;
            }
            zc1.k0.a().b(this, k0.f78118d);
        }
    }
}
