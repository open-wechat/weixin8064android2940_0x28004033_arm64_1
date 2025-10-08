package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class q6 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f82641b;

    public q6(k6 k6Var) {
        this.f82641b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "GameWaitForFirstViewLayout";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        k6 k6Var = this.f82641b;
        com.tencent.mm.plugin.appbrand.widget.q qVar = k6Var.f70478r;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(qVar) && g4.a1.c(k6Var.f70478r)) {
            d();
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        k6Var.c("%s start waiting", "GameWaitForFirstViewLayout");
        final ts4.a aVar = new ts4.a(1, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.q6$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f82642d.d();
            }
        });
        k6Var.f70478r.addOnLayoutChangeListener(new r6(this, aVar, jElapsedRealtime));
        k6Var.f70478r.post(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.q6$$b
            @Override // java.lang.Runnable
            public final void run() {
                q6 q6Var = this.f82643d;
                q6Var.getClass();
                if (aVar.b()) {
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    q6Var.f82641b.c("ContentView attached, %s complete cost %dms", "GameWaitForFirstViewLayout", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
            }
        });
    }
}
