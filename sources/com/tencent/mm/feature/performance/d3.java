package com.tencent.mm.feature.performance;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d3 f63609d = new d3();

    public d3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        HandlerThread handlerThread = new HandlerThread("cpu-collect");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
