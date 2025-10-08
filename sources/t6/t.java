package t6;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public final class t implements r {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f361730a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f361731b;

    /* renamed from: c, reason: collision with root package name */
    public final int f361732c;

    public t(Bitmap bitmap, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f361730a = bitmap;
        this.f361731b = z16;
        this.f361732c = i16;
    }

    @Override // t6.r
    public boolean a() {
        return this.f361731b;
    }

    @Override // t6.r
    public Bitmap getBitmap() {
        return this.f361730a;
    }
}
