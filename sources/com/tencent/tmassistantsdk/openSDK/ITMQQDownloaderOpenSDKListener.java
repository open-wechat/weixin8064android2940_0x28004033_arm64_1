package com.tencent.tmassistantsdk.openSDK;

/* loaded from: classes11.dex */
public interface ITMQQDownloaderOpenSDKListener {
    void OnDownloadTaskProgressChanged(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, long j16, long j17);

    void OnDownloadTaskStateChanged(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, int i16, int i17, String str);

    void OnQQDownloaderInvalid();

    void OnServiceFree();
}
