package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class xi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f105219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(ImageView imageView) {
        super(1);
        this.f105219d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f105219d.setImageBitmap((Bitmap) obj);
        return oh5.f0.f319900a;
    }
}
