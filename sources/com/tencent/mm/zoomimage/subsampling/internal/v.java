package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f201734d;

    /* renamed from: e */
    public final /* synthetic */ String f201735e;

    /* renamed from: f */
    public final /* synthetic */ va5.k f201736f;

    /* renamed from: g */
    public final /* synthetic */ long f201737g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.x0 f201738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(m0 m0Var, String str, va5.k kVar, long j16, kotlinx.coroutines.x0 x0Var) {
        super(0);
        this.f201734d = m0Var;
        this.f201735e = str;
        this.f201736f = kVar;
        this.f201737g = j16;
        this.f201738h = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f201734d.f201615a + ". resetTileDecoder:" + this.f201735e + ". skipped. parameters are not ready yet. subsamplingImage=" + this.f201736f + ", contentSize=" + wa5.h.f(this.f201737g) + ", coroutineScope=" + this.f201738h;
    }
}
