package com.tencent.shadow.dynamic.host;

import android.content.Context;
import com.tencent.shadow.core.common.InstalledApk;

/* loaded from: classes11.dex */
public interface ManagerFactory {
    PluginManagerImpl buildManager(Context context, InstalledApk installedApk);
}
