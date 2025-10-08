package com.tencent.mm.plugin.appbrand.pip;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f82460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f82461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f82462f;

    public v(y yVar, boolean z16, float f16) {
        this.f82462f = yVar;
        this.f82460d = z16;
        this.f82461e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f82460d;
        y yVar = this.f82462f;
        if (z16) {
            yVar.f82471a.f82427f.q(this.f82461e);
        } else {
            yVar.f82471a.f82427f.l();
        }
    }
}
