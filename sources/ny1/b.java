package ny1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.events.StartMonitorKVEvent;
import com.tencent.mm.plugin.expt.ui.KvInfoUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class b extends w implements a0, Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public String f315310d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f315311e = false;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f315312f = new HashMap();

    public static b aa() {
        return (b) n0.c(b.class);
    }

    public void da(int i16, int i17, String str) {
        if (a3.q() && (!x8.K0(this.f315310d))) {
            i iVar = new i();
            iVar.f315327h = str;
            iVar.f315324e = 10006;
            iVar.f315326g = i17;
            iVar.f315325f = i16;
            j1.d().g(iVar);
            m2.j("MicroMsg.ExptReportService", "[sendDebugInfo] key : %d, content : %s", Integer.valueOf(i17), str);
        }
    }

    public void fa(Context context, Intent intent) {
        intent.setClass(context, KvInfoUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/expt/kvdebug/ExptReportService", "showKvDebugUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/expt/kvdebug/ExptReportService", "showKvDebugUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void ga() {
        m2.j("MicroMsg.ExptReportService", "%d sendStopMonitor [%s]", Integer.valueOf(hashCode()), this.f315310d);
        if (a3.q() && !x8.K0(this.f315310d)) {
            i iVar = new i();
            iVar.f315327h = this.f315310d;
            iVar.f315324e = 10000;
            iVar.f315326g = 2;
            j1.d().g(iVar);
        }
        this.f315310d = null;
        StartMonitorKVEvent startMonitorKVEvent = new StartMonitorKVEvent();
        startMonitorKVEvent.f52198g.f213619a = "";
        startMonitorKVEvent.e();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        ga();
        HashMap map = this.f315312f;
        if (map != null) {
            map.clear();
        }
        this.f315311e = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        String className = activity.getComponentName().getClassName();
        if (a3.q() && (!x8.K0(this.f315310d))) {
            i iVar = new i();
            iVar.f315327h = className;
            iVar.f315324e = 10002;
            iVar.f315326g = 2;
            j1.d().g(iVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        String className = activity.getComponentName().getClassName();
        if (a3.q() && (!x8.K0(this.f315310d))) {
            i iVar = new i();
            iVar.f315327h = className;
            iVar.f315324e = 10002;
            iVar.f315326g = 1;
            j1.d().g(iVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
