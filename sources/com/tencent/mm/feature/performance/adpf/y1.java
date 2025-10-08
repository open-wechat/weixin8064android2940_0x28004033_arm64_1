package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y1 f63571d = new y1();

    public y1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
