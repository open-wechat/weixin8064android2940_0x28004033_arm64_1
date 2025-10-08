package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q0 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ w0 f75589d;

    public q0(w0 w0Var) {
        this.f75589d = w0Var;
    }

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        if (r11.b.BACKGROUND == bVar) {
            w0 w0Var = this.f75589d;
            if (w0Var.f75631s.isEmpty()) {
                m2.j(w0Var.f75620e, "onRunningStateChanged, disable", null);
                s.s4(w0Var, false, 1, null);
            }
        }
    }
}
