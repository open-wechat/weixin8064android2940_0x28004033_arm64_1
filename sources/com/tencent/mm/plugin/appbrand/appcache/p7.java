package com.tencent.mm.plugin.appbrand.appcache;

import android.util.Log;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.NoSuchElementException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class p7 {

    /* renamed from: a */
    public static volatile ICommLibReader f71324a;

    /* renamed from: b */
    public static Future f71325b;

    /* renamed from: c */
    public static final Object f71326c;

    static {
        wd.a.f390555a = new i7();
        f71326c = new Object();
    }

    public static ICommLibReader a() {
        nh5.a.g(null, com.tencent.mm.sdk.platformtools.a3.q());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "ensureLibReaderInMainProcess()", null);
        Object objInvoke = new n7().invoke(IPCVoid.f64407d);
        return objInvoke instanceof ICommLibReader ? (ICommLibReader) objInvoke : f71324a;
    }

    public static synchronized ICommLibReader b() {
        if (f71324a == null) {
            e();
        }
        return f71324a;
    }

    public static synchronized void c(boolean z16) {
        if (f71324a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "load(), sReader %s loaded", f71324a);
            return;
        }
        if (f8.f71147c == null) {
            f8.f71147c = Boolean.FALSE;
        }
        if (f8.f71147c.booleanValue()) {
            f71324a = AssetReader.f71010m;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "load(), forceLocal, use AssetReader", null);
            return;
        }
        if (h7.f71175c) {
            WxaPkgWrappingInfo wxaPkgWrappingInfoD = n7.d(false);
            if (wxaPkgWrappingInfoD == null) {
                wxaPkgWrappingInfoD = n7.d(true);
            }
            if (wxaPkgWrappingInfoD == null) {
                throw new IllegalArgumentException("Unknown result[SubProcessLoad]");
            }
            f71324a = new WxaCommLibRuntimeReader$PkgReader(wxaPkgWrappingInfoD);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "load(), useSubProcessLoadRemote, success", null);
            ((rd5.t0) rd5.t0.f344539d).g(new k7());
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.plugin.appbrand.app.h9.aa().getClass();
            com.tencent.mm.plugin.appbrand.app.h9.Ra();
            if (!rg0.j1.a()) {
                throw new WxaCommLibRuntimeReader$AccountNotReadyError();
            }
        } else if (!com.tencent.mm.sdk.platformtools.a3.p()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "load(), mm process not exists", null);
            throw new NoSuchElementException("mm process not exists");
        }
        try {
            f71324a = d(z16);
        } catch (Throwable th6) {
            f71325b.cancel(false);
            f71325b = null;
            throw th6;
        }
    }

    public static ICommLibReader d(boolean z16) throws Exception {
        if (f71325b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "loadAwaitingRetriever(isForPreload:%b), wait for existing retriever", Boolean.valueOf(z16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "loadAwaitingRetriever(isForPreload:%b), new retriever", Boolean.valueOf(z16));
            rd5.u0 u0Var = rd5.t0.f344539d;
            j7 j7Var = new j7();
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            f71325b = t0Var.l(j7Var, 0L);
        }
        Object obj = f71325b.get(z16 ? 30L : 5L, TimeUnit.SECONDS);
        if (obj instanceof ICommLibReader) {
            return (ICommLibReader) obj;
        }
        if (obj instanceof WxaPkgWrappingInfo) {
            WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) obj;
            return wxaPkgWrappingInfo.f71038f ? AssetReader.f71010m : new WxaCommLibRuntimeReader$PkgReader(wxaPkgWrappingInfo);
        }
        if (obj instanceof WxaCommLibRuntimeReader$AccountNotReadyError) {
            throw ((WxaCommLibRuntimeReader$AccountNotReadyError) obj);
        }
        if (obj instanceof Exception) {
            throw ((Exception) obj);
        }
        throw new IllegalArgumentException("Unknown result ".concat(obj == null ? "null" : obj.getClass().getName()));
    }

    public static synchronized void e() {
        AssetReader assetReader;
        try {
            c(false);
        } catch (Throwable th6) {
            try {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "loadOrFallback throw %s", Log.getStackTraceString(th6));
                if (f71324a == null) {
                    assetReader = AssetReader.f71010m;
                }
            } catch (Throwable th7) {
                if (f71324a == null) {
                    f71324a = AssetReader.f71010m;
                }
                throw th7;
            }
        }
        if (f71324a == null) {
            assetReader = AssetReader.f71010m;
            f71324a = assetReader;
        }
    }
}
