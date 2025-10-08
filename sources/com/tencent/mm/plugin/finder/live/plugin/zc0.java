package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class zc0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f109265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f109266e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc0(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f109265d = imageView;
        this.f109266e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f109265d;
        if (imageView instanceof WeImageView) {
            ((WeImageView) imageView).setIconColor(0);
        }
        imageView.setColorFilter(0);
        imageView.setImageBitmap(this.f109266e);
        return oh5.f0.f319900a;
    }
}
