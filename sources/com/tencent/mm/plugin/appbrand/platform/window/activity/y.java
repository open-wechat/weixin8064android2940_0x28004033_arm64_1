package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes8.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f82582d;

    /* renamed from: e */
    public final /* synthetic */ b0 f82583e;

    public y(b0 b0Var, a0 a0Var) {
        this.f82583e = b0Var;
        this.f82582d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f82583e;
        e4 e4Var = b0Var.f82479c;
        if (e4Var != null) {
            e4Var.d();
        }
        b0Var.f82477a = 0;
        b0Var.f82478b = this.f82582d;
        e4 e4Var2 = new e4(Looper.getMainLooper(), (d4) new x(this), true);
        b0Var.f82479c = e4Var2;
        e4Var2.c(500L, 500L);
    }
}
