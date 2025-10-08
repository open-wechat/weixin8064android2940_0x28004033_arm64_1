package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.utils.y3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f82412d;

    public m0(o0 o0Var) {
        this.f82412d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable;
        o0 o0Var = this.f82412d;
        m2.j(o0Var.f82422a, "transferTo, run pendingCancelableShowTask", null);
        y3 y3Var = o0Var.f82445x;
        String str = o0Var.f82422a;
        if (y3Var == null) {
            m2.j(str, "transferTo, pendingCancelableShowTask is null", null);
            return;
        }
        y3Var.a();
        if (!(o0Var.f82445x.f85371g.get() <= 0) && (runnable = o0Var.f82445x.f85369e) != null) {
            m2.j(str, "transferTo, run extraTask", null);
            runnable.run();
        }
        o0Var.f82445x = null;
    }
}
