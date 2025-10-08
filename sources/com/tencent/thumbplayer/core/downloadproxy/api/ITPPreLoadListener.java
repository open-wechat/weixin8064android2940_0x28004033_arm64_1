package com.tencent.thumbplayer.core.downloadproxy.api;

/* loaded from: classes14.dex */
public interface ITPPreLoadListener {
    void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str);

    void onPrepareError(int i16, int i17, String str);

    void onPrepareOK();
}
