package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f201611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f201612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f201613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(String str, int i16, v1 v1Var) {
        super(0);
        this.f201611d = str;
        this.f201612e = i16;
        this.f201613f = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return "TileManager. refreshTiles:" + this.f201611d + ". interrupted, rotation is not a multiple of 90: " + this.f201612e + ". '" + this.f201613f.f201747b.a() + '\'';
    }
}
