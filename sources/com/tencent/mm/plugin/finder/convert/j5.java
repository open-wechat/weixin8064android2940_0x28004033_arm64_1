package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f98064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(ImageView imageView) {
        super(0);
        this.f98064d = imageView;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
        Bitmap bitmapLoadBitmap = com.tencent.mm.pluginsdk.ui.u.c().loadBitmap(nt0.w1.s());
        int i16 = j42.a1.f276603a;
        Bitmap bitmapS = null;
        if (bitmapLoadBitmap != null) {
            Bitmap bitmapN = com.tencent.mm.sdk.platformtools.x.N(bitmapLoadBitmap, bitmapLoadBitmap.getHeight() / 5, bitmapLoadBitmap.getWidth() / 5, true, false);
            kotlin.jvm.internal.o.f(bitmapN, "extractThumbNail(...)");
            new Canvas(bitmapN).drawColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_2));
            int i17 = (int) 100.0f;
            try {
                bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapN, i17);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderExt", "setBlurBitmap error:" + th6.getMessage(), null);
                bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapN, i17);
            }
            bitmapN.recycle();
        }
        if (bitmapS != null) {
            ah0.v.V(new i5(this.f98064d, bitmapS));
        }
        return oh5.f0.f319900a;
    }
}
