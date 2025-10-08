package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.content.res.Configuration;

/* loaded from: classes8.dex */
public interface j extends nb1.n {
    void onConfigurationChanged(Configuration configuration);

    void onPause();

    void onResume();

    void release();
}
