package com.tencent.xweb;

import gg5.w3;

/* loaded from: classes6.dex */
public class XWebCoreWrapper implements zf5.h {
    public static final String TAG = "XWebCoreWrapper";

    public Class<?> getBridgeClass(String str) {
        try {
            ClassLoader webViewCoreClassLoader = getWebViewCoreClassLoader();
            if (webViewCoreClassLoader == null) {
                return null;
            }
            return webViewCoreClassLoader.loadClass(getBridgePackageName() + "." + str);
        } catch (Throwable th6) {
            w3.g(TAG, "getBridgeClass failed, class:" + str + ", error:" + th6);
            return null;
        }
    }

    public Object getBridgeObject(Object obj) {
        try {
            return new gg5.j0(obj, "getBridge", new Class[0]).b(new Object[0]);
        } catch (Throwable th6) {
            w3.g(TAG, "getBridgeObject failed, object:" + obj + ", error:" + th6);
            return null;
        }
    }

    public String getBridgePackageName() {
        return null;
    }

    public Class<?> getClass(String str) {
        try {
            ClassLoader webViewCoreClassLoader = getWebViewCoreClassLoader();
            if (webViewCoreClassLoader != null) {
                return webViewCoreClassLoader.loadClass(str);
            }
            return null;
        } catch (Throwable th6) {
            w3.g(TAG, "getClass failed, class:" + str + ", error:" + th6);
            return null;
        }
    }

    public ClassLoader getWebViewCoreClassLoader() {
        return null;
    }

    @Override // zf5.h
    public boolean hasFeature(int i16) {
        return false;
    }

    @Override // zf5.h
    public boolean invokeNativeChannel(int i16, Object[] objArr) {
        return false;
    }

    @Override // zf5.h
    public Object invokeRuntimeChannel(int i16, Object[] objArr) {
        return null;
    }
}
