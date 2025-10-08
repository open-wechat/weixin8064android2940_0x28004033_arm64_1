package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes7.dex */
public class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f93377d;

    public i3(j3 j3Var, Object obj) {
        this.f93377d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = (String) this.f93377d;
        if (!l3.sa().x0(str) || ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h(str)) {
            return;
        }
        rg0.j1.n().f345592b.g(new tv1.i(str, null));
    }
}
