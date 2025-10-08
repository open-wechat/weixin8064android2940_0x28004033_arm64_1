package com.tencent.mm.plugin.game.model;

import com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK;
import com.tencent.tmassistantsdk.openSDK.TMQQDownloaderOpenSDK;

/* loaded from: classes9.dex */
public class y3 {

    /* renamed from: a, reason: collision with root package name */
    public static y3 f132105a;

    /* renamed from: b, reason: collision with root package name */
    public static ITMQQDownloaderOpenSDK f132106b;

    public static y3 a() {
        if (f132105a == null) {
            synchronized (y3.class) {
                if (f132105a == null) {
                    f132105a = new y3();
                }
            }
        }
        return f132105a;
    }

    public ITMQQDownloaderOpenSDK b() {
        if (f132106b == null) {
            ((ua0.e) ((va0.e) bv4.n0.c(va0.e.class))).getClass();
            TMQQDownloaderOpenSDK tMQQDownloaderOpenSDK = TMQQDownloaderOpenSDK.getInstance();
            f132106b = tMQQDownloaderOpenSDK;
            tMQQDownloaderOpenSDK.initQQDownloaderOpenSDK(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        return f132106b;
    }
}
