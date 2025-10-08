package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f201693d;

    /* renamed from: e */
    public final /* synthetic */ v1 f201694e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(String str, v1 v1Var) {
        super(0);
        this.f201693d = str;
        this.f201694e = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return "TileManager. updateTileSnapshotList:" + this.f201693d + ". skipped, notifyTileSnapshotListJob is running. '" + this.f201694e.f201747b.a() + '\'';
    }
}
