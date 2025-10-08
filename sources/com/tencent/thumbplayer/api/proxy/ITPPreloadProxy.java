package com.tencent.thumbplayer.api.proxy;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes14.dex */
public interface ITPPreloadProxy {

    public interface IPreloadListener {
        void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17);

        void onPrepareError();

        void onPrepareSuccess();
    }

    String getPlayErrorCodeStr(int i16);

    boolean isAvailable();

    void pushEvent(int i16);

    void setPreloadListener(IPreloadListener iPreloadListener);

    int startClipPreload(String str, ArrayList<TPDownloadParamData> arrayList);

    int startPreload(String str, TPDownloadParamData tPDownloadParamData);

    int startPreload(String str, TPDownloadParamData tPDownloadParamData, Map<String, String> map);

    void stopPreload(int i16);
}
