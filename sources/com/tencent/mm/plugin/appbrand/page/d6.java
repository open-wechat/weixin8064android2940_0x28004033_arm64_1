package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f81484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f81485e;

    public d6(p5 p5Var, boolean z16) {
        this.f81485e = p5Var;
        this.f81484d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rd1.b bVar = this.f81485e.H;
        if (bVar == null) {
            return;
        }
        bVar.setLoadingIconVisibility(this.f81484d);
    }
}
