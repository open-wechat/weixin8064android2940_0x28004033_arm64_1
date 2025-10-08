package com.tencent.xweb.sys;

import android.webkit.HttpAuthHandler;

/* loaded from: classes6.dex */
public class f implements com.tencent.xweb.u {

    /* renamed from: a, reason: collision with root package name */
    public final HttpAuthHandler f204543a;

    public f(HttpAuthHandler httpAuthHandler) {
        this.f204543a = httpAuthHandler;
    }

    @Override // com.tencent.xweb.u
    public void cancel() {
        this.f204543a.cancel();
    }
}
