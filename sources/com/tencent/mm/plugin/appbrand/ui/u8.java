package com.tencent.mm.plugin.appbrand.ui;

import android.util.Log;

/* loaded from: classes8.dex */
public final class u8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v8 f85022d;

    public u8(v8 v8Var) {
        this.f85022d = v8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            Log.getStackTraceString(new Throwable());
        }
        this.f85022d.f85056e = false;
    }
}
