package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class l0 implements jh4.w {

    /* renamed from: d, reason: collision with root package name */
    public final String f88994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f88995e;

    public l0(String str, q0 q0Var) {
        this.f88995e = q0Var;
        this.f88994d = str;
    }

    @Override // jh4.w
    public String getId() {
        return this.f88994d;
    }

    @Override // jh4.w
    public void m(int i16) {
    }

    @Override // jh4.c
    public void u(String eventType, String event, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(event, "event");
        this.f88995e.c().u(eventType, event, valueCallback);
    }
}
