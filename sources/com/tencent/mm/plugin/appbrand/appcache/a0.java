package com.tencent.mm.plugin.appbrand.appcache;

import org.chromium.net.UrlRequest;

/* loaded from: classes8.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UrlRequest f71046d;

    public a0(UrlRequest urlRequest) {
        this.f71046d = urlRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UrlRequest request = this.f71046d;
        kotlin.jvm.internal.o.f(request, "$request");
        if (request.isDone()) {
            return;
        }
        request.cancel();
    }
}
