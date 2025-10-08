package av0;

import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f9527d;

    /* renamed from: e, reason: collision with root package name */
    public final vu0.c f9528e;

    /* renamed from: f, reason: collision with root package name */
    public final Bitmap f9529f;

    /* renamed from: g, reason: collision with root package name */
    public final vu0.b f9530g;

    public c(String str, vu0.c cVar, Bitmap bitmap, vu0.b bVar, String str2) {
        this.f9527d = str;
        this.f9528e = cVar;
        this.f9529f = bitmap;
        this.f9530g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        vu0.c cVar;
        Bitmap bitmap;
        vu0.b bVar;
        WeakReference weakReference;
        ImageView imageView;
        String str = this.f9527d;
        if (x8.K0(str) || (cVar = this.f9528e) == null || (bitmap = this.f9529f) == null || bitmap.isRecycled() || (bVar = this.f9530g) == null) {
            m2.s("MicroMsg.imageloader.ImageShowTask", "[cpan] run something is null.", null);
            return;
        }
        bVar.getClass();
        if (!str.equals((String) bVar.f386189d.get(Integer.valueOf(cVar.f386192b)))) {
            m2.s("MicroMsg.imageloader.ImageShowTask", "[cpan] url is not equals view url.", null);
            return;
        }
        cVar.getClass();
        if (Looper.myLooper() == Looper.getMainLooper() && (weakReference = cVar.f386191a) != null && (imageView = (ImageView) weakReference.get()) != null) {
            imageView.setImageBitmap(bitmap);
        }
        bVar.b(cVar);
    }
}
