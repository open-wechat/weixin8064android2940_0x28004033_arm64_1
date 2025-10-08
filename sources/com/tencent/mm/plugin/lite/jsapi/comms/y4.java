package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z4 f135217d;

    public y4(z4 z4Var) {
        this.f135217d = z4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z4 z4Var = this.f135217d;
        if (w6.k(z4Var.f135229n)) {
            w6.h(z4Var.f135229n);
        }
    }
}
