package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f201641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f201642e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f201643f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(int i16, String str, v1 v1Var) {
        super(0);
        this.f201641d = i16;
        this.f201642e = str;
        this.f201643f = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return "TileManager. refreshTiles:" + this.f201642e + ". interrupted, continuousTransformType is " + db5.s.f209884a.a(this.f201641d) + ". '" + this.f201643f.f201747b.a() + '\'';
    }
}
