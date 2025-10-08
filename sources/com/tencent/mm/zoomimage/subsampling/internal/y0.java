package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v1 f201785d;

    /* renamed from: e */
    public final /* synthetic */ int f201786e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(v1 v1Var, int i16) {
        super(0);
        this.f201785d = v1Var;
        this.f201786e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("TileManager. init. imageSize=");
        v1 v1Var = this.f201785d;
        sb6.append(wa5.h.f(v1Var.f201750e.f380701a));
        sb6.append(", contentSize=");
        sb6.append(wa5.h.f(v1Var.f201751f));
        sb6.append(", preferredTileSize=");
        sb6.append(wa5.h.f(v1Var.f201752g));
        sb6.append(", maxSampleSize=");
        sb6.append(this.f201786e);
        sb6.append(", sortedTileGridMap=");
        sb6.append(q0.c(v1Var.f201765t));
        sb6.append(". '");
        sb6.append(v1Var.f201747b.a());
        sb6.append('\'');
        return sb6.toString();
    }
}
