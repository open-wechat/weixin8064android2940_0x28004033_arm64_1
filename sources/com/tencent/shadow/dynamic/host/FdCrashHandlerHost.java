package com.tencent.shadow.dynamic.host;

import android.os.ParcelFileDescriptor;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import java.io.File;

/* loaded from: classes10.dex */
public final class FdCrashHandlerHost {
    private static final Logger logger = LoggerFactory.getLogger("WVA.FdCrashHandlerHost");
    private static String mJavaDumpPath;
    private static String mNativeDumpPath;

    public static ParcelFileDescriptor getJavaDumpFd() {
        try {
            return ParcelFileDescriptor.open(new File(mJavaDumpPath), 939524096);
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    public static ParcelFileDescriptor getNativeDumpFd() {
        try {
            return ParcelFileDescriptor.open(new File(mNativeDumpPath), 939524096);
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    public static void init(String str, String str2) {
        logger.info("initCrashHandlerByFd path init: javaPath=" + str + ", nativePath=" + str2);
        mJavaDumpPath = str;
        mNativeDumpPath = str2;
    }

    public static boolean isInitialized() {
        return (mJavaDumpPath == null || mNativeDumpPath == null) ? false : true;
    }
}
