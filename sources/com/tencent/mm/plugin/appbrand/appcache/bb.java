package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class bb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModulePkgInfo f71082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(jb jbVar, ModulePkgInfo modulePkgInfo) {
        super(1);
        this.f71081d = jbVar;
        this.f71082e = modulePkgInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x3 it = (x3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        jb jbVar = this.f71081d;
        it.f71636a = jbVar.f71224b;
        it.f71637b = jbVar.f71225c.pkgVersion();
        it.f71638c = this.f71082e.checksumMd5();
        return oh5.f0.f319900a;
    }
}
