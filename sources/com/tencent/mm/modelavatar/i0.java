package com.tencent.mm.modelavatar;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.k6;

/* loaded from: classes8.dex */
public abstract class i0 implements k6, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f66346d;

    public i0(Handler handler) {
        this.f66346d = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.f66346d.post(new h0(this));
        }
    }
}
