package com.tencent.skyline;

import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J&\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u001a\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u001a\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J&\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/skyline/SkylineLog;", "", "Lcom/tencent/skyline/ISkylineLog;", "cb", "Loh5/f0;", "initLogCallBack", "", "tag", "msg", "f", "", "tr", "e", "w", "i", "d", BaseSwitches.V, "mLogCallback", "Lcom/tencent/skyline/ISkylineLog;", "<init>", "()V", "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SkylineLog {
    public static final SkylineLog INSTANCE = new SkylineLog();
    private static ISkylineLog mLogCallback;

    private SkylineLog() {
    }

    public static final void d(String str, String msg) {
        o.g(msg, "msg");
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.d(str, msg);
        }
    }

    public static final void e(String str, String str2, Throwable th6) {
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.e(str, str2);
        }
    }

    public static final void f(String str, String msg) {
        o.g(msg, "msg");
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.e(str, msg);
        }
    }

    public static final void i(String str, String msg) {
        o.g(msg, "msg");
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.i(str, msg);
        }
    }

    public static final void initLogCallBack(ISkylineLog iSkylineLog) {
        mLogCallback = iSkylineLog;
    }

    public static final void v(String str, String msg) {
        o.g(msg, "msg");
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.v(str, msg);
        }
    }

    public static final void w(String str, String msg) {
        o.g(msg, "msg");
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.w(str, msg);
        }
    }

    public static final void e(String str, String msg) {
        o.g(msg, "msg");
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.e(str, msg);
        }
    }

    public static final void w(String str, String str2, Throwable th6) {
        ISkylineLog iSkylineLog = mLogCallback;
        if (iSkylineLog != null) {
            o.d(iSkylineLog);
            iSkylineLog.w(str, str2);
        }
    }
}
