package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class MD5JNILoadGuard {
    private static final boolean[] sLoadedFlag = {false};

    private MD5JNILoadGuard() {
    }

    public static boolean ensureNativeLibrariesLoaded() {
        boolean[] zArr = sLoadedFlag;
        if (zArr[0]) {
            return true;
        }
        try {
            MD5JNILoadGuard.class.getClassLoader();
            eo.d0.n("appbrandcommon");
            zArr[0] = true;
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }
}
