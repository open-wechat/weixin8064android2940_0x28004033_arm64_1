package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f124222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(1);
        this.f124222d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = this.f124222d.f124280f;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
