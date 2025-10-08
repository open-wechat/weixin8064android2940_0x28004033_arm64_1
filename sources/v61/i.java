package v61;

import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public final class i extends j {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f379239a;

    /* renamed from: b, reason: collision with root package name */
    public final int f379240b;

    /* renamed from: c, reason: collision with root package name */
    public final int f379241c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ByteBuffer buffer, int i16, int i17) {
        super(null);
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.f379239a = buffer;
        this.f379240b = i16;
        this.f379241c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f379239a, iVar.f379239a) && this.f379240b == iVar.f379240b && this.f379241c == iVar.f379241c;
    }

    public int hashCode() {
        return (((this.f379239a.hashCode() * 31) + Integer.hashCode(this.f379240b)) * 31) + Integer.hashCode(this.f379241c);
    }

    public String toString() {
        return "ShapedBuffer(buffer=" + this.f379239a + ", width=" + this.f379240b + ", height=" + this.f379241c + ')';
    }
}
