package com.tencent.mm.ui.conversation.banner;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NetWarnBanner$1 f194602d;

    public e0(NetWarnBanner$1 netWarnBanner$1) {
        this.f194602d = netWarnBanner$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        NetWarnBanner$1 netWarnBanner$1 = this.f194602d;
        k0 k0Var = netWarnBanner$1.f194589d;
        String str = k0.G;
        Context context = (Context) k0Var.f438412g.get();
        String className = "";
        if (s1.a(context)) {
            try {
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getAppTasks();
                if (appTasks != null && appTasks.size() > 0) {
                    Iterator<ActivityManager.AppTask> it = appTasks.iterator();
                    if (it.hasNext()) {
                        ComponentName componentName = it.next().getTaskInfo().topActivity;
                        className = componentName == null ? null : componentName.getClassName();
                    }
                }
            } catch (Exception e16) {
                String message = e16.getMessage();
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.GreenManUtil", "getTopActivityName Exception:%s stack:%s", message, c4.c(e16));
            }
        }
        m2.j("MicroMsg.NetWarnView", "curr top activity is: %s", className);
        if (className.endsWith("NetworkDiagnoseAllInOneUI")) {
            return;
        }
        k0 k0Var2 = netWarnBanner$1.f194589d;
        k0.m(k0Var2, k0Var2.f194639z ? 2 : k0Var2.A ? 4 : k0Var2.B ? 5 : 3);
    }
}
