package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f201533d;

    /* renamed from: e */
    public final /* synthetic */ String f201534e;

    /* renamed from: f */
    public final /* synthetic */ va5.c f201535f;

    /* renamed from: g */
    public final /* synthetic */ long f201536g;

    /* renamed from: h */
    public final /* synthetic */ v1 f201537h;

    /* renamed from: i */
    public final /* synthetic */ va5.k f201538i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(m0 m0Var, String str, va5.c cVar, long j16, v1 v1Var, va5.k kVar) {
        super(0);
        this.f201533d = m0Var;
        this.f201534e = str;
        this.f201535f = cVar;
        this.f201536g = j16;
        this.f201537h = v1Var;
        this.f201538i = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f201533d.f201615a + ". resetTileManager:" + this.f201534e + ". success. imageInfo=" + this.f201535f.a() + ". preferredTileSize=" + wa5.h.f(this.f201536g) + ", tileGridMap=" + q0.c(this.f201537h.f201765t) + ". '" + this.f201538i.a() + '\'';
    }
}
