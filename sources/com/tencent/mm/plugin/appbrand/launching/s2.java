package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;

/* loaded from: classes8.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f80277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f80279f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandSysConfigWC f80280g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(kotlin.jvm.internal.c0 c0Var, String str, boolean z16, AppBrandSysConfigWC appBrandSysConfigWC) {
        super(0);
        this.f80277d = c0Var;
        this.f80278e = str;
        this.f80279f = z16;
        this.f80280g = appBrandSysConfigWC;
    }

    @Override // di5.a
    public Object invoke() {
        this.f80277d.f292771d = true;
        return ((rd5.t0) rd5.t0.f344539d).c(new v2(this.f80278e, this.f80279f, this.f80280g, null));
    }
}
