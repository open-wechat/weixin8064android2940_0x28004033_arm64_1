package com.tencent.mm.plugin.appbrand.platform.window.activity;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f82584d;

    public z(b0 b0Var) {
        this.f82584d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrandDeviceOrientationRetrier", "cancelTikTok reset", null);
        b0 b0Var = this.f82584d;
        e4 e4Var = b0Var.f82479c;
        if (e4Var != null) {
            e4Var.d();
        }
        b0Var.f82477a = 0;
        b0Var.f82478b = null;
    }
}
