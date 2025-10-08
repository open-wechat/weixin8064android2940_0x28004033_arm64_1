package com.tencent.mm.plugin.appbrand.utils;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class a3 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f85149b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f85150c;

    public a3(String str, b3 b3Var, long j16) {
        this.f85148a = str;
        this.f85149b = b3Var;
        this.f85150c = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        long j16 = this.f85150c;
        d3.a(this.f85148a, this.f85149b, (String) obj, j16);
    }
}
