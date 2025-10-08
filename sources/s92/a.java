package s92;

import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f354093a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f354094b;

    public a(byte[] bArr, boolean z16) {
        this.f354093a = bArr;
        this.f354094b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f354093a, aVar.f354093a) && this.f354094b == aVar.f354094b;
    }

    public int hashCode() {
        byte[] bArr = this.f354093a;
        return ((bArr == null ? 0 : Arrays.hashCode(bArr)) * 31) + Boolean.hashCode(this.f354094b);
    }

    public String toString() {
        return "VistorMicRequestExtData(buffer=" + Arrays.toString(this.f354093a) + ", isAutoLink=" + this.f354094b + ')';
    }
}
