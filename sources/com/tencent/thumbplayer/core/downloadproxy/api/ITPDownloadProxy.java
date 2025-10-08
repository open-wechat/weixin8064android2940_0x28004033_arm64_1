package com.tencent.thumbplayer.core.downloadproxy.api;

import android.content.Context;

/* loaded from: classes14.dex */
public interface ITPDownloadProxy {
    int checkResourceStatus(String str, String str2, int i16);

    int clearCache(String str, String str2, int i16);

    int deinit();

    String getClipPlayUrl(int i16, int i17, int i18);

    String getNativeInfo(int i16);

    String getPlayErrorCodeStr(int i16);

    String getPlayUrl(int i16, int i17);

    long getResourceSize(String str, String str2);

    int init(Context context, TPDLProxyInitParam tPDLProxyInitParam);

    int pauseDownload(int i16);

    void pushEvent(int i16);

    int removeStorageCache(String str);

    int resumeDownload(int i16);

    boolean setClipInfo(int i16, int i17, String str, TPDownloadParam tPDownloadParam);

    void setLogListener(ITPDLProxyLogListener iTPDLProxyLogListener);

    void setMaxStorageSizeMB(long j16);

    void setPlayState(int i16, int i17);

    void setUserData(String str, Object obj);

    int startClipOfflineDownload(String str, int i16, ITPOfflineDownloadListener iTPOfflineDownloadListener);

    int startClipPlay(String str, int i16, ITPPlayListener iTPPlayListener);

    int startClipPreload(String str, int i16, ITPPreLoadListener iTPPreLoadListener);

    int startOfflineDownload(String str, TPDownloadParam tPDownloadParam, ITPOfflineDownloadListener iTPOfflineDownloadListener);

    int startPlay(String str, TPDownloadParam tPDownloadParam, ITPPlayListener iTPPlayListener);

    int startPreload(String str, TPDownloadParam tPDownloadParam, ITPPreLoadListener iTPPreLoadListener);

    void startTask(int i16);

    void stopOfflineDownload(int i16);

    void stopPlay(int i16);

    void stopPreload(int i16);

    void updateStoragePath(String str);

    void updateTaskInfo(int i16, String str, Object obj);
}
