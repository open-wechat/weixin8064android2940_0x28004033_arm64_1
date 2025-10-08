package com.tencent.mm.zoomimage.subsampling.internal;

import android.graphics.Bitmap;

/* loaded from: classes14.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f201587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va5.m f201588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f201589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Bitmap bitmap, va5.m mVar, v1 v1Var) {
        super(0);
        this.f201587d = bitmap;
        this.f201588e = mVar;
        this.f201589f = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return "TileManager. loadTile. canceled. bitmap=" + this.f201587d + ", " + this.f201588e + ". '" + this.f201589f.f201747b.a() + '\'';
    }
}
