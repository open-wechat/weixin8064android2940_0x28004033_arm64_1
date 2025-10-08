package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.PointF;

/* loaded from: classes3.dex */
public final class ru implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ av f108167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f108168b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f108169c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f108170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PointF f108171e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointF f108172f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f108173g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PointF f108174h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PointF f108175i;

    public ru(av avVar, String str, int i16, int i17, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        this.f108167a = avVar;
        this.f108168b = str;
        this.f108169c = i16;
        this.f108170d = i17;
        this.f108171e = pointF;
        this.f108172f = pointF2;
        this.f108173g = pointF3;
        this.f108174h = pointF4;
        this.f108175i = pointF5;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new qu((Bitmap) obj, this.f108167a, this.f108168b, this.f108169c, this.f108170d, this.f108171e, this.f108172f, this.f108173g, this.f108174h, this.f108175i));
    }
}
