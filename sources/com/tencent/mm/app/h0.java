package com.tencent.mm.app;

import android.content.Context;

/* loaded from: classes6.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l0 f50828d;

    public h0(l0 l0Var) {
        this.f50828d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (pg.a.g(iw1.d0.clicfg_crash_push_double_upload_v2, true)) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            l0 l0Var = this.f50828d;
            l0Var.a(context);
            l0Var.f50913d.postDelayed(l0Var.f50914e, 3600000L);
        }
    }
}
