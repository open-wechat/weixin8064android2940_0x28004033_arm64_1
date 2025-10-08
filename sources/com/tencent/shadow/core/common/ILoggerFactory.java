package com.tencent.shadow.core.common;

/* loaded from: classes11.dex */
public interface ILoggerFactory {
    Logger getLogger(String str);

    long getNativeLogFunc();

    void init(boolean z16);
}
