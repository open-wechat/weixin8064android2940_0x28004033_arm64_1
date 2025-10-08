package ir4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.widget.AbsListView;
import bv4.n0;
import bv4.w;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import iw1.c0;
import iw1.e0;
import iw1.k0;
import iw1.l0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import mr4.q;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public final class g extends w implements jr4.g, k0, Application.ActivityLifecycleCallbacks {
    public AbsListView.OnScrollListener aa() {
        if (!e.f272221a.n()) {
            return null;
        }
        n nVar = n.f272236a;
        jr4.e[] eVarArr = jr4.e.f283253d;
        Object obj = q.f306458a.c().get(2);
        mr4.h hVar = obj instanceof mr4.h ? (mr4.h) obj : null;
        if (hVar != null) {
            return hVar;
        }
        return null;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        o.g(context, "context");
        m2.j("MicroMsg.RedDotReportService", "onAccountInitialized cur process " + z.f51272c, null);
        if (e.f272221a.n()) {
            m2.j("MicroMsg.RedDotReportService", "start monitor", null);
            if (a3.q() && j1.h()) {
                m2.j("MicroMsg.RedDotReportService", "MMKernel is accHasReady", null);
                if (e.f272228h == null) {
                    e.f272228h = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_red_dot_use_hell_app_monitor_config, false));
                    m2.j("MicroMsg.RedDotReportUtils", "cur isUseHellAppMonitor = " + e.f272228h, null);
                }
                Boolean bool = e.f272228h;
                if (bool != null ? bool.booleanValue() : false) {
                    ((ex1.f) ((l0) j1.s(l0.class))).getClass();
                    ((CopyOnWriteArrayList) xx1.b.d().f428206d).add(this);
                } else {
                    ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new f());
                }
            }
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
            n.f272236a.C();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        if (e.f272221a.n()) {
            m2.j("MicroMsg.RedDotReportService", "stop monitor", null);
            if (a3.q() && j1.h()) {
                ((ex1.f) ((l0) j1.s(l0.class))).getClass();
                ((CopyOnWriteArrayList) xx1.b.d().f428206d).remove(this);
            }
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
            n.f272236a.D();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        n nVar = n.f272236a;
        if (e.f272221a.m(activity.getClass().getSimpleName())) {
            nVar.C();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        n nVar = n.f272236a;
        q3 q3VarV = nVar.v();
        Message messageObtainMessage = nVar.v().obtainMessage();
        messageObtainMessage.what = 1002;
        messageObtainMessage.obj = h65.j.c(Long.valueOf(System.currentTimeMillis()), activity);
        q3VarV.sendMessage(messageObtainMessage);
        if (e.f272221a.m(activity.getClass().getSimpleName())) {
            nVar.D();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
        n.f272236a.z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
        n.f272236a.A(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // iw1.k0
    public void r(String str, int i16, long j16) {
        n.f272236a.y(str, i16, j16);
    }

    @Override // iw1.k0
    public void w(String str, int i16, long j16) {
        n.f272236a.x(str, i16, j16);
    }
}
