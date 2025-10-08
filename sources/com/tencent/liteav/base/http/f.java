package com.tencent.liteav.base.http;

import com.tencent.liteav.base.http.HttpClientAndroid;
import java.io.IOException;

/* loaded from: classes14.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final HttpClientAndroid f27916a;

    /* renamed from: b, reason: collision with root package name */
    private final HttpClientAndroid.f f27917b;

    /* renamed from: c, reason: collision with root package name */
    private final long f27918c;

    private f(HttpClientAndroid httpClientAndroid, HttpClientAndroid.f fVar, long j16) {
        this.f27916a = httpClientAndroid;
        this.f27917b = fVar;
        this.f27918c = j16;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, HttpClientAndroid.f fVar, long j16) {
        return new f(httpClientAndroid, fVar, j16);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        HttpClientAndroid.lambda$doReadData$5(this.f27916a, this.f27917b, this.f27918c);
    }
}
