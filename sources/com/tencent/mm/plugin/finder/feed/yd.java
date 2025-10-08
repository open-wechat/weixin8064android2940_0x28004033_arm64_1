package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class yd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f105279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f105280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ze f105281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f105282g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(Bitmap bitmap, int i16, ze zeVar, ImageView imageView) {
        super(0);
        this.f105279d = bitmap;
        this.f105280e = i16;
        this.f105281f = zeVar;
        this.f105282g = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f105279d;
        int height = bitmap.getHeight();
        ImageView imageView = this.f105282g;
        ze zeVar = this.f105281f;
        if (height != 0 && bitmap.getWidth() != 0) {
            float f16 = ze.f105389u1;
            zeVar.getClass();
            if (this.f105280e == 0) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                layoutParams.height = is4.a.b(zeVar.getContext(), 20);
                layoutParams.width = (int) (bitmap.getWidth() * (is4.a.b(zeVar.getContext(), 20) / bitmap.getHeight()));
                imageView.setLayoutParams(layoutParams);
            }
        }
        zeVar.f105418y0.add(new oh5.l(imageView, bitmap));
        zeVar.Q3();
        return oh5.f0.f319900a;
    }
}
