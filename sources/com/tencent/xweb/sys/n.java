package com.tencent.xweb.sys;

import com.tencent.xweb.e1;
import gg5.t0;
import gg5.w3;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f204556d;

    public n(e1 e1Var) {
        this.f204556d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            o.a();
            w3.f("SysWebFactory.PreIniter", "preInit, enforce main looper & finish init");
            o.f204557a = true;
            e1 e1Var = this.f204556d;
            if (e1Var != null) {
                e1Var.a();
            }
        } catch (Throwable th6) {
            w3.d("SysWebFactory.PreIniter", "ensureSystemWebViewGlobalLooper error", th6);
            t0.e(577L, 233L, 1L);
        }
    }
}
