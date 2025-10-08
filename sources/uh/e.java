package uh;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.LinkedList;
import java.util.List;
import vi.j;

/* loaded from: classes11.dex */
public abstract class e implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final List f372947d = new LinkedList();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        d dVar = new d(this, activity.hashCode(), new c());
        dVar.b();
        j.c("matrix.LeakMonitorDefault", "onActivityCreated " + dVar, new Object[0]);
        synchronized (this.f372947d) {
            ((LinkedList) this.f372947d).add(dVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        r1.remove();
        r6 = r2.a().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (r6.hasNext() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        r1 = (vh.e) r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r1 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r3 = r1.f381632k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r3 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r3.f391942a != r2.f372945a) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        r3 = (uh.i) r5;
        r4 = r3.f372953i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        ((java.util.LinkedList) r3.f372953i).add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        monitor-exit(r4);
     */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityDestroyed(android.app.Activity r6) {
        /*
            r5 = this;
            int r6 = r6.hashCode()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r0 = "matrix.LeakMonitorDefault"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onActivityDestroyed "
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            vi.j.c(r0, r1, r2)
            java.util.List r0 = r5.f372947d
            monitor-enter(r0)
            java.util.List r1 = r5.f372947d     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L75
        L27:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r2 == 0) goto L73
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L75
            uh.d r2 = (uh.d) r2     // Catch: java.lang.Throwable -> L75
            if (r2 != 0) goto L36
            goto L27
        L36:
            int r3 = r2.f372945a     // Catch: java.lang.Throwable -> L75
            int r4 = r6.intValue()     // Catch: java.lang.Throwable -> L75
            if (r3 != r4) goto L27
            r1.remove()     // Catch: java.lang.Throwable -> L75
            java.util.List r6 = r2.a()     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L75
        L49:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L73
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Throwable -> L75
            vh.e r1 = (vh.e) r1     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L49
            wh.a r3 = r1.f381632k     // Catch: java.lang.Throwable -> L75
            if (r3 == 0) goto L49
            int r3 = r3.f391942a     // Catch: java.lang.Throwable -> L75
            int r4 = r2.f372945a     // Catch: java.lang.Throwable -> L75
            if (r3 != r4) goto L49
            r3 = r5
            uh.i r3 = (uh.i) r3     // Catch: java.lang.Throwable -> L75
            java.util.List r4 = r3.f372953i     // Catch: java.lang.Throwable -> L75
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L75
            java.util.List r3 = r3.f372953i     // Catch: java.lang.Throwable -> L70
            java.util.LinkedList r3 = (java.util.LinkedList) r3     // Catch: java.lang.Throwable -> L70
            r3.add(r1)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L70
            goto L49
        L70:
            r6 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L70
            throw r6     // Catch: java.lang.Throwable -> L75
        L73:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L75
            return
        L75:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L75
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: uh.e.onActivityDestroyed(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        j.c("matrix.LeakMonitorDefault", "onActivityPaused " + activity.hashCode(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        j.c("matrix.LeakMonitorDefault", "onActivityResumed " + activity.hashCode(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        j.c("matrix.LeakMonitorDefault", "onActivityStarted " + activity.hashCode(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        j.c("matrix.LeakMonitorDefault", "onActivityStopped " + activity.hashCode(), new Object[0]);
    }
}
