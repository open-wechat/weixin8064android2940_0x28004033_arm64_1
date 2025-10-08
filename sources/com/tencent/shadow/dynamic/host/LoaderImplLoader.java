package com.tencent.shadow.dynamic.host;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import bd5.b;
import bd5.e;
import com.tencent.shadow.core.common.InstalledApk;

/* loaded from: classes11.dex */
final class LoaderImplLoader extends e {
    private static final String[] sInterfaces = {"com.tencent.shadow.core.runtime.container", "com.tencent.shadow.dynamic.host", "com.tencent.shadow.core.common"};
    private static final String sLoaderFactoryImplClassName = "com.tencent.shadow.dynamic.loader.impl.LoaderFactoryImpl";

    @Override // bd5.e
    public String[] getCustomWhiteList() {
        return sInterfaces;
    }

    public PluginLoaderImpl load(InstalledApk installedApk, String str, Context context, ParcelFileDescriptor parcelFileDescriptor) {
        try {
            return ((LoaderFactory) LoaderFactory.class.cast(b.a(installedApk, loadWhiteList(installedApk), parcelFileDescriptor).loadClass(sLoaderFactoryImplClassName).newInstance())).buildLoader(installedApk, str, context);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException e16) {
            throw new Exception(e16);
        }
    }
}
