package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class p0 implements jh4.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f89024d;

    public p0(q0 q0Var) {
        this.f89024d = q0Var;
    }

    @Override // jh4.c
    public void u(String eventType, String event, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(event, "event");
        this.f89024d.c().u(eventType, event, valueCallback);
    }
}
