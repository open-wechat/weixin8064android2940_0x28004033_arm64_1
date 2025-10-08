package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class s7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f77208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t7 f77209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(di5.a aVar, t7 t7Var) {
        super(0);
        this.f77208d = aVar;
        this.f77209e = t7Var;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) this.f77208d.invoke();
        if (appBrandRuntime != null) {
            return g.f76960e.V(appBrandRuntime);
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f77209e.f77228b, "service#get, runtime is null ", null);
        return null;
    }
}
