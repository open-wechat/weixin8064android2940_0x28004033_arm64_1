package o6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Size;
import kotlin.jvm.internal.o;
import pl5.i0;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final l6.a f316768a;

    public h(l6.a bitmapPool) {
        o.g(bitmapPool, "bitmapPool");
        this.f316768a = bitmapPool;
    }

    public final Bitmap a(Drawable drawable, Bitmap.Config config, Size size, w6.g scale, boolean z16) {
        Bitmap bitmap;
        Bitmap bitmap2;
        o.g(drawable, "drawable");
        o.g(config, "config");
        o.g(size, "size");
        o.g(scale, "scale");
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap3 = ((BitmapDrawable) drawable).getBitmap();
            o.f(bitmap3, "bitmap");
            boolean z17 = true;
            if (bitmap3.getConfig() == (z6.a.b(config) ? Bitmap.Config.ARGB_8888 : config)) {
                if (!z16 && !(size instanceof OriginalSize) && !o.b(size, f.b(bitmap3.getWidth(), bitmap3.getHeight(), size, scale))) {
                    z17 = false;
                }
                if (z17) {
                    return bitmap3;
                }
            }
        }
        Drawable drawableMutate = drawable.mutate();
        o.f(drawableMutate, "drawable.mutate()");
        i0 i0Var = z6.d.f442014a;
        boolean z18 = drawableMutate instanceof BitmapDrawable;
        Integer numValueOf = null;
        BitmapDrawable bitmapDrawable = z18 ? (BitmapDrawable) drawableMutate : null;
        Integer numValueOf2 = (bitmapDrawable == null || (bitmap2 = bitmapDrawable.getBitmap()) == null) ? null : Integer.valueOf(bitmap2.getWidth());
        int intrinsicWidth = numValueOf2 == null ? drawableMutate.getIntrinsicWidth() : numValueOf2.intValue();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 512;
        }
        BitmapDrawable bitmapDrawable2 = z18 ? (BitmapDrawable) drawableMutate : null;
        if (bitmapDrawable2 != null && (bitmap = bitmapDrawable2.getBitmap()) != null) {
            numValueOf = Integer.valueOf(bitmap.getHeight());
        }
        int intrinsicHeight = numValueOf == null ? drawableMutate.getIntrinsicHeight() : numValueOf.intValue();
        PixelSize pixelSizeB = f.b(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 512, size, scale);
        if (z6.a.b(config)) {
            config = Bitmap.Config.ARGB_8888;
        }
        l6.a aVar = this.f316768a;
        int i16 = pixelSizeB.f25614d;
        int i17 = pixelSizeB.f25615e;
        Bitmap bitmapD = aVar.d(i16, i17, config);
        Rect bounds = drawableMutate.getBounds();
        o.f(bounds, "bounds");
        int i18 = bounds.left;
        int i19 = bounds.top;
        int i26 = bounds.right;
        int i27 = bounds.bottom;
        drawableMutate.setBounds(0, 0, i16, i17);
        drawableMutate.draw(new Canvas(bitmapD));
        drawableMutate.setBounds(i18, i19, i26, i27);
        return bitmapD;
    }
}
