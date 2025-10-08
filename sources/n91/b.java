package n91;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.x;
import java.lang.reflect.InvocationTargetException;
import wt0.r;

/* loaded from: classes3.dex */
public class b implements r {

    /* renamed from: d, reason: collision with root package name */
    public final int f309444d;

    /* renamed from: e, reason: collision with root package name */
    public final int f309445e;

    /* renamed from: f, reason: collision with root package name */
    public final int f309446f;

    /* renamed from: g, reason: collision with root package name */
    public final int f309447g;

    public b(int i16, int i17, int i18, int i19) {
        nh5.a.c(null, i18 == 0);
        nh5.a.c(null, i19 == 0);
        this.f309444d = i16;
        this.f309445e = i17;
        this.f309446f = i18;
        this.f309447g = i19;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap == null || bitmap.isRecycled()) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = this.f309444d;
        int i17 = i16 < 0 ? 0 : i16 > width ? width : i16;
        int i18 = this.f309445e;
        int i19 = i18 < 0 ? 0 : i18 > height ? height : i18;
        int i26 = (this.f309446f + i16) - i17;
        int i27 = (this.f309447g + i18) - i19;
        if (i17 + i26 > width) {
            i26 = width - i17;
        }
        if (i19 + i27 > height) {
            i27 = height - i19;
        }
        if (i26 <= 0 || i27 <= 0) {
            return x.k(1, 1, Bitmap.Config.ARGB_8888, false);
        }
        Bitmap bitmapK = x.k(i26, i27, Bitmap.Config.ARGB_8888, false);
        new Canvas(bitmapK).drawBitmap(bitmap, new Rect(i17, i19, i17 + i26, i19 + i27), new Rect(0, 0, i26, i27), (Paint) null);
        return bitmapK;
    }

    @Override // wt0.i0
    public String key() {
        return String.format("Transformation_x%s_y%s_w%s_h%s", Integer.valueOf(this.f309444d), Integer.valueOf(this.f309445e), Integer.valueOf(this.f309446f), Integer.valueOf(this.f309447g));
    }
}
