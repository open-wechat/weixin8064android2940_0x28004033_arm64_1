package com.tencent.mm.zoomimage.subsampling.internal;

import java.util.List;

/* loaded from: classes14.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f201653d;

    /* renamed from: e */
    public final /* synthetic */ List f201654e;

    /* renamed from: f */
    public final /* synthetic */ boolean f201655f;

    /* renamed from: g */
    public final /* synthetic */ int f201656g;

    /* renamed from: h */
    public final /* synthetic */ int f201657h;

    /* renamed from: i */
    public final /* synthetic */ v1 f201658i;

    /* renamed from: m */
    public final /* synthetic */ float f201659m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(String str, List list, boolean z16, int i16, int i17, v1 v1Var, float f16) {
        super(0);
        this.f201653d = str;
        this.f201654e = list;
        this.f201655f = z16;
        this.f201656g = i16;
        this.f201657h = i17;
        this.f201658i = v1Var;
        this.f201659m = f16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("TileManager. refreshTiles:");
        sb6.append(this.f201653d);
        sb6.append(". interrupted, foregroundTiles is null or size is 1. foregroundTilesSize=");
        List list = this.f201654e;
        sb6.append(list != null ? list.size() : 0);
        sb6.append(", sampleSizeChanged=");
        sb6.append(this.f201655f);
        sb6.append(", sampleSize=");
        sb6.append(this.f201656g);
        sb6.append(" -> ");
        sb6.append(this.f201657h);
        sb6.append(", imageSize=");
        v1 v1Var = this.f201658i;
        sb6.append(wa5.h.f(v1Var.f201750e.f380701a));
        sb6.append(", contentSize=");
        sb6.append(wa5.h.f(v1Var.f201751f));
        sb6.append(", scale=");
        sb6.append(wa5.b.c(this.f201659m, 4));
        sb6.append(", preferredTileSize=");
        sb6.append(wa5.h.f(v1Var.f201752g));
        sb6.append(", tileGridMap=");
        sb6.append(q0.c(v1Var.f201765t));
        sb6.append(". '");
        sb6.append(v1Var.f201747b.a());
        sb6.append('\'');
        return sb6.toString();
    }
}
