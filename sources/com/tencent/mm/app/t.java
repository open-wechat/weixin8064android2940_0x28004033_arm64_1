package com.tencent.mm.app;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class t extends BroadcastReceiver implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: d */
    public final HashSet f51173d = new HashSet();

    /* renamed from: e */
    public final /* synthetic */ u f51174e;

    public t(u uVar, g gVar) {
        this.f51174e = uVar;
    }

    public final void a(String str, String str2, l lVar) {
        x xVar;
        Runnable runnable;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppForegroundDelegate", "[checkAlive] activityName:%s process:%s action:%s", str, str2, lVar.name());
        x xVar2 = this.f51174e.f51192c;
        x xVar3 = x.INSTANCE;
        xVar2.getClass();
        l lVar2 = l.RESUMED;
        ConcurrentHashMap concurrentHashMap = x.f51237y;
        l lVar3 = l.PAUSED;
        if (lVar == lVar2) {
            v vVar = (v) concurrentHashMap.get(str2);
            if (vVar == null) {
                concurrentHashMap.put(str2, new v(str, lVar));
            } else if (!vVar.a(str, lVar)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppForegroundDelegate", "[countState] activityName=%s duplicate resume", str);
            }
        } else if (lVar == lVar3) {
            v vVar2 = (v) concurrentHashMap.get(str2);
            if (vVar2 == null) {
                concurrentHashMap.put(str2, new v(str, lVar));
            } else if (!vVar2.a(str, lVar)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppForegroundDelegate", "[countState] activityName=%s duplicate pause", str);
            }
        }
        l lVar4 = l.STARTED;
        if (lVar == lVar4) {
            if (!this.f51174e.f51192c.f51246n) {
                this.f51174e.f51191b.a(true, str);
            }
            this.f51173d.remove(str);
        }
        if ((lVar == l.CREATED || lVar == lVar4 || lVar == lVar2 || lVar == lVar3) && (runnable = (xVar = this.f51174e.f51192c).f51241f) != null) {
            xVar.f51239d.removeCallbacks(runnable);
            this.f51174e.f51192c.f51241f = null;
        }
        if (lVar == lVar2) {
            x xVar4 = this.f51174e.f51192c;
            Handler handler = xVar4.f51239d;
            q qVar = new q(this, str);
            xVar4.f51241f = qVar;
            handler.postDelayed(qVar, 600L);
            return;
        }
        if (lVar == lVar3) {
            x xVar5 = this.f51174e.f51192c;
            Handler handler2 = xVar5.f51239d;
            r rVar = new r(this, str);
            xVar5.f51241f = rVar;
            handler2.postDelayed(rVar, 600L);
            return;
        }
        l lVar5 = l.STOPPED;
        if (lVar == lVar5 || lVar == l.DESTROY) {
            if (lVar == lVar5) {
                this.f51173d.add(str);
            }
            x xVar6 = this.f51174e.f51192c;
            if (xVar6.f51241f == null) {
                Handler handler3 = xVar6.f51239d;
                s sVar = new s(this, str);
                xVar6.f51241f = sVar;
                handler3.postDelayed(sVar, 600L);
            }
        }
    }

    public final String b() {
        return z.f51272c + "@" + Process.myPid();
    }

    public final void c(l lVar, String str) {
        Intent intent = new Intent();
        intent.setAction(lVar.f50907d);
        intent.putExtra("_application_context_process_", b());
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_NAME", str);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent, x.f51231s);
    }

    public final void d(m mVar, Activity activity) {
        Intent intent = new Intent();
        intent.setAction(mVar.f50923d);
        intent.putExtra("_application_context_process_", b());
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_CLASS_NAME", activity.getClass().getName());
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_REF", activity.hashCode() + "");
    }

    public final void e(String str, int i16) {
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.Intent.ACTION_NET_STATS");
        intent.putExtra("ui", str);
        intent.putExtra("opCode", i16);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        ((rd5.t0) rd5.t0.f344539d).h(new p(this, intent), "TrafficMonitorBroadcast");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String str = activity.getClass().getName() + "@" + activity.hashCode();
        x.f51232t = str;
        this.f51174e.f51192c.f51242g = new WeakReference(activity);
        x.f51234v.add(activity.getClass().getName());
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        l lVar = l.CREATED;
        if (zQ) {
            a(str, b(), lVar);
        } else {
            c(lVar, str);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        String str = activity.getClass().getName() + "@" + activity.hashCode();
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        l lVar = l.DESTROY;
        if (zQ) {
            a(str, b(), lVar);
        } else {
            c(lVar, str);
        }
        d(m.EXIT, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        x.f51235w = false;
        String str = activity.getClass().getName() + "@" + activity.hashCode();
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        l lVar = l.PAUSED;
        if (zQ) {
            a(str, b(), lVar);
        } else {
            c(lVar, str);
        }
        e(activity.getClass().getSimpleName(), 4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        d(m.ENTER, activity);
        this.f51174e.f51192c.f51243h = new WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        x.f51235w = true;
        String str = activity.getClass().getName() + "@" + activity.hashCode();
        this.f51174e.f51192c.f51243h = new WeakReference(activity);
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        l lVar = l.RESUMED;
        if (zQ) {
            a(str, b(), lVar);
        } else {
            c(lVar, str);
        }
        e(activity.getClass().getSimpleName(), 3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        String str = activity.getClass().getName() + "@" + activity.hashCode();
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        l lVar = l.STARTED;
        if (zQ) {
            a(str, b(), lVar);
        } else {
            c(lVar, str);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        String str = activity.getClass().getName() + "@" + activity.hashCode();
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        l lVar = l.STOPPED;
        if (zQ) {
            a(str, b(), lVar);
        } else {
            c(lVar, str);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (!"android.intent.action.SCREEN_OFF".equals(action) && !"android.intent.action.SCREEN_ON".equals(action)) {
            boolean zEquals = action.equals("com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVITY_STARTED");
            l lVar = l.RESUMED;
            l lVar2 = l.STARTED;
            l lVar3 = zEquals ? lVar2 : action.equals("com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVITY_RESUMED") ? lVar : action.equals("com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVITY_PAUSED") ? l.PAUSED : action.equals("com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVITY_STOPPED") ? l.STOPPED : null;
            if (lVar3 == lVar2 || lVar3 == lVar) {
                n nVar = x.f51236x;
                nVar.f50956g = false;
                this.f51174e.f51192c.f51239d.removeCallbacks(nVar);
            }
            if (lVar3 != null) {
                a(intent.getStringExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_NAME"), intent.getStringExtra("_application_context_process_"), lVar3);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppForegroundDelegate", "ACTION_SCREEN:%s isAppForeground:%s", action, Boolean.valueOf(this.f51174e.f51192c.f51246n));
        if ("android.intent.action.SCREEN_OFF".equals(action)) {
            u uVar = this.f51174e;
            x xVar = uVar.f51192c;
            xVar.f51249q = true;
            n nVar2 = x.f51236x;
            w wVar = uVar.f51191b;
            Handler handler = xVar.f51239d;
            nVar2.f50953d = wVar;
            nVar2.f50955f = handler;
            nVar2.f50954e = 0;
            nVar2.f50956g = true;
            handler.postDelayed(nVar2, 5000L);
        } else {
            this.f51174e.f51192c.f51239d.removeCallbacks(x.f51236x);
            this.f51174e.f51192c.f51249q = false;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new o(this), "MicroMsg.AppForegroundDelegate");
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
    }
}
