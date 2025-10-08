package com.tencent.mm.plugin.flash;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.YtLogger;

/* loaded from: classes13.dex */
public class q implements YtLogger.IYtLoggerListener {
    public q(r rVar) {
    }

    @Override // com.tencent.youtu.sdkkitframework.common.YtLogger.IYtLoggerListener
    public void log(String str, String str2) {
        m2.j("MicroMsg.YTLog", "%s:%s", str, str2);
    }
}
