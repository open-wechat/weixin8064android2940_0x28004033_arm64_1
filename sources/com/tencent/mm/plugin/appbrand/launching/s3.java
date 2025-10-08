package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;

/* loaded from: classes6.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f80281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f80282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(o3 o3Var, m6 m6Var) {
        super(1);
        this.f80281d = o3Var;
        this.f80282e = m6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WxaPkgLoadProgress progress = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(progress, "progress");
        m6 request = this.f80282e;
        kotlin.jvm.internal.o.f(request, "$request");
        this.f80281d.a(request, progress);
        return oh5.f0.f319900a;
    }
}
