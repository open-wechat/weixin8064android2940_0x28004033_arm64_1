package com.tencent.liteav.base.http;

import com.tencent.liteav.base.http.HttpClientAndroid;
import java.io.IOException;

/* loaded from: classes14.dex */
final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final HttpClientAndroid f27908a;

    /* renamed from: b, reason: collision with root package name */
    private final HttpClientAndroid.e f27909b;

    private a(HttpClientAndroid httpClientAndroid, HttpClientAndroid.e eVar) {
        this.f27908a = httpClientAndroid;
        this.f27909b = eVar;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, HttpClientAndroid.e eVar) {
        return new a(httpClientAndroid, eVar);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.f27908a.doRequest(this.f27909b);
    }
}
