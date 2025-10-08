package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class wc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f85693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dd f85694e;

    public wc(k6 k6Var, dd ddVar) {
        this.f85693d = k6Var;
        this.f85694e = ddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd.a(this.f85693d, this.f85694e);
    }
}
