package com.tencent.mm.plugin.walletlock.model;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes10.dex */
public class i implements tg4.f {

    /* renamed from: a, reason: collision with root package name */
    public static i f171332a;

    public boolean a(Activity activity) {
        ComponentName componentName = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1).get(0).topActivity;
        String className = componentName != null ? componentName.getClassName() : "";
        return className == null || className.equals(activity.getClass().getName()) || !className.contains("com.tencent.mm") || !(className.contains("plugin.mall") || className.contains("plugin.card") || className.contains("plugin.wallet") || className.contains("plugin.wallet_index") || className.contains("plugin.webview") || className.contains("plugin.offline") || className.contains("plugin.recharge"));
    }
}
