package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class qu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ av f108016e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f108017f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f108018g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f108019h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PointF f108020i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ PointF f108021m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ PointF f108022n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ PointF f108023o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ PointF f108024p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu(Bitmap bitmap, av avVar, String str, int i16, int i17, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        super(0);
        this.f108015d = bitmap;
        this.f108016e = avVar;
        this.f108017f = str;
        this.f108018g = i16;
        this.f108019h = i17;
        this.f108020i = pointF;
        this.f108021m = pointF2;
        this.f108022n = pointF3;
        this.f108023o = pointF4;
        this.f108024p = pointF5;
    }

    @Override // di5.a
    public Object invoke() {
        av avVar = this.f108016e;
        Bitmap bitmap = this.f108015d;
        if (bitmap != null) {
            ImageView imageView = new ImageView(avVar.f3734d.getContext());
            imageView.setImageBitmap(bitmap);
            int i16 = avVar.H;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i16, i16);
            marginLayoutParams.setMarginStart(this.f108018g);
            marginLayoutParams.topMargin = this.f108019h;
            imageView.setLayoutParams(marginLayoutParams);
            avVar.v1().addView(imageView);
            imageView.setAlpha(0.0f);
            imageView.post(new pu(imageView, this.f108016e, this.f108020i, this.f108021m, this.f108022n, this.f108023o, this.f108024p));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(avVar.f106017p, "loadOthersAvatar fail: " + this.f108017f, null);
        }
        return oh5.f0.f319900a;
    }
}
