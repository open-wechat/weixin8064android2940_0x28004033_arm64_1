package com.tencent.shadow.dynamic.host;

import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;

/* loaded from: classes11.dex */
public class HostOpenPathDelegator {
    private static final Logger logger = LoggerFactory.getLogger("WVA.HostOpenPathDelegator");
    private static IHostOpenedFdCallback mCallback;

    public static IHostOpenedFdCallback getCallback() {
        return mCallback;
    }

    public static void setCallback(IHostOpenedFdCallback iHostOpenedFdCallback) {
        mCallback = iHostOpenedFdCallback;
        logger.info("HostOpenPathDelegator setCallback:" + iHostOpenedFdCallback);
    }
}
