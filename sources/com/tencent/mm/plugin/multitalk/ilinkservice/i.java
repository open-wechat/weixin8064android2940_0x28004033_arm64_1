package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f140802d;

    public i(c cVar) {
        this.f140802d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.multitalk.model.v0 v0Var = this.f140802d.f140713a;
        if (v0Var != null) {
            v0Var.f(false, false);
        }
    }
}
