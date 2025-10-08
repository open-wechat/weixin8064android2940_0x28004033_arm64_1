package com.tencent.liteav.base.http;

/* loaded from: classes14.dex */
final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final HttpClientAndroid f27915a;

    private e(HttpClientAndroid httpClientAndroid) {
        this.f27915a = httpClientAndroid;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid) {
        return new e(httpClientAndroid);
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.lambda$destroy$4(this.f27915a);
    }
}
