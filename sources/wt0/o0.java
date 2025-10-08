package wt0;

import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class o0 implements r {

    /* renamed from: d, reason: collision with root package name */
    public final int f417037d;

    /* renamed from: e, reason: collision with root package name */
    public final int f417038e;

    public o0(int i16, int i17) {
        this.f417037d = i16;
        this.f417038e = i17;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = this.f417037d;
        int i17 = this.f417038e;
        if (width == height) {
            float width2 = i16;
            if (i17 > 0 && i16 > 0) {
                width2 = (i16 * bitmap.getWidth()) / i17;
            }
            Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, width2);
            kotlin.jvm.internal.o.f(bitmapO0, "getRoundedCornerBitmap(...)");
            return bitmapO0;
        }
        int iMin = (int) Math.min(bitmap.getWidth(), bitmap.getHeight());
        if (iMin <= 0) {
            iMin = (int) Math.max(bitmap.getWidth(), bitmap.getHeight());
        }
        Bitmap bitmapF0 = com.tencent.mm.sdk.platformtools.x.f0(bitmap, iMin, iMin, true);
        kotlin.jvm.internal.o.f(bitmapF0, "getCenterCropBitmap(...)");
        float width3 = i16;
        if (i17 > 0 && i16 > 0) {
            width3 = (i16 * bitmapF0.getWidth()) / i17;
        }
        Bitmap bitmapO02 = com.tencent.mm.sdk.platformtools.x.o0(bitmapF0, false, width3);
        kotlin.jvm.internal.o.f(bitmapO02, "getRoundedCornerBitmap(...)");
        return bitmapO02;
    }

    @Override // wt0.i0
    public String key() {
        return "RoundedCornerIcon_" + this.f417037d;
    }
}
