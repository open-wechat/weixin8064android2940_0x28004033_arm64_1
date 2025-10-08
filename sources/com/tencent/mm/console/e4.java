package com.tencent.mm.console;

import android.app.ActivityManager;
import android.content.Intent;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class e4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        Iterator<ActivityManager.AppTask> it = ((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getAppTasks().iterator();
        while (it.hasNext()) {
            it.next().finishAndRemoveTask();
        }
    }
}
