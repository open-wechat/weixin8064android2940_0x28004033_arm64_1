package com.tencent.luggage.sdk.jsapi.component.service;

import java.util.LinkedList;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class k1 {

    /* renamed from: a */
    public final n f28971a;

    /* renamed from: b */
    public volatile boolean f28972b = false;

    /* renamed from: c */
    public final ts4.a f28973c = new ts4.a(1, new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.service.k1$$a
        @Override // java.lang.Runnable
        public final void run() {
            LinkedList linkedList;
            k1 k1Var = this.f28976d;
            synchronized (k1Var.f28974d) {
                linkedList = new LinkedList(k1Var.f28974d);
                k1Var.f28974d.clear();
                k1Var.f28975e = true;
            }
            while (!linkedList.isEmpty()) {
                Runnable runnable = (Runnable) linkedList.pollFirst();
                Objects.requireNonNull(runnable);
                runnable.run();
            }
        }
    });

    /* renamed from: d */
    public final LinkedList f28974d = new LinkedList();

    /* renamed from: e */
    public volatile boolean f28975e = false;

    public k1(n nVar) {
        this.f28971a = nVar;
    }

    public void a() {
        this.f28971a.getClass();
        if (this.f28972b) {
            if (this.f28971a.I0()) {
                this.f28971a.A0().evaluateJavascript("(function() {\n    if (typeof __wxConfig !== 'undefined') {\n        __wxConfig.exportBaseMethods = true;\n    }\n})();", new k1$$b());
            }
            this.f28973c.b();
        }
    }
}
