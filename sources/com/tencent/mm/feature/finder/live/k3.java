package com.tencent.mm.feature.finder.live;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f62939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f62940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f62941f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(ImageView imageView, Bitmap bitmap, di5.l lVar) {
        super(0);
        this.f62939d = imageView;
        this.f62940e = bitmap;
        this.f62941f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f62939d;
        int i16 = imageView.getLayoutParams().height;
        Bitmap bitmap = this.f62940e;
        if (i16 > 0) {
            imageView.getLayoutParams().width = (int) Math.ceil((imageView.getLayoutParams().height * bitmap.getWidth()) / bitmap.getHeight());
        }
        imageView.setImageBitmap(bitmap);
        imageView.setVisibility(0);
        di5.l lVar = this.f62941f;
        if (lVar != null) {
            lVar.invoke(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
