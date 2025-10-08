package com.tencent.shadow.dynamic.host;

import android.content.Context;
import com.tencent.shadow.core.common.InstalledApk;

/* loaded from: classes11.dex */
public interface LoaderFactory {
    PluginLoaderImpl buildLoader(InstalledApk installedApk, String str, Context context);
}
