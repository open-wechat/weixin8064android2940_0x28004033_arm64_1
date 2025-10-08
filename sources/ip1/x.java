package ip1;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import rd5.t0;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f271848a = new x();

    public final void a(Context context, View view, Bitmap bitmap, String md5Key) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(md5Key, "md5Key");
        if (view == null) {
            return;
        }
        Bitmap bitmapE = vu0.a.b().e(md5Key);
        if (bitmapE != null && !bitmapE.isRecycled()) {
            ah0.v.V(new v(context, bitmapE, view));
            return;
        }
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            view.post(new w(view, context, bitmap, md5Key));
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        ((t0) t0.f344539d).a(new u(bitmap, height, width, md5Key, context, view));
    }
}
