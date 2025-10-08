package com.tencent.shadow.dynamic.host;

import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;

/* loaded from: classes11.dex */
public final class FdCrashHandlerGuest {
    private static final Logger logger = LoggerFactory.getLogger("WVA.FdCrashHandlerGuest");
    private static FdCrashHandlerCallback mCallback;

    public static FdCrashHandlerCallback getCallback() {
        logger.info("initCrashHandlerByFd getCallback:" + mCallback);
        return mCallback;
    }

    public static void setCallback(FdCrashHandlerCallback fdCrashHandlerCallback) {
        logger.info("initCrashHandlerByFd setCallback:" + fdCrashHandlerCallback);
        mCallback = fdCrashHandlerCallback;
    }
}
