package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f71635d = new x2();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IHugeAppBrandDataCleanupLogic.TestLogic", "run test clean logic", null);
        i3.f71199a.run();
        AppBrandGlobalSystemConfig.b().f72790p = y2.f71669c;
        AppBrandGlobalSystemConfig.b().f72789o = y2.f71667a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IHugeAppBrandDataCleanupLogic.TestLogic", "test clean logic finished", null);
    }
}
