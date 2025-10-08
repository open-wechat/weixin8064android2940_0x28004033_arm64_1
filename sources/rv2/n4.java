package rv2;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.widget.ImageView;
import java.lang.ref.SoftReference;

/* loaded from: classes6.dex */
public class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SoftReference f349914e;

    public n4(String str, SoftReference softReference) {
        this.f349913d = str;
        this.f349914e = softReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        SoftReference softReference;
        ImageView imageView;
        mn0.h hVar = (mn0.h) o4.f349921a;
        String str = this.f349913d;
        Bitmap bitmapExtractThumbnail = (Bitmap) hVar.i(str);
        if (bitmapExtractThumbnail == null || bitmapExtractThumbnail.isRecycled()) {
            Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 2);
            if (bitmapCreateVideoThumbnail == null || bitmapCreateVideoThumbnail.isRecycled()) {
                bitmapExtractThumbnail = null;
            } else {
                bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmapCreateVideoThumbnail, 537, 402, 2);
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(((Bitmap) hVar.put(str, bitmapExtractThumbnail)) == null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SimpleVideoAnalyzer", "createVideoThumbail, too big size = %b", objArr);
            }
        }
        if (bitmapExtractThumbnail == null || bitmapExtractThumbnail.isRecycled() || (softReference = this.f349914e) == null || (imageView = (ImageView) softReference.get()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new m4(this, imageView, bitmapExtractThumbnail));
    }
}
