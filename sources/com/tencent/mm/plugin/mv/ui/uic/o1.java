package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f142523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(ImageView imageView) {
        super(1);
        this.f142523d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f142523d.setImageBitmap((Bitmap) obj);
        return oh5.f0.f319900a;
    }
}
