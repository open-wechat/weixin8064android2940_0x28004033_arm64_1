package com.tencent.mm.sdk.platformtools;

import android.os.Looper;

/* loaded from: classes7.dex */
public class f4 implements w1 {

    /* renamed from: b, reason: collision with root package name */
    public static final f4 f182064b = new f4();

    /* renamed from: a, reason: collision with root package name */
    public final r3 f182065a = new r3(Looper.getMainLooper());

    public void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f182065a.d(runnable);
        }
    }
}
