package um1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f374322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f374323e;

    public y(z zVar, Bitmap bitmap) {
        this.f374323e = zVar;
        this.f374322d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        z zVar = this.f374323e;
        boolean z16 = zVar.f374326f;
        ImageView imageView = zVar.f374325e;
        Bitmap bitmap = this.f374322d;
        if (!z16) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2;
        Bitmap bitmap2 = null;
        if (bitmap.isRecycled()) {
            m2.e("MicroMsg.CardUtil", "getRoundedCornerBitmap in bitmap is null", null);
        } else {
            Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888, false);
            if (bitmapK != null) {
                Canvas canvas = new Canvas(bitmapK);
                Paint paint = new Paint();
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                RectF rectF = new RectF(rect);
                paint.setAntiAlias(true);
                paint.setDither(true);
                paint.setFilterBitmap(true);
                canvas.drawARGB(0, 0, 0, 0);
                paint.setColor(-4144960);
                canvas.drawRoundRect(rectF, fMin, fMin, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmap, rect, rect, paint);
                m2.j("MicroMsg.CardUtil", "bitmap recycle %s", bitmap.toString());
                bitmap.recycle();
                bitmap2 = bitmapK;
            }
        }
        imageView.setImageBitmap(bitmap2);
    }
}
