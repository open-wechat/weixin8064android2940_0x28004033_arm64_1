package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f111304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f111305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f111306f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(Bitmap bitmap, ImageView imageView, String str) {
        super(0);
        this.f111304d = bitmap;
        this.f111305e = imageView;
        this.f111306f = str;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f111304d;
        if (bitmap != null) {
            this.f111305e.setImageBitmap(bitmap);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterRecommendProductWidget", this.f111306f + " resource is null", null);
        }
        return oh5.f0.f319900a;
    }
}
