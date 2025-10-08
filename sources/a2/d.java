package a2;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public final class d implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f693a;

    public d(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f693a = bitmap;
    }

    public int a() {
        return this.f693a.getHeight();
    }

    public int b() {
        return this.f693a.getWidth();
    }
}
