package qv3;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public abstract class i {
    public static Bitmap a(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("createColorBitmap", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        if (i16 == 0 || i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("createColorBitmap", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
            return null;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/gllib/Utils", "createColorBitmap", "(IIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ad/widget/gllib/Utils", "createColorBitmap", "(IIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        bitmapCreateBitmap.eraseColor(i18);
        if (i19 == 0) {
            SnsMethodCalculate.markEndTimeMs("createColorBitmap", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
            return bitmapCreateBitmap;
        }
        Bitmap bitmapO0 = x.o0(bitmapCreateBitmap, true, i19);
        SnsMethodCalculate.markEndTimeMs("createColorBitmap", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        return bitmapO0;
    }

    public static int b(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("initTexture", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        if (bitmap == null) {
            m2.j("Utils", "initTexture, bmp==null", null);
            SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
            return 0;
        }
        m2.j("Utils", "initTexture, bmp.w=" + bitmap.getWidth() + ", bmp.h=" + bitmap.getHeight(), null);
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i16 = iArr[0];
            if (i16 == 0) {
                SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
                return 0;
            }
            GLES20.glBindTexture(3553, i16);
            GLES20.glTexParameterf(3553, 10241, 9728.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9728.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
            return i16;
        } catch (Throwable th6) {
            m2.e("Utils", "initTexture exp:" + Log.getStackTraceString(th6), null);
            SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
            return 0;
        }
    }
}
