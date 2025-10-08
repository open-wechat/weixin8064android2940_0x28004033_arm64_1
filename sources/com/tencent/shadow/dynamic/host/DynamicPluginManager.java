package com.tencent.shadow.dynamic.host;

import android.content.Context;
import java.io.File;
import java.util.Map;

/* loaded from: classes14.dex */
public final class DynamicPluginManager implements PluginManager {
    private File mFile;
    private PluginManagerImpl mManagerImpl;

    public DynamicPluginManager(File file) {
        this.mFile = file;
    }

    public void exit() {
        PluginManagerImpl pluginManagerImpl = this.mManagerImpl;
        if (pluginManagerImpl != null) {
            pluginManagerImpl.onDestroy();
            this.mManagerImpl = null;
        }
    }

    public boolean isValid() {
        PluginManagerImpl pluginManagerImpl = this.mManagerImpl;
        if (pluginManagerImpl == null) {
            return false;
        }
        return pluginManagerImpl.isValid();
    }

    public void loadManagerIfNeeded(Context context) throws Exception {
        if (this.mManagerImpl != null) {
            return;
        }
        PluginManagerImpl pluginManagerImplLoad = new ManagerImplLoader(context, this.mFile).load();
        pluginManagerImplLoad.onCreate(null);
        this.mManagerImpl = pluginManagerImplLoad;
    }

    @Override // com.tencent.shadow.dynamic.host.PluginManager
    public void process(Context context, String str, Map<String, Object> map, EnterCallback enterCallback) {
        PluginManagerImpl pluginManagerImpl = this.mManagerImpl;
        if (pluginManagerImpl == null) {
            enterCallback.onComplete(new ErrorInfo(1008, null), null);
        } else {
            pluginManagerImpl.process(context, str, map, enterCallback);
        }
    }
}
