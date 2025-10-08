package com.tencent.qqmusic.mediaplayer;

import java.lang.Thread;

/* loaded from: classes13.dex */
public interface QMThreadExecutor {
    void execute(Runnable runnable, Thread.UncaughtExceptionHandler uncaughtExceptionHandler);
}
