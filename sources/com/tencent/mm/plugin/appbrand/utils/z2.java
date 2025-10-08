package com.tencent.mm.plugin.appbrand.utils;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class z2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f85380b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f85381c;

    public z2(String str, b3 b3Var, long j16) {
        this.f85379a = str;
        this.f85380b = b3Var;
        this.f85381c = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        long j16 = this.f85381c;
        d3.a(this.f85379a, this.f85380b, (String) obj, j16);
    }
}
