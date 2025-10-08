package com.tencent.mm.plugin.appbrand.appcache;

import android.util.Log;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public abstract class e7 {

    /* renamed from: a */
    public static ICommLibReader f71131a;

    public static ICommLibReader a() {
        ICommLibReader iCommLibReader;
        synchronized (e7.class) {
            iCommLibReader = f71131a;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadSessionInMM", "getCurrentAcceptedCommLibReader [%s], stacktrace=%s", iCommLibReader, Log.getStackTraceString(new Throwable()));
        return iCommLibReader;
    }

    public static void b(ICommLibReader iCommLibReader) {
        synchronized (e7.class) {
            try {
                ICommLibReader iCommLibReader2 = f71131a;
                if (iCommLibReader2 != null) {
                    try {
                        iCommLibReader2.close();
                    } catch (Throwable th6) {
                        if (iCommLibReader2 != null) {
                            try {
                                iCommLibReader2.close();
                            } catch (Throwable th7) {
                                th6.addSuppressed(th7);
                            }
                        }
                        throw th6;
                    }
                }
                if (iCommLibReader2 != null) {
                    iCommLibReader2.close();
                }
            } catch (Exception unused) {
            }
            f71131a = iCommLibReader;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadSessionInMM", "setCurrentUsingVersion wx.version:%s(%d)", iCommLibReader.Z0(), Integer.valueOf(iCommLibReader.i()));
        for (zq.q qVar : ((zq.c) zq.g.f(d7.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((d7) ((zq.n) qVar.get())).z1(iCommLibReader);
            }
        }
    }
}
