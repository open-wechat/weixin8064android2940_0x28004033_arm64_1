package nn3;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import com.tencent.mm.vfs.w6;
import kotlinx.coroutines.h2;

/* loaded from: classes10.dex */
public class p implements a0 {
    @Override // nn3.a0
    public void a(xm3.o request, z zVar) {
        kotlin.jvm.internal.o.g(request, "request");
        s sVar = new s(request.f425340a, 3);
        String imagePath = request.f425344e;
        kotlin.jvm.internal.o.f(imagePath, "imagePath");
        sVar.f312886b = imagePath;
        String str = request.f425344e;
        Point point = null;
        if (!(str == null || str.length() == 0) && w6.k(str)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.d(str, options);
            point = new Point(options.outWidth, options.outHeight);
        }
        sVar.f312887c = point;
        sVar.f312890f = 1;
        sVar.f312891g = true;
        b(request, sVar, new o(zVar));
    }

    public final void b(xm3.o request, s checkImageRequest, r callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(checkImageRequest, "checkImageRequest");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(h2.f293122d, null, null, new n(request, checkImageRequest, callback, null), 3, null);
    }

    @Override // nn3.a0
    public String name() {
        return "MicroMsg.AiScanDefaultImageCDNStrategy";
    }
}
