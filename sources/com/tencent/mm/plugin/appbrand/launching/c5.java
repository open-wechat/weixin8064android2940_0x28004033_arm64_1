package com.tencent.mm.plugin.appbrand.launching;

import android.webkit.ValueCallback;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f79660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IPCString f79661e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(j11.w0 w0Var, IPCString iPCString) {
        super(0);
        this.f79660d = w0Var;
        this.f79661e = iPCString;
    }

    @Override // di5.a
    public Object invoke() {
        ValueCallback valueCallback = this.f79660d.f275971o;
        IPCString iPCString = this.f79661e;
        valueCallback.onReceiveValue(iPCString != null ? iPCString.f64406d : null);
        return oh5.f0.f319900a;
    }
}
