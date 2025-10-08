package com.tencent.mm.plugin.appbrand.launching.precondition;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f80132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f80133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f80134f;

    public k(l lVar, String str, Boolean bool) {
        this.f80134f = lVar;
        this.f80132d = str;
        this.f80133e = bool;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f80134f;
        if (this.f80132d.equals(lVar.f80141d.f80142d.f72848d) && this.f80133e.booleanValue()) {
            lVar.f80141d.f80143e.run();
        } else {
            lVar.f80141d.f80144f.f80109b.f80087f.e(null, null);
        }
    }
}
