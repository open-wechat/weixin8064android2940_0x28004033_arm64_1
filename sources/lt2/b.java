package lt2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final Bitmap a(InputStream inputStream, int i16, int i17, boolean z16, boolean z17, boolean z18) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        float fMin;
        int i18 = i16;
        int i19 = i17;
        o.g(inputStream, "inputStream");
        m2.j("MediaTailor", "[decodeBitmap] limit[" + i18 + ':' + i19 + "] isRotate=" + z16 + " isClose=" + z17 + " isSizeStrict=" + z18 + " decode bitmap start", null);
        if (i18 > i19) {
            i19 = i18;
            i18 = i19;
        }
        BitmapFactory.Options optionsI0 = x.i0(inputStream, false);
        int i26 = optionsI0.outWidth;
        int i27 = optionsI0.outHeight;
        if (i26 <= i27) {
            float f16 = (i18 * 1.0f) / i26;
            float f17 = (i19 * 1.0f) / i27;
            if (f16 > f17) {
                f16 = f17;
            }
            fMin = Math.min(1.0f, f16);
        } else {
            float f18 = (i18 * 1.0f) / i27;
            float f19 = (i19 * 1.0f) / i26;
            if (f18 > f19) {
                f18 = f19;
            }
            fMin = Math.min(1.0f, f18);
        }
        inputStream.reset();
        Bitmap bitmapL = x.L(inputStream, 0.0f, (int) (optionsI0.outWidth * fMin), (int) (optionsI0.outHeight * fMin), z18);
        if (z16) {
            inputStream.reset();
            int orientationInDegree = Exif.fromStream(inputStream).getOrientationInDegree();
            m2.j("MediaTailor", "read exif rotate degree %d", Integer.valueOf(orientationInDegree));
            bitmapL = x.s0(bitmapL, orientationInDegree * 1.0f);
        }
        if (z17) {
            inputStream.close();
        }
        StringBuilder sb6 = new StringBuilder("[decodeBitmap] [");
        sb6.append(optionsI0.outWidth);
        sb6.append(':');
        sb6.append(optionsI0.outHeight);
        sb6.append("]->[");
        sb6.append(bitmapL != null ? Integer.valueOf(bitmapL.getWidth()) : null);
        sb6.append(':');
        sb6.append(bitmapL != null ? Integer.valueOf(bitmapL.getHeight()) : null);
        sb6.append("] scale=");
        sb6.append(fMin);
        sb6.append(" limit[");
        sb6.append(i18);
        sb6.append(':');
        sb6.append(i19);
        sb6.append("] decode bitmap done!");
        m2.j("MediaTailor", sb6.toString(), null);
        if (bitmapL == null) {
            bitmapL = x.k(1, 1, Bitmap.Config.ARGB_8888, false);
            StringBuilder sb7 = new StringBuilder("bitmap is null. ");
            boolean z19 = x8.f182599a;
            sb7.append(new c4());
            m2.e("MediaTailor", sb7.toString(), null);
        }
        o.d(bitmapL);
        return bitmapL;
    }
}
