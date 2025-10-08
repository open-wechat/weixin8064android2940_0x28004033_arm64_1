package pk4;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public final class f extends g {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f328012a;

    /* renamed from: b, reason: collision with root package name */
    public final int f328013b;

    /* renamed from: c, reason: collision with root package name */
    public final int f328014c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Bitmap bitmap, int i16, int i17) {
        super(null);
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f328012a = bitmap;
        this.f328013b = i16;
        this.f328014c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f328012a, fVar.f328012a) && this.f328013b == fVar.f328013b && this.f328014c == fVar.f328014c;
    }

    public int hashCode() {
        return (((this.f328012a.hashCode() * 31) + Integer.hashCode(this.f328013b)) * 31) + Integer.hashCode(this.f328014c);
    }

    public String toString() {
        return "Success(bitmap=" + this.f328012a + ", width=" + this.f328013b + ", height=" + this.f328014c + ')';
    }
}
