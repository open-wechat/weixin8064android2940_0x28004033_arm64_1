package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes6.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77201e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f77202f;

    public s(u uVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77202f = uVar;
        this.f77200d = lVar;
        this.f77201e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f77200d.a(this.f77201e, this.f77202f.o("fail:system permission denied"));
    }
}
