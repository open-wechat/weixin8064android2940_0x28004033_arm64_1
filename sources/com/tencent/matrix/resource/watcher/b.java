package com.tencent.matrix.resource.watcher;

/* loaded from: classes11.dex */
public class b extends com.tencent.matrix.lifecycle.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f34387d;

    public b(f fVar) {
        this.f34387d = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // com.tencent.matrix.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityDestroyed(android.app.Activity r5) {
        /*
            r4 = this;
            com.tencent.matrix.resource.watcher.f r0 = r4.f34387d
            r0.getClass()
            java.lang.Class r1 = r5.getClass()
            java.lang.String r1 = r1.getName()
            di.b r2 = r0.f34401m
            di.b r3 = di.b.NO_DUMP
            if (r2 == r3) goto L17
            di.b r3 = di.b.AUTO_DUMP
            if (r2 != r3) goto L30
        L17:
            com.tencent.matrix.resource.x r2 = r0.f34393e
            di.c r2 = r2.f34413h
            r2.getClass()
            boolean r2 = r0.a(r1)
            if (r2 == 0) goto L30
            java.lang.String r5 = "Matrix.ActivityRefWatcher"
            java.lang.String r0 = "activity leak with name %s had published, just ignore"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            vi.j.c(r5, r0, r1)
            goto L4d
        L30:
            com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo r5 = com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo.newInstance(r1, r5)
            java.util.concurrent.ConcurrentLinkedQueue r2 = r0.f34399k
            r2.add(r5)
            java.util.concurrent.ConcurrentLinkedQueue r5 = r0.f34399k
            monitor-enter(r5)
            java.util.concurrent.ConcurrentLinkedQueue r0 = r0.f34399k     // Catch: java.lang.Throwable -> L5c
            r0.notifyAll()     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = "Matrix.ActivityRefWatcher"
            java.lang.String r0 = "mDestroyedActivityInfos add %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            vi.j.a(r5, r0, r1)
        L4d:
            com.tencent.matrix.resource.watcher.f r5 = r4.f34387d
            android.os.Handler r5 = r5.f34398j
            com.tencent.matrix.resource.watcher.a r0 = new com.tencent.matrix.resource.watcher.a
            r0.<init>(r4)
            r1 = 2000(0x7d0, double:9.88E-321)
            r5.postDelayed(r0, r1)
            return
        L5c:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.resource.watcher.b.onActivityDestroyed(android.app.Activity):void");
    }
}
