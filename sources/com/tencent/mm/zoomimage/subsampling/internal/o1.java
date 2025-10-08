package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f201670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wa5.e f201671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa5.e f201672f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1 f201673g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wa5.e f201674h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(String str, wa5.e eVar, wa5.e eVar2, v1 v1Var, wa5.e eVar3) {
        super(0);
        this.f201670d = str;
        this.f201671e = eVar;
        this.f201672f = eVar2;
        this.f201673g = v1Var;
        this.f201674h = eVar3;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("TileManager. refreshTiles:");
        sb6.append(this.f201670d);
        sb6.append(". interrupted, imageLoadRect is empty. imageLoadRect=");
        sb6.append(wa5.f.b(this.f201671e));
        sb6.append(" -> ");
        sb6.append(wa5.f.b(this.f201672f));
        sb6.append(", imageSize=");
        v1 v1Var = this.f201673g;
        sb6.append(wa5.h.f(v1Var.f201750e.f380701a));
        sb6.append(", contentSize=");
        sb6.append(wa5.h.f(v1Var.f201751f));
        sb6.append(", preferredTileSize=");
        sb6.append(wa5.h.f(v1Var.f201752g));
        sb6.append(", contentVisibleRect=");
        sb6.append(wa5.f.b(this.f201674h));
        sb6.append(", '");
        sb6.append(v1Var.f201747b.a());
        sb6.append('\'');
        return sb6.toString();
    }
}
