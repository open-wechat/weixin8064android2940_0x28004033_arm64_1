package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f201776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f201777f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ va5.c f201778g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ va5.k f201779h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(m0 m0Var, String str, long j16, va5.c cVar, va5.k kVar) {
        super(0);
        this.f201775d = m0Var;
        this.f201776e = str;
        this.f201777f = j16;
        this.f201778g = cVar;
        this.f201779h = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f201775d.f201615a + ". resetTileDecoder:" + this.f201776e + ". success. contentSize=" + wa5.h.f(this.f201777f) + ", imageInfo=" + this.f201778g.a() + ". '" + this.f201779h.a() + '\'';
    }
}
