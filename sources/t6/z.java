package t6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import coil.target.ImageViewTarget;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class z {

    /* renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config[] f361745b;

    /* renamed from: a, reason: collision with root package name */
    public final g f361746a;

    static {
        f361745b = Build.VERSION.SDK_INT >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
    }

    public z(z6.k kVar) {
        int i16 = Build.VERSION.SDK_INT;
        this.f361746a = (i16 < 26 || f.f361687a) ? new h(false) : (i16 == 26 || i16 == 27) ? m.f361703a : new h(true);
    }

    public final v6.f a(v6.j request, Throwable throwable) {
        Drawable drawableC;
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(throwable, "throwable");
        boolean z16 = throwable instanceof v6.n;
        v6.c cVar = request.H;
        if (z16) {
            drawableC = z6.h.c(request, request.F, request.E, cVar.f379132i);
        } else {
            drawableC = z6.h.c(request, request.D, request.C, cVar.f379131h);
        }
        return new v6.f(drawableC, request, throwable);
    }

    public final boolean b(v6.j request, Bitmap.Config requestedConfig) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(requestedConfig, "requestedConfig");
        if (!z6.a.b(requestedConfig)) {
            return true;
        }
        if (!request.f379200u) {
            return false;
        }
        x6.b bVar = request.f379182c;
        if (bVar instanceof x6.c) {
            ImageView imageView = ((ImageViewTarget) ((x6.c) bVar)).f25616d;
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.b(imageView) && !imageView.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }
}
