package com.tencent.mm.plugin.appbrand.launching;

import android.webkit.ValueCallback;
import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes8.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f79702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IPCInteger f79703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(j11.w0 w0Var, IPCInteger iPCInteger) {
        super(0);
        this.f79702d = w0Var;
        this.f79703e = iPCInteger;
    }

    @Override // di5.a
    public Object invoke() {
        ValueCallback valueCallback = this.f79702d.f275972p;
        IPCInteger iPCInteger = this.f79703e;
        valueCallback.onReceiveValue(iPCInteger != null ? Integer.valueOf(iPCInteger.f64404d) : null);
        return oh5.f0.f319900a;
    }
}
