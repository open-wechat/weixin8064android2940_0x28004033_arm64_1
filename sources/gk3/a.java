package gk3;

import android.graphics.Bitmap;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f247901a;

    /* renamed from: b, reason: collision with root package name */
    public final long f247902b;

    public a(Bitmap bitmap, long j16) {
        o.g(bitmap, "bitmap");
        this.f247901a = bitmap;
        this.f247902b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f247901a, aVar.f247901a) && this.f247902b == aVar.f247902b;
    }

    public int hashCode() {
        return (this.f247901a.hashCode() * 31) + Long.hashCode(this.f247902b);
    }

    public String toString() {
        return "FrameInfo(bitmap=" + this.f247901a + ", frameDuration=" + this.f247902b + ')';
    }
}
