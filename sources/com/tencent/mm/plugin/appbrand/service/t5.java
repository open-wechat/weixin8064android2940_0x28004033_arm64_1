package com.tencent.mm.plugin.appbrand.service;

import android.os.SystemClock;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.stubs.logger.Log;

/* loaded from: classes6.dex */
public final class t5 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f83616a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f83617b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f83618c;

    public t5(c0 c0Var, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, long j16) {
        this.f83616a = c0Var;
        this.f83617b = rVar;
        this.f83618c = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        int i16 = kotlin.jvm.internal.o.b("ok", str) ? 4 : 6;
        StringBuilder sb6 = new StringBuilder("evaluate wxNative.js end. appId:");
        sb6.append(this.f83616a.getAppId());
        sb6.append(", contextId:");
        sb6.append(this.f83617b.o());
        sb6.append(", result:'");
        sb6.append(str);
        sb6.append("', cost:");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f83618c);
        sb6.append("ms");
        Log.println(i16, "MicroMsg.AppBrand.WXNativeInjector", sb6.toString());
    }
}
