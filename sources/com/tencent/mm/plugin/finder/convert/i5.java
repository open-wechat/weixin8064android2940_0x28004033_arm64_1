package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f97988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f97989e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f97988d = imageView;
        this.f97989e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f97988d.setImageBitmap(this.f97989e);
        return oh5.f0.f319900a;
    }
}
