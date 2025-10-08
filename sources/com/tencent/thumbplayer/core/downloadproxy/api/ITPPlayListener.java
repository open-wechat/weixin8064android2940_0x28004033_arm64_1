package com.tencent.thumbplayer.core.downloadproxy.api;

import java.util.Map;

/* loaded from: classes14.dex */
public interface ITPPlayListener {
    public static final int MESSAGE_FLV_PRELOAD_STATUS = 5;
    public static final int MESSAGE_HTTP_HEADER = 3;
    public static final int MESSAGE_MULTI_NETWORK_LOW_SPEED = 10;
    public static final int MESSAGE_MULTI_NETWORK_STATUS = 11;
    public static final int MESSAGE_NOTIFY_M3U8_CONTENT = 4;
    public static final int MESSAGE_NOTIFY_PLAYER_SWITCH_DEFINITION = 2;
    public static final int MESSAGE_PLAY_VIDEO_NO_MORE_CACHE = 1;
    public static final int MESSAGE_QUIC_DOWNLOAD_STATUS = 6;
    public static final int MESSAGE_TAB_TESTID = 8;
    public static final int MSG_M3U8_REFRESH = 9;

    long getAdvRemainTime();

    String getContentType(int i16, String str, String str2);

    int getCurrentPlayClipNo();

    long getCurrentPlayOffset();

    long getCurrentPosition();

    String getDataFilePath(int i16, String str, String str2);

    long getDataTotalSize(int i16, String str, String str2);

    String getM3U8Content(int i16, String str, String str2);

    Object getPlayInfo(long j16);

    Object getPlayInfo(String str);

    long getPlayerBufferLength();

    void onDownloadCdnUrlExpired(Map<String, String> map);

    void onDownloadCdnUrlInfoUpdate(String str, String str2, String str3, String str4);

    void onDownloadCdnUrlUpdate(String str);

    void onDownloadError(int i16, int i17, String str);

    void onDownloadFinish();

    void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str);

    void onDownloadProtocolUpdate(String str, String str2);

    void onDownloadStatusUpdate(int i16);

    Object onPlayCallback(int i16, Object obj, Object obj2, Object obj3, Object obj4);

    int onReadData(int i16, String str, String str2, long j16, long j17);

    int onStartReadData(int i16, String str, String str2, long j16, long j17);

    int onStopReadData(int i16, String str, String str2, int i17);
}
