package t6;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public final class w implements r {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f361737a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f361738b;

    public w(Bitmap bitmap, boolean z16) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f361737a = bitmap;
        this.f361738b = z16;
    }

    @Override // t6.r
    public boolean a() {
        return this.f361738b;
    }

    @Override // t6.r
    public Bitmap getBitmap() {
        return this.f361737a;
    }
}
