package com.facebook.soloader;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class b0 extends UnsatisfiedLinkError {
    public b0(Throwable th6, String str) {
        super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(e0.c()) + " error: " + str);
        initCause(th6);
    }
}
