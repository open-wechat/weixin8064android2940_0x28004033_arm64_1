package u85;

import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f371547a;

    /* renamed from: b, reason: collision with root package name */
    public final int f371548b;

    /* renamed from: c, reason: collision with root package name */
    public final int f371549c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f371550d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f371551e;

    public a(int i16, int i17, int i18, boolean z16, boolean z17, int i19, i iVar) {
        i18 = (i19 & 4) != 0 ? i17 : i18;
        z16 = (i19 & 8) != 0 ? false : z16;
        z17 = (i19 & 16) != 0 ? false : z17;
        this.f371547a = i16;
        this.f371548b = i17;
        this.f371549c = i18;
        this.f371550d = z16;
        this.f371551e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f371547a == aVar.f371547a && this.f371548b == aVar.f371548b && this.f371549c == aVar.f371549c && this.f371550d == aVar.f371550d && this.f371551e == aVar.f371551e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f371547a) * 31) + Integer.hashCode(this.f371548b)) * 31) + Integer.hashCode(this.f371549c)) * 31) + Boolean.hashCode(this.f371550d)) * 31) + Boolean.hashCode(this.f371551e);
    }

    public String toString() {
        return "MsgContentInfo(type=" + this.f371547a + ", contentResId=" + this.f371548b + ", contentResIdWithoutTime=" + this.f371549c + ", redDot=" + this.f371550d + ", needTime=" + this.f371551e + ')';
    }
}
