package com.tencent.xweb.pinus;

import android.util.Log;
import bg5.k;
import bg5.l;
import com.tencent.xweb.XWebCoreWrapper;
import gg5.j0;
import gg5.t0;
import gg5.w3;

/* loaded from: classes6.dex */
public class PSCoreWrapper extends XWebCoreWrapper {
    public static final String BRIDGE_PACKAGE = "com.tencent.xweb.pinus";
    private static final String TAG = "PSCoreWrapper";
    private static PSCoreWrapper sInstance;

    public PSCoreWrapper() {
        sInstance = this;
    }

    public static PSCoreWrapper getInstance() {
        return sInstance;
    }

    public static void handleRuntimeError(Exception exc) {
        w3.c(TAG, "This API is incompatible with the XWeb Pinus runtime library");
        w3.c(TAG, "stack trace: " + Log.getStackTraceString(exc));
    }

    @Override // com.tencent.xweb.XWebCoreWrapper
    public String getBridgePackageName() {
        return BRIDGE_PACKAGE;
    }

    @Override // com.tencent.xweb.XWebCoreWrapper
    public ClassLoader getWebViewCoreClassLoader() {
        return k.f15783a.b();
    }

    @Override // com.tencent.xweb.XWebCoreWrapper, zf5.h
    public boolean hasFeature(int i16) {
        Object objG = k.f15783a.g(80003, new Object[]{Integer.valueOf(i16)});
        if (objG instanceof Boolean) {
            return ((Boolean) objG).booleanValue();
        }
        return false;
    }

    @Override // com.tencent.xweb.XWebCoreWrapper, zf5.h
    public boolean invokeNativeChannel(int i16, Object[] objArr) {
        l lVar = k.f15783a;
        try {
            w3.f("PinusStandAloneChannel", "invokeNativeChannel, funid:" + i16);
            new j0(lVar.a("PSViewDelegate"), "invokeNativeChannel", Integer.TYPE, Object[].class).b(Integer.valueOf(i16), objArr);
            return true;
        } catch (ClassCircularityError e16) {
            w3.c("PinusStandAloneChannel", "invokeNativeChannel ClassCircularityError:" + e16);
            t0.e(938L, 90L, 1L);
            return false;
        } catch (RuntimeException e17) {
            w3.c("PinusStandAloneChannel", "invokeNativeChannel RuntimeException:" + e17);
            t0.e(938L, 89L, 1L);
            return false;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "invokeNativeChannel error", th6);
            t0.e(938L, 91L, 1L);
            return false;
        }
    }

    @Override // com.tencent.xweb.XWebCoreWrapper, zf5.h
    public Object invokeRuntimeChannel(int i16, Object[] objArr) {
        return k.f15783a.g(i16, objArr);
    }
}
