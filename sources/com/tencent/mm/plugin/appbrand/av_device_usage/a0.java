package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.IBinder;

/* loaded from: classes8.dex */
public final class a0 implements IBinder.DeathRecipient {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f72275d;

    public a0(c0 c0Var) {
        this.f72275d = c0Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ue.e.e(new z(this.f72275d));
    }
}
