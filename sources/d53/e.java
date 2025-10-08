package d53;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f208207a;

    /* renamed from: b, reason: collision with root package name */
    public final int f208208b;

    /* renamed from: c, reason: collision with root package name */
    public final float f208209c;

    public e(String msg, int i16, float f16, int i17, i iVar) {
        msg = (i17 & 1) != 0 ? "" : msg;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        f16 = (i17 & 4) != 0 ? 0.0f : f16;
        o.g(msg, "msg");
        this.f208207a = msg;
        this.f208208b = i16;
        this.f208209c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f208207a, eVar.f208207a) && this.f208208b == eVar.f208208b && Float.compare(this.f208209c, eVar.f208209c) == 0;
    }

    public int hashCode() {
        return (((this.f208207a.hashCode() * 31) + Integer.hashCode(this.f208208b)) * 31) + Float.hashCode(this.f208209c);
    }

    public String toString() {
        return "VideoStateInfo(msg=" + this.f208207a + ", ret=" + this.f208208b + ", progress=" + this.f208209c + ')';
    }
}
