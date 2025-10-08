package s54;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u1;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import rd5.t0;

/* loaded from: classes7.dex */
public abstract class w {
    public static final void a(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ((t0) t0.f344539d).g(new v(callback));
    }

    public static final Bitmap b(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapG = x.G(str);
        if (bitmapG != null) {
            int width = bitmapG.getWidth();
            int height = bitmapG.getHeight();
            boolean z16 = l1.f182313a;
            int i16 = u1.f182526a.f182551a;
            if (width > i16) {
                bitmapG = x.f0(bitmapG, i16, bitmapG.getHeight(), true);
            } else if (height > i16) {
                bitmapG = x.f0(bitmapG, bitmapG.getWidth(), i16, true);
            }
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        return iA == 0 ? bitmapG : x.v0(bitmapG, iA, 1.0f, 1.0f);
    }

    public static final void c(Bitmap bitmap, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (bitmap == null) {
            return;
        }
        try {
            x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, path, false);
        } catch (IOException e16) {
            m2.e("MicroMsg.TextStatus.StatusImgHandler", "save bitmap to image path:" + path + ", failed: " + e16, null);
        }
    }
}
