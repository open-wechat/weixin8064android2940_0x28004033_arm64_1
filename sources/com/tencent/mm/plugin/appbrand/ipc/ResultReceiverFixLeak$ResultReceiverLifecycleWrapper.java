package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Bundle;
import android.os.Looper;
import android.support.v4.os.ResultReceiver;

/* loaded from: classes8.dex */
final class ResultReceiverFixLeak$ResultReceiverLifecycleWrapper extends ResultReceiver implements androidx.lifecycle.x {

    /* renamed from: g, reason: collision with root package name */
    public ResultReceiver f73977g;

    public ResultReceiverFixLeak$ResultReceiverLifecycleWrapper(ResultReceiver resultReceiver, androidx.lifecycle.y yVar) {
        super(resultReceiver.f4863e);
        this.f73977g = resultReceiver;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            yVar.getLifecycle().a(this);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new t0(this, yVar));
    }

    @Override // android.support.v4.os.ResultReceiver
    public void a(int i16, Bundle bundle) {
        ResultReceiver resultReceiver = this.f73977g;
        if (resultReceiver != null) {
            resultReceiver.a(i16, bundle);
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public void onDestroy() {
        this.f73977g = null;
    }
}
