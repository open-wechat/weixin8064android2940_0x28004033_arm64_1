package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f142982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f142983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(String str, MMRoundCornerImageView mMRoundCornerImageView) {
        super(2);
        this.f142982d = str;
        this.f142983e = mMRoundCornerImageView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        mj0.n vieweWakHolder = (mj0.n) obj;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g(vieweWakHolder, "vieweWakHolder");
        StringBuilder sb6 = new StringBuilder("loadBitmap finished:");
        sb6.append(bitmap);
        sb6.append(", size:[");
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb6.append(',');
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null);
        sb6.append("], url:");
        sb6.append(this.f142982d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", sb6.toString(), null);
        if (bitmap != null) {
            this.f142983e.setImageBitmap(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
