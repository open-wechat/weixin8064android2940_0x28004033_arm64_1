package oe2;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifeEnableMMImageShowWxamMark;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class r3 extends lj0.c {
    @Override // jj0.i
    public rj0.g a(mj0.n targetView, fj0.h reaper, tj0.f input) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16;
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        kotlin.jvm.internal.o.g(input, "input");
        ah0.c cVar = new ah0.c("ProfileDrawerCoverBitmapProducer");
        InputStream inputStreamB = input.b();
        Bitmap bitmapCreateBitmap = null;
        if (inputStreamB != null) {
            ij0.i iVar = reaper.f229626b;
            int i17 = iVar.f270489e;
            int i18 = iVar.f270490f;
            ((x10.y) ((y10.q0) bv4.n0.c(y10.q0.class))).getClass();
            Bitmap bitmapA = lt2.h.f300424e.a(inputStreamB, i17, i18, true, false, true);
            Object objA = targetView.a();
            View view = objA instanceof View ? (View) objA : null;
            Object tag = view != null ? view.getTag(R.id.fvw) : null;
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            int iIntValue = num != null ? num.intValue() : 0;
            Object objA2 = targetView.a();
            View view2 = objA2 instanceof View ? (View) objA2 : null;
            Object tag2 = view2 != null ? view2.getTag(R.id.fvx) : null;
            String str = tag2 instanceof String ? (String) tag2 : null;
            if (str == null) {
                str = "";
            }
            oh5.l lVarB = 1 == iIntValue ? bitmapA.getWidth() == bitmapA.getHeight() ? new oh5.l(Float.valueOf((bitmapA.getWidth() * 3.0f) / 4), Float.valueOf(bitmapA.getWidth())) : bitmapA.getWidth() > bitmapA.getHeight() ? b(bitmapA) : ((float) bitmapA.getHeight()) >= (((float) bitmapA.getWidth()) * 4.0f) / ((float) 3) ? d(bitmapA) : c(bitmapA) : ((2 != iIntValue || bitmapA.getWidth() < bitmapA.getHeight()) && bitmapA.getWidth() <= bitmapA.getHeight()) ? ((float) bitmapA.getHeight()) > (((float) bitmapA.getWidth()) * 4.0f) / ((float) 3) ? d(bitmapA) : c(bitmapA) : b(bitmapA);
            float fFloatValue = ((Number) lVarB.f319907d).floatValue();
            float fFloatValue2 = ((Number) lVarB.f319908e).floatValue();
            float f16 = 2;
            float width = (bitmapA.getWidth() - fFloatValue) / f16;
            if (width < 0.0f) {
                width = 0.0f;
            }
            float height = (bitmapA.getHeight() - fFloatValue2) / f16;
            float f17 = height >= 0.0f ? height : 0.0f;
            ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).getClass();
            boolean z16 = kotlin.jvm.internal.o.b(v55.c1.f378898a.c(new RepairerConfigNewLifeEnableMMImageShowWxamMark()), 1) && com.tencent.mm.sdk.platformtools.y1.h(ai5.a.c(inputStreamB));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Loader.InputStreamBitmapProducer", "feedId:" + str + " cardShowStyle:" + iIntValue + " targetWidth:" + fFloatValue + " targetHeight:" + fFloatValue2 + " x:" + width + " y:" + f17 + " showWxamMark:" + z16, null);
            Bitmap bitmapA2 = com.tencent.mm.sdk.platformtools.x.A(bitmapA, (int) width, (int) f17, (int) fFloatValue, (int) fFloatValue2, true);
            if (!z16) {
                bitmapCreateBitmap = bitmapA2;
            } else if (bitmapA2 != null) {
                int[] iArr = new int[bitmapA2.getWidth() * bitmapA2.getHeight()];
                int width2 = bitmapA2.getWidth();
                int height2 = bitmapA2.getHeight();
                if (width2 < height2) {
                    width2 = height2;
                }
                if (100 <= width2) {
                    width2 = 100;
                }
                int height3 = bitmapA2.getHeight();
                int i19 = 0;
                for (int i26 = 0; i26 < height3; i26++) {
                    int width3 = bitmapA2.getWidth();
                    for (int i27 = 0; i27 < width3; i27++) {
                        int pixel = bitmapA2.getPixel(i27, i26);
                        int iRed = Color.red(pixel);
                        int iGreen = Color.green(pixel);
                        int iBlue = Color.blue(pixel);
                        int iAlpha = Color.alpha(pixel);
                        if (i26 >= width2 || i27 >= width2) {
                            i16 = iBlue;
                        } else {
                            iRed = 255;
                            i16 = 0;
                            iGreen = 0;
                        }
                        iArr[i19] = Color.argb(iAlpha, iRed, iGreen, i16);
                        i19++;
                    }
                }
                int width4 = bitmapA2.getWidth();
                int height4 = bitmapA2.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height4));
                arrayList.add(Integer.valueOf(width4));
                arrayList.add(iArr);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/loader/FinderProfileDrawerCoverBitmapProducer", "changeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((int[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), (Bitmap.Config) arrayList.get(3));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/loader/FinderProfileDrawerCoverBitmapProducer", "changeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            }
        }
        cVar.a();
        return new rj0.g(bitmapCreateBitmap);
    }

    public final oh5.l b(Bitmap bitmap) {
        return new oh5.l(Float.valueOf(bitmap.getHeight()), Float.valueOf(bitmap.getHeight()));
    }

    public final oh5.l c(Bitmap bitmap) {
        return new oh5.l(Float.valueOf((bitmap.getHeight() * 3.0f) / 4), Float.valueOf(bitmap.getHeight()));
    }

    public final oh5.l d(Bitmap bitmap) {
        return new oh5.l(Float.valueOf(bitmap.getWidth()), Float.valueOf((bitmap.getWidth() * 4.0f) / 3));
    }
}
