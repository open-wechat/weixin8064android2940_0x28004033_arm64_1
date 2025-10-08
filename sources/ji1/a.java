package ji1;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f280137a;

    /* renamed from: b, reason: collision with root package name */
    public static final rj.j f280138b;

    static {
        a aVar = new a();
        f280137a = aVar;
        f280138b = new mn0.h(10, aVar.getClass());
    }

    public final void a(String str, Bitmap bitmap) {
        if ((str == null || str.length() == 0) || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.getRowBytes();
        bitmap.getWidth();
        bitmap.getHeight();
        bitmap.getAllocationByteCount();
        ((mn0.h) f280138b).put(str, bitmap);
    }
}
