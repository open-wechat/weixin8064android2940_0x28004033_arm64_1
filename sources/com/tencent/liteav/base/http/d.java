package com.tencent.liteav.base.http;

import java.io.IOException;

/* loaded from: classes14.dex */
final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final HttpClientAndroid f27913a;

    /* renamed from: b, reason: collision with root package name */
    private final long f27914b;

    private d(HttpClientAndroid httpClientAndroid, long j16) {
        this.f27913a = httpClientAndroid;
        this.f27914b = j16;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, long j16) {
        return new d(httpClientAndroid, j16);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        HttpClientAndroid.lambda$resumeRepeatDownload$3(this.f27913a, this.f27914b);
    }
}
