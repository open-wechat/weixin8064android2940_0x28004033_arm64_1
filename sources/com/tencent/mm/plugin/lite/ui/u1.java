package com.tencent.mm.plugin.lite.ui;

import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes10.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f135824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135825e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f135826f;

    public u1(v1 v1Var, String str, Object obj) {
        this.f135824d = v1Var;
        this.f135825e = str;
        this.f135826f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MethodChannel methodChannel = this.f135824d.f135829d;
        if (methodChannel != null) {
            methodChannel.invokeMethod(this.f135825e, this.f135826f);
        }
    }
}
