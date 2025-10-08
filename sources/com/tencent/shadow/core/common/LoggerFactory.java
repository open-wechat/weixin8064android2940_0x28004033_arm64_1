package com.tencent.shadow.core.common;

/* loaded from: classes11.dex */
public final class LoggerFactory {
    private static volatile ILoggerFactory sILoggerFactory;

    public static ILoggerFactory getILoggerFactory() {
        return sILoggerFactory;
    }

    public static Logger getLogger(Class<?> cls) {
        return getILoggerFactory().getLogger(cls.getSimpleName());
    }

    public static long getNativeLogFunc() {
        return getILoggerFactory().getNativeLogFunc();
    }

    public static void init(boolean z16) {
        getILoggerFactory().init(z16);
    }

    public static void setILoggerFactory(ILoggerFactory iLoggerFactory) {
        sILoggerFactory = iLoggerFactory;
    }

    public static Logger getLogger(String str) {
        return getILoggerFactory().getLogger(str);
    }
}
