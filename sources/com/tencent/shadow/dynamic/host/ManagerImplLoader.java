package com.tencent.shadow.dynamic.host;

import android.content.Context;
import bd5.b;
import bd5.c;
import bd5.e;
import com.tencent.shadow.core.common.InstalledApk;
import java.io.File;

/* loaded from: classes11.dex */
final class ManagerImplLoader extends e {
    private static final String MANAGER_FACTORY_CLASS_NAME = "com.tencent.shadow.dynamic.impl.ManagerFactoryImpl";
    private static final String[] REMOTE_PLUGIN_MANAGER_INTERFACES = {"com.tencent.shadow.core.common", "com.tencent.shadow.dynamic.host"};
    private final Context applicationContext;
    private final InstalledApk installedApk;

    public ManagerImplLoader(Context context, File file) {
        String absolutePath = file.getAbsolutePath();
        this.applicationContext = context.getApplicationContext();
        this.installedApk = new InstalledApk(absolutePath, (String) null, absolutePath + "!/lib/arm64-v8a");
    }

    @Override // bd5.e
    public String[] getCustomWhiteList() {
        return REMOTE_PLUGIN_MANAGER_INTERFACES;
    }

    public PluginManagerImpl load() throws Exception {
        try {
            InstalledApk installedApk = this.installedApk;
            b bVarA = b.a(installedApk, loadWhiteList(installedApk), null);
            try {
                return ((ManagerFactory) ManagerFactory.class.cast(bVarA.loadClass(MANAGER_FACTORY_CLASS_NAME).newInstance())).buildManager(new c(this.applicationContext, this.installedApk.apkFilePath, bVarA), this.installedApk);
            } catch (ClassCastException e16) {
                e = e16;
                throw new Exception(e);
            } catch (ClassNotFoundException e17) {
                e = e17;
                throw new Exception(e);
            } catch (IllegalAccessException e18) {
                e = e18;
                throw new Exception(e);
            } catch (InstantiationException e19) {
                e = e19;
                throw new Exception(e);
            }
        } catch (Exception e26) {
            throw new RuntimeException(e26);
        }
    }
}
