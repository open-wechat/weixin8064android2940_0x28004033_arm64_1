package mr0;

import android.graphics.Bitmap;
import java.nio.Buffer;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f306299a;

    /* renamed from: b, reason: collision with root package name */
    public final Buffer f306300b;

    public i(Bitmap bitmap, Buffer buffer) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.f306299a = bitmap;
        this.f306300b = buffer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f306299a, iVar.f306299a) && kotlin.jvm.internal.o.b(this.f306300b, iVar.f306300b);
    }

    public int hashCode() {
        return (this.f306299a.hashCode() * 31) + this.f306300b.hashCode();
    }

    public String toString() {
        return "BufferResult(bitmap=" + this.f306299a + ", buffer=" + this.f306300b + ')';
    }
}
