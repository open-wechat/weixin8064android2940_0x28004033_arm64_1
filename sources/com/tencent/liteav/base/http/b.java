package com.tencent.liteav.base.http;

/* loaded from: classes14.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final HttpClientAndroid f27910a;

    private b(HttpClientAndroid httpClientAndroid) {
        this.f27910a = httpClientAndroid;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid) {
        return new b(httpClientAndroid);
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.lambda$cancelAll$1(this.f27910a);
    }
}
