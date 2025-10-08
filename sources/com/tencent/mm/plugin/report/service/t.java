package com.tencent.mm.plugin.report.service;

import android.os.Build;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class t extends sg0.x {

    /* renamed from: d */
    public final /* synthetic */ Runnable f148976d;

    public t(KVCommCrossProcessReceiver kVCommCrossProcessReceiver, Runnable runnable) {
        this.f148976d = runnable;
    }

    @Override // sg0.t
    public void b() {
        if (Build.VERSION.SDK_INT < 28 || !Process.isIsolated()) {
            m2.j("MicroMsg.KVCommCrossProcessReceiver", "Delay post", null);
            KVCommCrossProcessReceiver.f148792a.post(this.f148976d);
        }
    }
}
