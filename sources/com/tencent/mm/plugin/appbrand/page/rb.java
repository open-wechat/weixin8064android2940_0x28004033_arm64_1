package com.tencent.mm.plugin.appbrand.page;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class rb implements nb1.l {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f81970a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nb1.l f81971b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wb f81972c;

    public rb(wb wbVar, nb1.l lVar) {
        this.f81972c = wbVar;
        this.f81971b = lVar;
    }

    @Override // nb1.l
    public void a(nb1.m mVar, boolean z16) {
        boolean andSet = this.f81970a.getAndSet(true);
        wb wbVar = this.f81972c;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewOrientationExtensionImpl[AppBrandSplashAd]", "resetPageOrientation, onOrientationChanged, appId[%s] url[%s] orientation[%s] success[%b], hasFiredCallback[%b]", wbVar.g(), wbVar.i(), mVar, Boolean.valueOf(z16), Boolean.valueOf(andSet));
        if (andSet) {
            return;
        }
        nb1.l lVar = this.f81971b;
        if (lVar != null) {
            lVar.a(mVar, z16);
        }
        wbVar.k(false);
    }
}
