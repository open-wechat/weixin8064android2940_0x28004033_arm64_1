package w6;

import coil.size.Size;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class e implements h {

    /* renamed from: c, reason: collision with root package name */
    public final Size f389096c;

    public e(Size size) {
        o.g(size, "size");
        this.f389096c = size;
    }

    @Override // w6.h
    public Object a(Continuation continuation) {
        return this.f389096c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                if (o.b(this.f389096c, ((e) obj).f389096c)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f389096c.hashCode();
    }

    public String toString() {
        return "RealSizeResolver(size=" + this.f389096c + ')';
    }
}
