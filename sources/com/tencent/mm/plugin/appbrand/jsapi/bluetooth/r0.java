package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class r0 implements o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f75590d;

    public r0(w0 w0Var) {
        this.f75590d = w0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.o
    public void a(f newState) {
        kotlin.jvm.internal.o.g(newState, "newState");
        w0 w0Var = this.f75590d;
        m2.j(w0Var.f75620e, "onAuthorizeStateChange, newState: " + newState, null);
        if (f.f75561f != newState) {
            s.s4(w0Var, false, 1, null);
        }
    }
}
