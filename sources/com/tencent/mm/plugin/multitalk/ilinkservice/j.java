package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f140859d;

    public j(c cVar) {
        this.f140859d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.multitalk.model.v0 v0Var = this.f140859d.f140713a;
        if (v0Var == null || v0Var.f141368s == k83.e4.Init) {
            return;
        }
        v0Var.f(false, false);
    }
}
