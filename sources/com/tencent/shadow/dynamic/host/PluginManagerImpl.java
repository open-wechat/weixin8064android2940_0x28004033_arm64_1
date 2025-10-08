package com.tencent.shadow.dynamic.host;

import android.os.Bundle;

/* loaded from: classes14.dex */
public interface PluginManagerImpl extends PluginManager {
    boolean isValid();

    void onCreate(Bundle bundle);

    void onDestroy();

    void onSaveInstanceState(Bundle bundle);
}
