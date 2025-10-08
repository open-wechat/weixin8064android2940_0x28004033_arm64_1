package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class bh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f123881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f123882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(Bitmap bitmap, ImageView imageView) {
        super(0);
        this.f123881d = bitmap;
        this.f123882e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f123882e;
        Bitmap bitmap = this.f123881d;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("FinderQuickShareShopWindowDialog", "load url get null", null);
        }
        return oh5.f0.f319900a;
    }
}
