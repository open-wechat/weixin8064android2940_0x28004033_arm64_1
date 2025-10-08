package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class dh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f124052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f124053e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh(Bitmap bitmap, ImageView imageView) {
        super(0);
        this.f124052d = bitmap;
        this.f124053e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f124053e;
        Bitmap bitmap = this.f124052d;
        if (bitmap != null) {
            imageView.setVisibility(0);
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("FinderQuickShareShopWindowDialog", "load url get null", null);
        }
        return oh5.f0.f319900a;
    }
}
