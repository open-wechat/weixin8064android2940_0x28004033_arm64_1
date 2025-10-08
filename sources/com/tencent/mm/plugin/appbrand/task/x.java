package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandPreloadProfiler f84001d;

    public x(AppBrandPreloadProfiler appBrandPreloadProfiler) {
        this.f84001d = appBrandPreloadProfiler;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, InstantiationException {
        AppBrandPreloadProfiler appBrandPreloadProfiler = this.f84001d;
        try {
            String str = appBrandPreloadProfiler.f83783f;
            if (str != null) {
                Class.forName(str).newInstance();
            }
            String str2 = appBrandPreloadProfiler.f83784g;
            if (str2 != null) {
                Class.forName(str2).newInstance();
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e16) {
            m2.s("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "run: ", e16);
        }
    }
}
