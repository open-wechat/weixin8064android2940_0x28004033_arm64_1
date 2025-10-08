package com.tencent.mm.plugin.webview.modeltools;

import android.os.Looper;

/* loaded from: classes6.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f173297d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(long j16) {
        super(0);
        this.f173297d = j16;
    }

    @Override // di5.a
    public Object invoke() {
        Looper.myQueue().addIdleHandler(new s0(this.f173297d));
        return oh5.f0.f319900a;
    }
}
