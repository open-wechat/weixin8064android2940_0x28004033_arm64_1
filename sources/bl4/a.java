package bl4;

import android.graphics.Bitmap;
import java.nio.Buffer;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f16941a;

    /* renamed from: b, reason: collision with root package name */
    public final Buffer f16942b;

    public a(Bitmap bitmap, Buffer buffer) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.f16941a = bitmap;
        this.f16942b = buffer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f16941a, aVar.f16941a) && kotlin.jvm.internal.o.b(this.f16942b, aVar.f16942b);
    }

    public int hashCode() {
        return (this.f16941a.hashCode() * 31) + this.f16942b.hashCode();
    }

    public String toString() {
        return "BufferResult(bitmap=" + this.f16941a + ", buffer=" + this.f16942b + ')';
    }
}
