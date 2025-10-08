package com.tencent.mm.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class t6 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final Set f51188d = new HashSet();

    /* renamed from: e */
    public final /* synthetic */ ToolsProfile f51189e;

    public t6(ToolsProfile toolsProfile) {
        this.f51189e = toolsProfile;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f51189e.f50638b++;
        ((HashSet) this.f51188d).add(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        boolean z16;
        r0.f50638b--;
        if (this.f51189e.f50638b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessLocker", "clearLock, beforeReset %d", Integer.valueOf(u6.f51216a.getAndSet(0)));
            if (WebView.f204180p && gg5.o3.b(XWalkEnvironment.f321769c) > 0) {
                gg5.w3.f("WebView", "needRebootProcess, true because of has installed xweb core");
            } else if (!WebView.K0() || XWalkEnvironment.d() <= 0 || XWalkEnvironment.h() <= XWalkEnvironment.d()) {
                z16 = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProfile", "onActivityDestroyed, xwebCanReboot = %b", Boolean.valueOf(z16));
                if (z16 && !u6.b()) {
                    int iMyPid = Process.myPid();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(iMyPid));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/app/ToolsProfile$2", "onActivityDestroyed", "(Landroid/app/Activity;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/app/ToolsProfile$2", "onActivityDestroyed", "(Landroid/app/Activity;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                }
            } else {
                gg5.w3.f("WebView", "needRebootProcess, true because of has newer xweb version");
            }
            z16 = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProfile", "onActivityDestroyed, xwebCanReboot = %b", Boolean.valueOf(z16));
            if (z16) {
                int iMyPid2 = Process.myPid();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iMyPid2));
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/app/ToolsProfile$2", "onActivityDestroyed", "(Landroid/app/Activity;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(obj2, "com/tencent/mm/app/ToolsProfile$2", "onActivityDestroyed", "(Landroid/app/Activity;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            }
        }
        ((HashSet) this.f51188d).remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        ((HashSet) this.f51188d).remove(activity);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessLocker", "doLocalLock, counter %d", Integer.valueOf(u6.f51216a.incrementAndGet()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (((HashSet) this.f51188d).contains(activity)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessLocker", "doLocalUnlock, counter %d", Integer.valueOf(u6.f51216a.decrementAndGet()));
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
