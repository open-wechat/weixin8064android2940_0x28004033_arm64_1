package com.tencent.liteav.base.http;

import java.io.IOException;

/* loaded from: classes14.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final HttpClientAndroid f27911a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f27912b;

    private c(HttpClientAndroid httpClientAndroid, Long l16) {
        this.f27911a = httpClientAndroid;
        this.f27912b = l16;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, Long l16) {
        return new c(httpClientAndroid, l16);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        HttpClientAndroid.lambda$resumeRepeatDownload$2(this.f27911a, this.f27912b);
    }
}
