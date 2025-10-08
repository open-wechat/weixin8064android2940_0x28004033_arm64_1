package sx0;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f359455a;

    /* renamed from: b, reason: collision with root package name */
    public final String f359456b;

    /* renamed from: c, reason: collision with root package name */
    public final String f359457c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f359458d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f359459e;

    public a(int i16, String str, String str2, boolean z16, boolean z17) {
        this.f359455a = i16;
        this.f359456b = str;
        this.f359457c = str2;
        this.f359458d = z16;
        this.f359459e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f359455a == aVar.f359455a && o.b(this.f359456b, aVar.f359456b) && o.b(this.f359457c, aVar.f359457c) && this.f359458d == aVar.f359458d && this.f359459e == aVar.f359459e;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f359455a) * 31;
        String str = this.f359456b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f359457c;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f359458d)) * 31) + Boolean.hashCode(this.f359459e);
    }

    public String toString() {
        return "OpenImKefuToolbarItemInfo(type=" + this.f359455a + ", name=" + this.f359456b + ", url=" + this.f359457c + ", isTransparent=" + this.f359458d + ", isModal=" + this.f359459e + ')';
    }
}
