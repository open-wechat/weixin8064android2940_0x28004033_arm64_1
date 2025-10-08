package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImagePreviewUI f122237d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(FinderImagePreviewUI finderImagePreviewUI) {
        super(2);
        this.f122237d = finderImagePreviewUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        mj0.n imageView = (mj0.n) obj;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g(imageView, "imageView");
        if (bitmap != null) {
            this.f122237d.D = bitmap;
            com.tencent.mm.sdk.platformtools.x3.h(new w6(imageView, bitmap));
        }
        return oh5.f0.f319900a;
    }
}
