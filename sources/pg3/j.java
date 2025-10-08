package pg3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.x7;
import yy0.w0;

/* loaded from: classes9.dex */
public class j extends BitmapDrawable implements s20.e {

    /* renamed from: d */
    public final String f327113d;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Resources resources, String str) {
        Bitmap bitmapA = x7.b() != null ? com.tencent.mm.sdk.platformtools.j.a(((o24.d) x7.b()).b(16, true), 2.0f) : null;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(bitmapA == null);
        m2.j("MicroMsg.UrlDrawable", "verify bmp is null ? %B", objArr);
        super(resources, bitmapA);
        this.f327113d = str;
        ((r20.e) ((s20.f) n0.c(s20.f.class))).aa(this);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (this.f327113d.equals(str)) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        s20.f fVar = (s20.f) n0.c(s20.f.class);
        i iVar = new i(this);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = w0.d(iVar);
        if (bitmapD == null || bitmapD.isRecycled()) {
            bitmapD = null;
        }
        Rect bounds = getBounds();
        if (bitmapD != null) {
            canvas.drawBitmap(bitmapD, (Rect) null, bounds, (Paint) null);
        }
    }
}
