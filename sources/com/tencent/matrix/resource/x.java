package com.tencent.matrix.resource;

import android.app.Application;

/* loaded from: classes11.dex */
public class x extends xh.b {

    /* renamed from: h */
    public final di.c f34413h;

    /* renamed from: i */
    public com.tencent.matrix.resource.watcher.f f34414i = null;

    public x(di.c cVar) {
        this.f34413h = cVar;
    }

    @Override // xh.b, lh.a
    public void a(boolean z16) {
        com.tencent.matrix.resource.watcher.f fVar;
        vi.j.a("Matrix.ResourcePlugin", "onForeground: %s", Boolean.valueOf(z16));
        if (!(this.f423598g == 2) || (fVar = this.f34414i) == null) {
            return;
        }
        com.tencent.matrix.resource.watcher.j jVar = fVar.f34394f;
        if (!z16) {
            long j16 = fVar.f34396h;
            vi.j.c("Matrix.ActivityRefWatcher", "we are in background, modify scan time[%sms].", Long.valueOf(j16));
            jVar.f34412c = j16;
        } else {
            long j17 = fVar.f34397i;
            vi.j.c("Matrix.ActivityRefWatcher", "we are in foreground, modify scan time[%sms].", Long.valueOf(j17));
            jVar.f34410a.removeCallbacksAndMessages(null);
            jVar.f34411b.removeCallbacksAndMessages(null);
            jVar.f34412c = j17;
            jVar.a(fVar.f34403o, 0);
        }
    }

    @Override // xh.b
    public String b() {
        return "memory";
    }

    @Override // xh.b
    public void c(Application application, xh.c cVar) {
        super.c(application, cVar);
        this.f34414i = new com.tencent.matrix.resource.watcher.f(application, this);
    }

    @Override // xh.b
    public void e() {
        super.e();
        if (!this.f423597f) {
            vi.j.b("Matrix.ResourcePlugin", "ResourcePlugin start, ResourcePlugin is not supported, just return", new Object[0]);
            return;
        }
        com.tencent.matrix.resource.watcher.f fVar = this.f34414i;
        x xVar = fVar.f34393e;
        Application application = xVar.f423596e;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = fVar.f34402n;
        com.tencent.matrix.resource.watcher.j jVar = fVar.f34394f;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            jVar.f34410a.removeCallbacksAndMessages(null);
            jVar.f34411b.removeCallbacksAndMessages(null);
            fVar.f34399k.clear();
        }
        Application application2 = xVar.f423596e;
        if (application2 != null) {
            application2.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            jVar.a(fVar.f34403o, 0);
            vi.j.c("Matrix.ActivityRefWatcher", "watcher is started.", new Object[0]);
        }
        vi.g.a().post(new w(this));
    }
}
