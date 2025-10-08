package com.tencent.qqmusic.mediaplayer.upstream;

import java.io.IOException;

/* loaded from: classes14.dex */
public interface Loader {

    /* loaded from: classes13.dex */
    public interface Factory {
        Loader createLoader(Listener listener);
    }

    public interface Listener {
        void onLoadCancelled(boolean z16);

        void onLoadCompleted();

        void onLoadError(IOException iOException);

        void onLoadProgress(long j16, long j17);
    }

    void cancelLoading();

    long getUpstreamSize();

    boolean isLoading();

    void prepare();

    void shutdown();

    void startLoading(Chunk chunk);
}
