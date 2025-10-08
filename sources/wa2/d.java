package wa2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class d implements oj0.g {

    /* renamed from: a */
    public final /* synthetic */ i f390120a;

    public d(i iVar) {
        this.f390120a = iVar;
    }

    public boolean a(sj0.a aVar, rj0.g gVar) {
        Bitmap bitmap = gVar != null ? (Bitmap) gVar.f346459a : null;
        if (!(bitmap instanceof Bitmap)) {
            bitmap = null;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return true;
        }
        int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        m2.j(this.f390120a.getTAG(), "checkLocalFileValid url: " + aVar + " middlePixel: " + pixel + " hasAlpha: " + bitmap.hasAlpha() + " bitmapSize: " + bitmap.getByteCount(), null);
        return (pixel == 0 || bitmap.hasAlpha()) ? false : true;
    }
}
