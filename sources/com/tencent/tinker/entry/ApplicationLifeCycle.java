package com.tencent.tinker.entry;

import android.content.Context;
import android.content.res.Configuration;

/* loaded from: classes11.dex */
public interface ApplicationLifeCycle {
    void onBaseContextAttached(Context context);

    void onConfigurationChanged(Configuration configuration);

    void onCreate();

    void onLowMemory();

    void onTerminate();

    void onTrimMemory(int i16);
}
