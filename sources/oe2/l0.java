package oe2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.renderscript.RSInvalidStateException;

/* loaded from: classes8.dex */
public final class l0 extends nj0.d {

    /* renamed from: d, reason: collision with root package name */
    public final float f318989d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f318990e;

    public l0(float f16, Integer num) {
        this.f318989d = f16;
        this.f318990e = num;
    }

    @Override // jj0.k
    public rj0.g a(mj0.n targetView, fj0.h reaper, rj0.g input) {
        Bitmap bitmapN;
        yw4.k kVar;
        StringBuilder sb6;
        yw4.k kVar2;
        int iIntValue;
        float f16 = this.f318989d;
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        kotlin.jvm.internal.o.g(input, "input");
        StringBuilder sb7 = new StringBuilder("asResource imageView: ");
        sb7.append(targetView.b());
        sb7.append(" originBitmap: ");
        Object obj = input.f346459a;
        sb7.append(obj);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBlurBitmapProducer", sb7.toString(), null);
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null || (bitmapN = com.tencent.mm.sdk.platformtools.x.N(bitmap, bitmap.getHeight() / 5, bitmap.getWidth() / 5, true, true)) == null) {
            return input;
        }
        Canvas canvas = new Canvas(bitmapN);
        Integer num = this.f318990e;
        if (num != null && (iIntValue = num.intValue()) != -1) {
            canvas.drawColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(iIntValue));
        }
        try {
            if (f16 > 25.0f) {
                bitmapN = com.tencent.mm.sdk.platformtools.x.S(bitmapN, (int) f16);
                kVar2 = null;
            } else {
                kVar2 = new yw4.k(com.tencent.mm.sdk.platformtools.a3.f181960a);
                try {
                    kVar2.b(bitmapN, f16);
                } catch (Throwable th6) {
                    kVar = kVar2;
                    th = th6;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderBlurBitmapProducer", "setBlurBitmap error:" + th.getMessage(), null);
                        bitmapN = com.tencent.mm.sdk.platformtools.x.S(bitmapN, (int) f16);
                        if (kVar != null) {
                            try {
                                kVar.destroy();
                            } catch (RSInvalidStateException e16) {
                                e = e16;
                                sb6 = new StringBuilder("RSInvalidStateException ");
                                sb6.append(e.getMessage());
                                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderBlurBitmapProducer", sb6.toString(), null);
                                return new rj0.g(bitmapN);
                            }
                        }
                        return new rj0.g(bitmapN);
                    } catch (Throwable th7) {
                        if (kVar != null) {
                            try {
                                kVar.destroy();
                            } catch (RSInvalidStateException e17) {
                                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderBlurBitmapProducer", "RSInvalidStateException " + e17.getMessage(), null);
                            }
                        }
                        throw th7;
                    }
                }
            }
            if (kVar2 != null) {
                try {
                    kVar2.destroy();
                } catch (RSInvalidStateException e18) {
                    e = e18;
                    sb6 = new StringBuilder("RSInvalidStateException ");
                    sb6.append(e.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderBlurBitmapProducer", sb6.toString(), null);
                    return new rj0.g(bitmapN);
                }
            }
        } catch (Throwable th8) {
            th = th8;
            kVar = null;
        }
        return new rj0.g(bitmapN);
    }

    @Override // jj0.k
    public String b(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return source;
    }
}
