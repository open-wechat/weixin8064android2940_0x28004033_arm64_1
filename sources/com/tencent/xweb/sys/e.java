package com.tencent.xweb.sys;

import android.webkit.SslErrorHandler;
import com.tencent.xweb.l0;

/* loaded from: classes6.dex */
public class e implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final SslErrorHandler f204542a;

    public e(SslErrorHandler sslErrorHandler) {
        this.f204542a = sslErrorHandler;
    }

    @Override // com.tencent.xweb.l0
    public void a() {
        this.f204542a.proceed();
    }

    @Override // com.tencent.xweb.l0
    public void cancel() {
        this.f204542a.cancel();
    }
}
