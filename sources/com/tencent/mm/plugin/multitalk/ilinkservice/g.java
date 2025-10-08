package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f140780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f140781e;

    public g(c cVar, c0 c0Var) {
        this.f140781e = cVar;
        this.f140780d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140781e;
        if (cVar.f140713a != null) {
            cVar.f140713a.E(cVar.a(this.f140780d));
        }
    }
}
