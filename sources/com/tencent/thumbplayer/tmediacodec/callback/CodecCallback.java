package com.tencent.thumbplayer.tmediacodec.callback;

/* loaded from: classes13.dex */
public interface CodecCallback {
    void onCreate(Boolean bool);

    void onRealRelease();

    void onReuseCodecAPIException(String str, Throwable th6);

    void onStarted(Boolean bool, String str);

    void onTransToKeepPool();

    void onTransToRunningPool();
}
